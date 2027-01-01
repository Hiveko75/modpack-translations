"""Audit Hungarian keys against repository sources or a single target inventory."""
import argparse
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
TARGETS = ("1.21.1", "1.21.11", "26.1.2", "26.2", "26.3", "26.4")
KNOWN_UNUSED = ("clienttweaks", "headbrowser", "horseman", "reachbehind")
LANG = "assets/*/lang/en_us.json"


def read_object(path):
    if path.is_symlink() or path.suffix != ".json":
        raise ValueError(f"Expected a JSON file: {path}")
    data = json.loads(path.read_bytes())
    if not isinstance(data, dict):
        raise ValueError(f"Expected a JSON object in {path}")
    return data


def active_keys(path, inventory):
    if not path:
        return None
    if inventory and path.samefile(inventory):
        raise SystemExit("Provide an independent active-key list, separate from the English inventory")
    return read_object(path)


def english_for(root, target=None, inventory=None):
    """Minecraft combines keys across namespaces. Never read build outputs."""
    if inventory:
        english = read_object(inventory)
        if not english or not all(isinstance(t, str) for t in english.values()):
            raise ValueError("Supply the flat, fully merged English inventory for this target")
        return english
    english = {}
    snapshots = root / "source"
    paths = sorted(snapshots.glob("*/en_us.json"))
    if target:
        paths = [snapshots / target / "en_us.json"]
    for path in paths:
        if path.is_file():
            for namespace in read_object(path).values():
                english.update(namespace)
    folders = [root / "mod/src/main/resources", *(root / "addons").glob("*")]
    versions = (target,) if target else TARGETS
    folders.extend(root / f"mod/platform/mc{v}/resources" for v in versions)
    for folder in folders:
        for path in sorted(folder.glob(LANG)):
            english.update(read_object(path))
    return english


def audit(root, english, target=None, active=None):
    missing = []
    skipped = matched = 0
    paths = list(root.glob("pack/assets/*/lang/hu_hu.json"))
    paths.extend(root.glob("addons/*/assets/*/lang/hu_hu.json"))
    if not paths:
        raise ValueError("No Hungarian language files found")
    for path in sorted(paths):
        ns = path.parents[1].name
        for key in read_object(path):
            if active is not None and key not in active:
                skipped += 1
            elif not target and (ns == "minecraft" or ns in KNOWN_UNUSED):
                skipped += 1
            elif key in english:
                matched += 1
            else:
                missing.append((path.relative_to(root), key))
    return matched, skipped, missing


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--target", choices=TARGETS)
    parser.add_argument("--inventory", type=Path)
    parser.add_argument("--active", type=Path)
    args = parser.parse_args()
    if (args.inventory or args.active) and not args.target:
        parser.error("Specify --target for target inventories")
    english = english_for(ROOT, args.target, args.inventory)
    active = active_keys(args.active, args.inventory)
    matched, skipped, missing = audit(ROOT, english, args.target, active)
    label = args.target or "Repository union only"
    print(f"{label}: {matched} matched, {skipped} excluded, {len(missing)} unpaired")
    for path, key in missing[:20]:
        print(f"{path}: {key}")
    if not matched:
        parser.error("No active Hungarian entries matched")
    if args.target and not args.inventory:
        parser.error("Snapshots are partial. Supply --inventory for a complete target check")
    return int(bool(missing))


if __name__ == "__main__":
    raise SystemExit(main())
