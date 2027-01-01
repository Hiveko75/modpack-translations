"""Verify the complete six-version distribution against the checked-out sources."""
import json
import sys
from pathlib import Path
from zipfile import ZipFile

ROOT = Path(__file__).resolve().parents[1]
TARGETS = ("1.21.1", "1.21.11", "26.1.2", "26.2", "26.3", "26.4")
PACKS = {
    "hungarian": ROOT / "pack",
    "hungarian_axiom_editor": ROOT / "addons/axiom-editor",
    "hungarian_flashback_editor": ROOT / "addons/flashback-editor",
    "hungarian_colourful_containers": ROOT / "addons/colourful-containers",
}


def expected_files(target):
    files = {}
    for name, folder in PACKS.items():
        prefix = f"resourcepacks/{name}/"
        files[prefix + "pack.mcmeta"] = json.loads((folder / "pack.mcmeta").read_bytes())
        translations = list(folder.glob("assets/*/lang/hu_hu.json"))
        if not translations:
            raise ValueError(f"No Hungarian translations in {folder}")
        for path in folder.glob("assets/*/*/*.json"):
            files[prefix + path.relative_to(folder).as_posix()] = json.loads(path.read_bytes())
    for shader in ("bliss", "complementary", "eclipse", "euphoria_patches"):
        relative = f"assets/modpack-translations/shader_lang/{shader}/hu_hu.lang"
        files["resourcepacks/hungarian/" + relative] = (PACKS["hungarian"] / relative).read_bytes()
    for group in json.loads((ROOT / "overrides/hu_hu.json").read_bytes()):
        if target in group["versions"]:
            key = f"resourcepacks/hungarian/assets/{group['namespace']}/lang/hu_hu.json"
            files[key].update(group["texts"])
    return files


def verify(jar, target, version):
    metadata = json.loads(jar.read("fabric.mod.json"))
    if metadata["id"] != "modpack-translations" or metadata["version"] != version:
        raise ValueError(f"Wrong mod or version in {jar.filename}")
    entry = "io.github.hiveko.vanillafinest.translations.HungarianPacks"
    if entry not in metadata["entrypoints"]["client"] or entry.replace(".", "/") + ".class" not in jar.namelist():
        raise ValueError(f"Missing Hungarian pack registration in {jar.filename}")
    expected = expected_files(target)
    names = jar.namelist()
    for path, data in expected.items():
        if names.count(path) != 1:
            raise ValueError(f"{jar.filename}: expected one copy of {path}")
        content = jar.read(path)
        if (content if isinstance(data, bytes) else json.loads(content)) != data:
            raise ValueError(f"{jar.filename}: missing, duplicate or incorrect {path}")
    print(f"{target}: verified four packs and {len(expected) - len(PACKS)} JSON and shader files")


def main(folder):
    properties = (ROOT / "mod/gradle.properties").read_text(encoding="utf-8")
    release = dict(line.split("=", 1) for line in properties.splitlines() if line.startswith("mod_version="))["mod_version"]
    expected = {f"modpack-translations-{release}+mc{v}.jar": v for v in TARGETS}
    difference = {p.name for p in folder.glob("*.jar")} ^ expected.keys()
    if difference:
        raise ValueError(f"Missing or unexpected jar files: {sorted(difference)}")
    for name, target in expected.items():
        with ZipFile(folder / name) as jar:
            verify(jar, target, f"{release}+mc{target}")


if __name__ == "__main__":
    main(Path(sys.argv[1]))
