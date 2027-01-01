#!/usr/bin/env python3
"""Hungarian keys without an English text anywhere.

With Hungarian as the second language (the setup screen adds it), Language Reload looks up a key in the
first language, then in Hungarian, and only then uses a text's built-in English fallback. So a key that only
the Hungarian files have shows in Hungarian in an English game. This lists every key of pack/ and addons/
hu_hu.json files that is neither in an English snapshot (source/26.3/en_us.json, the mods' own English, and
source/<older version>/en_us.json, texts that only an older version of a mod or pack has), nor in an
en_us.json of this repository (the mod's own, the add-ons'). The minecraft namespace is left out (the game's
English is not in the snapshot), as are the keys in KNOWN_UNUSED: keys of other versions of a mod that the
26.3 version does not use.

Usage: python3 tools/check_english.py   (exit code 1 when something is missing)
"""
import glob, json, sys
from pathlib import Path

KNOWN_UNUSED = ("clienttweaks", "headbrowser", "horseman", "reachbehind")

english = set()
for f in sorted(glob.glob("source/*/en_us.json")):
    for d in json.load(open(f, encoding="utf-8")).values():
        english |= set(d)
for f in glob.glob("mod/**/lang/en_us.json", recursive=True) + glob.glob("addons/*/assets/*/lang/en_us.json"):
    english |= set(json.load(open(f, encoding="utf-8")))

missing = []
for f in sorted(glob.glob("pack/assets/*/lang/hu_hu.json") + glob.glob("addons/*/assets/*/lang/hu_hu.json")):
    ns = Path(f).parents[1].name
    if ns == "minecraft" or ns in KNOWN_UNUSED:
        continue
    for k in json.load(open(f, encoding="utf-8")):
        if k not in english:
            missing.append((f, k))

for f, k in missing:
    print(f"{f}: {k}")
print(f"{len(missing)} key(s) without English")
sys.exit(1 if missing else 0)
