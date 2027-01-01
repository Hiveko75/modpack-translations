#!/usr/bin/env python3
"""Check a shader translation batch: merges parts/*.json into hu.json and compares every key with input.json.

Usage: python3 -I check_shader.py <batch dir>
"""
from pathlib import Path
import json, re, sys

batch = Path(sys.argv[1]).resolve(strict=True)


def batch_file(name):
    path = (batch / name).resolve()
    if not path.is_relative_to(batch):
        sys.exit(f'Path outside batch: {name}')
    return path


inp = json.loads(batch_file('input.json').read_text(encoding='utf-8'))
ns = next(iter(inp))
src = inp[ns]
out = {}
for p in sorted(batch_file('parts').glob('*.json')):
    try:
        data = json.loads(batch_file(p).read_text(encoding='utf-8'))
    except Exception as e:
        sys.exit(f'ERROR {p} is not valid JSON: {e}')
    for n, keys in data.items():
        if not isinstance(keys, dict):
            sys.exit(f'ERROR {p}: "{n}" must map keys to texts')
        for k, v in keys.items():
            out[k] = v

SECT = re.compile(r'§[0-9a-fk-orA-FK-OR]')
URL = re.compile(r'(?:https?://|www\.)\S+')
errors, warns = [], []
for k, info in src.items():
    en = info['en']
    if k not in out:
        errors.append(f'{k}: missing')
        continue
    hu = out[k]
    if not isinstance(hu, str):
        errors.append(f'{k}: not a string'); continue
    if '\n' in hu or '\r' in hu:
        errors.append(f'{k}: real line break inside the text (use the two characters \\n)')
    if SECT.findall(en) != SECT.findall(hu):
        errors.append(f'{k}: § codes differ: {SECT.findall(en)} vs {SECT.findall(hu)}')
    if en.count('\\n') != hu.count('\\n'):
        errors.append(f'{k}: \\n count {en.count(chr(92) + "n")} vs {hu.count(chr(92) + "n")}')
    for tok in ('[*]', '[-]', '\\%', '%'):
        if en.count(tok) != hu.count(tok):
            errors.append(f'{k}: "{tok}" count differs')
    if en.startswith('\\ ') != hu.startswith('\\ '):
        errors.append(f'{k}: leading "\\ " escape must be kept')
    for u in URL.findall(en):
        u = u.rstrip('.,;:)')
        if u not in hu:
            errors.append(f'{k}: URL changed or missing: {u}')
    if en.strip() and not hu.strip():
        errors.append(f'{k}: empty translation')
    if en.startswith(' ') != hu.startswith(' ') or en.endswith(' ') != hu.endswith(' '):
        warns.append(f'{k}: leading/trailing space differs')
    if not k.endswith('.comment') and len(hu) > max(len(en) * 1.35, len(en) + 6) and len(en) < 60:
        warns.append(f'{k}: much longer than English ({len(hu)} vs {len(en)}): {hu}')
    if hu == en and re.search(r'[a-z]{4,}', SECT.sub('', en)):
        warns.append(f'{k}: left in English: {en[:60]}')
    if k.endswith('.comment') and en.count(' - ') + en.startswith('- ') != hu.count(' - ') + hu.startswith('- '):
        warns.append(f'{k}: number of " - " points differs')
extra = [k for k in out if k not in src]
for k in extra:
    errors.append(f'{k}: not in input.json')
merged = {ns: {k: out[k] for k in src if k in out}}
batch_file('hu.json').write_text(json.dumps(merged, ensure_ascii=False, indent=1), encoding='utf-8')
for e in errors[:80]:
    print('ERROR', e)
for w in warns[:120]:
    print('WARN', w)
print(f'{len(out)}/{len(src)} keys, {len(errors)} errors, {len(warns)} warnings')
