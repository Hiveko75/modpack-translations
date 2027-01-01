"""Puts checked translations into the pack.

    python3 tools/build_pack.py [--replace-shared] [--into <pack folder>] <minecraft version> <batch dir> [<batch dir> ...]

--into puts the texts into another pack folder of this repository instead of pack/ (an add-on such as
addons/axiom-editor); its assets/<namespace>/lang/hu_hu.json files are made the same way.

Each batch dir has input.json ({"namespace": {"key": {"en": ..., "current"?: ..., "review"?: true}}}) and
hu.json ({"namespace": {"key": "Hungarian"}}), checked with tools/check.py. The Hungarian texts are merged into
pack/assets/<namespace>/lang/hu_hu.json (changing existing entries requires --replace-shared), and the English each text was made
from goes into source/<minecraft version>/en_us.json, so a later mod update can show which English texts
changed. Review items (a mod's own Hungarian that was improved) go in only when the new text differs.
"""
import json, os, re, sys, subprocess
from pathlib import Path


def repository_file(root, folder, *parts):
    base = Path(root, folder)
    path = base.joinpath(*parts).resolve()
    if not path.is_relative_to(base):
        sys.exit(f'Path outside {folder}: {path}')
    return path


def read_batch(directory):
    d = Path(directory).resolve(strict=True)
    if not d.is_dir() or any((d / name).is_symlink() for name in ('input.json', 'hu.json')):
        sys.exit(f'Invalid batch directory: {d}')
    try:
        subprocess.run([sys.executable, '-I', str(Path(__file__).with_name('check.py').resolve()), '.'], cwd=d,
                      stdout=subprocess.DEVNULL, check=True)
    except subprocess.CalledProcessError:
        sys.exit(f'{d}: check.py reports errors, fix them first')
    inp = json.loads((d / 'input.json').read_text(encoding='utf-8'))
    hu = json.loads((d / 'hu.json').read_text(encoding='utf-8'))
    return inp, hu


def write_namespace(root, into, ns, keys, source):
    f = repository_file(root, into, 'assets', ns, 'lang', 'hu_hu.json')
    os.makedirs(os.path.dirname(f), exist_ok=True)
    cur = json.loads(f.read_bytes()) if os.path.exists(f) else {}
    cur.update(keys)
    # same order as the English file the texts came from
    order = [key for key in source.get(ns, {}) if key in cur]
    order.extend(sorted(cur.keys() - set(order)))
    cur = {key: cur[key] for key in order}
    with open(f, 'w', encoding='utf-8', newline='\n') as fh:
        json.dump(cur, fh, ensure_ascii=False, indent=2)
        fh.write('\n')


def protect_shared(root, into, added):
    for ns, keys in added.items():
        path = repository_file(root, into, 'assets', ns, 'lang', 'hu_hu.json')
        current = json.loads(path.read_bytes()) if path.exists() else {}
        for key, value in keys.items():
            if key in current and current[key] != value:
                sys.exit(f'{ns}.{key} already has a shared translation. Use overrides/hu_hu.json '
                         'for a version difference or --replace-shared for a deliberate global edit.')


def collect_batches(dirs, source):
    added = {}
    for directory in dirs:
        inp, hu = read_batch(directory)
        for ns, keys in inp.items():
            if not re.fullmatch(r'[a-z0-9_.-]+', ns) or ns in ('.', '..'):
                sys.exit(f'Invalid namespace: {ns}')
            for k, item in keys.items():
                text = hu[ns][k]
                if item.get('review') and text == item.get('current'):
                    continue
                added.setdefault(ns, {})[k] = text
                source.setdefault(ns, {})[k] = item['en']
    return added


def merge_batches(root, args):
    replace_shared = args[:1] == ['--replace-shared']
    if replace_shared:
        args = args[1:]
    into = 'pack'
    if args[:1] == ['--into']:
        into, args = args[1].rstrip('/'), args[2:]
    version, dirs = args[0], args[1:]
    if not re.fullmatch(r'[0-9]+(?:\.[0-9]+){1,2}', version):
        sys.exit('Expected a Minecraft version number')
    if into != 'pack' and not re.fullmatch(r'addons/[a-z0-9_-]+', into):
        sys.exit('Expected pack or addons/<name>')
    src_file = repository_file(root, 'source', version, 'en_us.json')
    source = json.loads(src_file.read_bytes()) if os.path.exists(src_file) else {}
    added = collect_batches(dirs, source)
    if not replace_shared:
        protect_shared(root, into, added)
    total = 0
    for ns, keys in sorted(added.items()):
        write_namespace(root, into, ns, keys, source)
        total += len(keys)
    os.makedirs(os.path.dirname(src_file), exist_ok=True)
    with open(src_file, 'w', encoding='utf-8', newline='\n') as fh:
        json.dump({ns: source[ns] for ns in sorted(source)}, fh, ensure_ascii=False, indent=1)
        fh.write('\n')
    print(f'{total} texts in {len(added)} namespaces')


if __name__ == "__main__":
    merge_batches(Path(__file__).resolve().parents[1], sys.argv[1:])
