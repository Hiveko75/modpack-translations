#!/usr/bin/env python3
"""Checks that the language files of our mods use the game's own words (tools/terms.json).

usage: python3 -I tools/check_terms.py --game <folder with the game's <lang>.json files> <file or folder> ...
       python3 -I tools/check_terms.py --version 26.3 <file or folder> ...   (downloads the game's files from Mojang)

For repository packs use --target with --game, or --version. A flat --inventory of merged English
replaces the partial snapshot lookup. Use --active for an independent list of in-use keys.
Partial checks exit 2 unless a terminology error takes precedence.
Use check_english.py separately to enforce active-key coverage.

Each ordinary input file is a language file named <lang>.json (for example assets/keycaps/lang/de_de.json); a folder is
searched for them. The English text comes from en_us.json in the same folder. For every text whose English uses a
concept of terms.json, the translation must contain the game's word for it in that language (or an accepted extra
form).

How a form is matched: a word of the text counts when it starts with the form's word less its last two letters (so
an ending may replace them, as in Polish, Czech or Russian; a compound that starts with the word passes too), or
when it is a compound that ends with the word and a short ending (Hungarian rézláda for Láda, German
Kreativinventar for Inventar). A word that shares only its first part with the form does not count: szünetmenü and
játékszabályok are not Játékmenü. Where a language changes more of a word (Überfälle for Überfall) or uses a
shorter one (Tropfstein for Tropfsteinblock), terms.json lists that form under 'extra'. A form of several words
must stand together and in its order; only words under three letters (articles and the like) may stand between
them. Words under three letters in a form don't count unless it has no other. Colour codes and placeholders such
as %s are left out.
Chinese, Japanese and Korean texts must contain the form as it is written.

ERROR: a banned form (a known wrong word). WARNING: the game's word was not found. Exit code 1 when there is an
ERROR, so a build can stop on it. Hungarian also follows tools/STYLE.md.
"""
import argparse
import json
import os
import re
import runpy
import sys
from http.client import HTTPSConnection
from dataclasses import dataclass
from pathlib import Path
from urllib.parse import urlsplit

HERE = os.path.dirname(os.path.abspath(__file__))
CJK = ("zh_cn", "zh_tw", "ja_jp", "ko_kr")
LANG_FILE = re.compile(r"^[a-z]{2,3}_[a-z]{2,3}\.json$")
# The Helper's welcome pages: welcome.<lang>.md next to the English welcome.md, compared line by line.
WELCOME_FILE = re.compile(r"^welcome\.([a-z]{2,3}_[a-z]{2,3})\.md$")
NOISE = re.compile(r"\u00a7.|%(?:\d+\$)?[a-z]")  # colour codes and placeholders are not words
LETTERS = re.compile(r"[^\W\d_]+")
COMPOUND_ENDING = 5  # letters a compound may have after the word it ends with (porhóban: hó + ban)
STEM_ENDING = 2  # letters at the end of a form's word that an ending may replace (skrzynia: skrzyni, skrzynię)


def load_json(path):
    source = Path(path)
    parent = source.parent.resolve(strict=True)
    if source.is_symlink() or not source.resolve().is_relative_to(parent):
        sys.exit(f'Unsafe file path: {source}')
    source = source.resolve()
    if source.suffix.lower() != ".json" or not source.is_file():
        sys.exit(f"Expected a JSON file: {path}")
    return json.loads(source.read_text(encoding="utf-8"))


def md_lines(path):
    lines = Path(path).read_text(encoding="utf-8").split("\n")
    return {str(i): line for i, line in enumerate(lines) if line.strip()}


def lang_of(path):
    m = WELCOME_FILE.match(os.path.basename(path))
    return m.group(1) if m else os.path.basename(path)[:-5]


def texts(obj, prefix=""):
    """All strings of a language file with their keys; nested files (Helper's setup texts) use dotted keys."""
    if isinstance(obj, str):
        yield prefix, obj
    elif isinstance(obj, dict):
        for k, v in obj.items():
            if k.startswith("_"):
                continue
            yield from texts(v, f"{prefix}.{k}" if prefix else k)
    elif isinstance(obj, list):
        for i, v in enumerate(obj):
            yield from texts(v, f"{prefix}[{i}]")


def fetch(url):
    """Only fetch official HTTPS assets. Do not follow redirects to other origins."""
    parts = urlsplit(url)
    if parts.scheme != "https" or parts.netloc not in {
        "piston-meta.mojang.com", "piston-data.mojang.com",
        "resources.download.minecraft.net", "launchermeta.mojang.com",
        "launcher.mojang.com",
    }:
        raise ValueError("Unexpected game asset origin")
    connection = HTTPSConnection(parts.netloc, timeout=60)
    try:
        connection.request("GET", parts.path)
        with connection.getresponse() as response:
            if response.status != 200:
                raise OSError(f"Game asset request failed: HTTP {response.status}")
            return response.read()
    finally:
        connection.close()


def download_game(version, langs, cache):
    os.makedirs(cache, exist_ok=True)
    manifest = json.loads(fetch("https://piston-meta.mojang.com/mc/game/version_manifest_v2.json"))
    versions = {entry["id"]: entry["url"] for entry in manifest["versions"]}
    if version not in versions or not re.fullmatch(r"[a-zA-Z0-9._ -]+", version):
        raise ValueError(f"Unknown Minecraft version: {version}")
    url = versions[version]
    meta = json.loads(fetch(url))
    index = json.loads(fetch(meta["assetIndex"]["url"]))["objects"]
    client = meta["downloads"]["client"]["url"]
    out = {}
    for lang in langs:
        path = os.path.join(cache, f"{version}-{lang}.json")
        if not os.path.exists(path):
            if lang == "en_us":
                import io
                import zipfile
                with zipfile.ZipFile(io.BytesIO(fetch(client))) as archive:
                    data = archive.read("assets/minecraft/lang/en_us.json")
            else:
                h = index[f"minecraft/lang/{lang}.json"]["hash"]
                data = fetch(f"https://resources.download.minecraft.net/{h[:2]}/{h}")
            with open(path, "wb") as f:
                f.write(data)
        out[lang] = load_json(path)
    return out


def words_of(text):
    """The words of a text in lower case, without colour codes and placeholders."""
    return LETTERS.findall(NOISE.sub(" ", text.lower()))


def is_word(token, word):
    """Is this word of a text the given word: with an ending, or as the start or the end of a compound?"""
    stem = word[:max(3, len(word) - STEM_ENDING)]
    if token.startswith(stem):
        return True
    at = token.rfind(stem)
    return at > 0 and len(token) - at <= len(word) + COMPOUND_ENDING


def phrase_at(tokens, start, words):
    """Do the words stand from tokens[start] on, in order, with only words under three letters between them?"""
    found = 0
    for token in tokens[start:]:
        if is_word(token, words[found]):
            found += 1
            if found == len(words):
                return True
        elif not found or len(token) >= 3:
            return False
    return False


def contains(text, term, lang):
    words = words_of(term)
    words = [w for w in words if len(w) >= 3] or words
    if lang in CJK or not words:
        return term.lower() in text.lower()
    tokens = words_of(text)
    return any(phrase_at(tokens, i, words) for i in range(len(tokens)))


def language_files(paths):
    files = []
    for p in paths:
        if os.path.isdir(p):
            for root, _, names in os.walk(p):
                files += [os.path.join(root, n) for n in names
                          if (LANG_FILE.match(n) and n != "en_us.json") or WELCOME_FILE.match(n)]
        elif WELCOME_FILE.match(os.path.basename(p)) or (
                LANG_FILE.match(os.path.basename(p)) and not p.endswith("en_us.json")):
            files.append(p)
    return files


def check_concept(path, key, text, lang, name, concept, game_words, allowed):
    errors = 0
    for bad in concept.get("banned", {}).get(lang, []):
        if bad.lower() in text.lower():
            errors += 1
            print(f"ERROR   {path}: {key}: '{bad}' for {name}: {text}")
    forms = [game_words[k] for k in concept["game"] if k in game_words]
    forms.extend(concept.get("extra", {}).get(lang, []))
    if forms and lang not in allowed and not any(contains(text, f, lang) for f in forms):
        print(f"WARNING {path}: {key}: {name} should be {' / '.join(dict.fromkeys(forms))}: {text}")
        return errors, 1
    return errors, 0


@dataclass
class PackContext:
    english: dict
    changes: dict
    active: dict | None
    matched: int = 0
    unpaired: int = 0
    excluded: int = 0

    def partial(self, inventory):
        print(f"Pack coverage: {self.matched} paired, {self.unpaired} unpaired, {self.excluded} excluded")
        if not inventory or self.unpaired or not self.matched:
            print("Partial target check. Verify the English inventory and the independent active-key list.")
            return True
        return False


def pack_context(target, inventory, game, active=None):
    root = Path(HERE).parent
    audit = runpy.run_path(str(root / "tools/check_english.py"))
    if target not in audit["TARGETS"]:
        sys.exit(f"Unknown Minecraft version: {target}")
    english = {} if inventory else dict(game.get("en_us", {}))
    english.update(audit["english_for"](root, target, inventory))
    changes = {}
    for group in load_json(root / "overrides/hu_hu.json"):
        if target in group["versions"]:
            changes.setdefault(group["namespace"], {}).update(group["texts"])
    return PackContext(english, changes, audit["active_keys"](active, inventory))


def is_pack_file(path):
    source = Path(path).resolve()
    root = Path(HERE).parent
    return source.name == "hu_hu.json" and any(
        source.is_relative_to(root / folder) for folder in ("pack", "addons", "overrides")
    )


def pack_pairs(path, context):
    english, changes = context.english, context.changes
    source = Path(path).resolve()
    root = Path(HERE).parent
    if source == root / "overrides/hu_hu.json":
        pairs = [(k, v) for group in changes.values() for k, v in group.items()]
    else:
        own = load_json(path)
        if source.is_relative_to(root / "pack/assets"):
            own.update(changes.get(source.parents[1].name, {}))
        pairs = list(texts(own))
    if context.active is not None:
        count = len(pairs)
        pairs = [(k, v) for k, v in pairs if k in context.active]
        context.excluded += count - len(pairs)
    matched = sum(k in english for k, _ in pairs)
    context.matched += matched
    context.unpaired += len(pairs) - matched
    print(f"{path}: {matched} paired, {len(pairs) - matched} without target English")
    return english, pairs


def check_file(path, game, terms, ignore, context=None):
    if context and is_pack_file(path):
        english, pairs = pack_pairs(path, context)
    elif WELCOME_FILE.match(os.path.basename(path)):
        english = md_lines(os.path.join(os.path.dirname(path), "welcome.md"))
        own = md_lines(path)
        if sorted(own) != sorted(english):
            # A language may add its own lines (Hungarian has a line about the translation); such a file
            # can't be paired with welcome.md and has to be checked by eye.
            print(f"NOTE    {path}: its lines don't pair with welcome.md, not checked")
            return 0, 0
        pairs = own.items()
    else:
        english = dict(texts(load_json(os.path.join(os.path.dirname(path), "en_us.json"))))
        pairs = texts(load_json(path))
    return check_pairs(path, pairs, english, game, terms, ignore)


def check_pairs(path, pairs, english, game, terms, ignore):
    errors = warnings = 0
    lang = lang_of(path)
    for key, text in pairs:
        if any(p.search(key) for p in ignore) or key not in english:
            continue
        allowed = terms.get("allow_keys", {}).get(key, [])
        for name, c in terms["concepts"].items():
            if not re.search(c["en"], english[key], 0 if c.get("case") else re.I):
                continue
            bad, missing = check_concept(path, key, text, lang, name, c, game.get(lang, {}), allowed)
            errors += bad
            warnings += missing
    return errors, warnings


def parse_args():
    ap = argparse.ArgumentParser()
    ap.add_argument("--game")
    ap.add_argument("--target")
    ap.add_argument("--inventory", type=Path)
    ap.add_argument("--active", type=Path)
    ap.add_argument("--version")
    ap.add_argument("--terms", default=os.path.join(HERE, "terms.json"))
    ap.add_argument("paths", nargs="+")
    args = ap.parse_args()
    if args.active and not args.inventory:
        ap.error("Use --inventory with --active")
    if args.inventory and not (args.target or args.version):
        ap.error("Use --target with --inventory")
    if args.target and args.version and args.target != args.version:
        ap.error("Game and target versions must match")
    return args


def game_languages(args, files):
    langs = sorted({lang_of(f) for f in files} | {"en_us"})
    if args.game:
        game = {l: load_json(os.path.join(args.game, f"{l}.json")) for l in langs
                if os.path.exists(os.path.join(args.game, f"{l}.json"))}
    elif args.version:
        game = download_game(args.version, langs, os.path.join(os.path.expanduser("~"), ".cache", "check_terms"))
    else:
        sys.exit("check_terms.py: give --game <folder> or --version <Minecraft version>")
    # Hungarian: our resource pack changes some of the game's words (tools/STYLE.md), so its texts count as the game's.
    pack_hu = os.path.join(HERE, "..", "pack", "assets", "minecraft", "lang", "hu_hu.json")
    if "hu_hu" in game and os.path.exists(pack_hu):
        game["hu_hu"] = {**game["hu_hu"], **load_json(pack_hu)}

    return game


def main():
    args = parse_args()
    terms = load_json(args.terms)
    ignore = [re.compile(p) for p in terms.get("ignore_keys", [])]

    files = language_files(args.paths)
    if not files:
        sys.exit("No supported language files selected")
    game = game_languages(args, files)
    errors = warnings = 0
    target = args.target or args.version
    checking_pack = any(map(is_pack_file, files))
    if checking_pack and not target:
        sys.exit("Specify --target when checking pack files with --game")
    context = pack_context(target, args.inventory, game, args.active) if checking_pack else None
    for path in sorted(files):
        bad, missing = check_file(path, game, terms, ignore, context)
        errors += bad
        warnings += missing
    print(f"{len(files)} files, {errors} error(s), {warnings} warning(s)")
    partial = context and context.partial(args.inventory)
    if errors:
        sys.exit(1)
    sys.exit(2 if partial else 0)


if __name__ == "__main__":
    main()
