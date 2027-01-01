import zipfile, io, json, sys, os, re
from collections import defaultdict
from pathlib import Path
jdir = sys.argv[1]
out = Path(sys.argv[2])
parent = out.parent.resolve(strict=True)
if out.is_symlink() or not out.resolve().is_relative_to(parent):
    sys.exit(f'Unsafe file path: {out}')
out = out.resolve()
if out.suffix.lower() != '.json':
    sys.exit('Expected a regular JSON output file')
data = defaultdict(lambda: {"en": {}, "hu": {}, "jars": set()})
def load(b):
    t = b.decode('utf-8-sig', errors='replace')
    try: return json.loads(t)
    except Exception:
        # strip // comments
        t2 = re.sub(r'^\s*//.*$', '', t, flags=re.M)
        try: return json.loads(t2)
        except Exception as e:
            print('bad json', e, file=sys.stderr); return {}
def scan(z, name):
    for n in z.namelist():
        m = re.match(r'assets/([^/]+)/lang/(en_us|hu_hu)\.json$', n)
        if m:
            ns, lang = m.groups()
            d = load(z.read(n))
            d = {k: v for k, v in d.items() if isinstance(v, str)}
            data[ns]['en' if lang == 'en_us' else 'hu'].update(d)
            data[ns]['jars'].add(name)
        elif n.endswith('.jar') and n.startswith('META-INF/'):
            try:
                scan(zipfile.ZipFile(io.BytesIO(z.read(n))), name)
            except Exception as e: print('nested', n, e, file=sys.stderr)
for f in sorted(os.listdir(jdir)):
    if not f.endswith('.jar'): continue
    scan(zipfile.ZipFile(os.path.join(jdir, f)), f)
res = {ns: {"en": v["en"], "hu": v["hu"], "jars": sorted(v["jars"])} for ns, v in sorted(data.items())}
out.write_text(json.dumps(res, ensure_ascii=False, indent=1), encoding='utf-8')
tot = sum(len(v['en']) for v in res.values()); miss = sum(len([k for k in v['en'] if k not in v['hu']]) for v in res.values())
print(len(res), 'namespaces', tot, 'en', miss, 'missing')
