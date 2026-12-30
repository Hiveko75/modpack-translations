"""Checks that every JSON file of the packs is valid JSON (pack.mcmeta and the lang files of pack/ and
addons/), and that no text key still uses the mod's
old names (vanilla-finest-fixes. and vanilla-finest-translations.).
python3 tools/check_json.py"""
import glob, json, os, sys
from pathlib import Path
root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
bad = 0
files = []
for base in ['pack'] + sorted(glob.glob(os.path.join(root, 'addons', '*'))):
    base = os.path.join(root, base)
    files += [os.path.join(base, 'pack.mcmeta')]
    files += sorted(glob.glob(os.path.join(base, 'assets', '*', 'lang', '*.json')))
    files += sorted(glob.glob(os.path.join(base, 'assets', '*', 'shader_lang', '*.json')))
for f in files:
    try:
        data = json.load(open(f, encoding='utf-8'))
    except Exception as e:
        print(f'ERROR {os.path.relpath(f, root)}: {e}'); bad += 1; continue
    if f.endswith('.json') and isinstance(data, dict):
        old = [k for k in data if k.startswith(('vanilla-finest-fixes.', 'vanilla-finest-translations.'))]
        if old:
            print(f'ERROR {os.path.relpath(f, root)}: {len(old)} keys start with an old name (now modpack-translations.), e.g. {old[0]}'); bad += 1
def check_overrides(repo):
    targets = {p.stem for p in (repo / 'mod/versions').glob('*.properties')}
    targets.update(p.parent.name[2:] for p in (repo / 'mod').glob('mc*/gradle.properties'))
    seen = set()
    for group in json.loads((repo / 'overrides/hu_hu.json').read_text(encoding='utf-8')):
        namespace = group['namespace']
        path = repo / 'pack/assets' / namespace / 'lang/hu_hu.json'
        shared = json.loads(path.read_text(encoding='utf-8'))
        if not group['versions'] or not group['texts']:
            raise ValueError(f'Empty override group for {namespace}')
        for version in group['versions']:
            if version not in targets:
                raise ValueError(f'Unknown Minecraft version {version}')
            for key, text in group['texts'].items():
                entry = (version, namespace, key)
                if key not in shared or entry in seen or not isinstance(text, str) or not text.strip():
                    raise ValueError(f'Unknown, repeated or empty override: {entry}')
                seen.add(entry)
    return len(seen)


print(f'{check_overrides(Path(root))} version-specific translations checked')
print(f'{len(files)} files checked, {bad} with errors')
sys.exit(1 if bad else 0)
