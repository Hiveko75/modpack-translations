"""Read/write Iris shader .lang files keeping each line's layout."""
import re
from pathlib import Path
LINE = re.compile(r'^(\s*)([^#=\s][^=]*?)(\s*=[ \t]*)(.*)$')

def parse(path):
    """Returns list of (raw_line, key or None, prefix, value)."""
    out = []
    for raw in Path(path).read_text(encoding='utf-8', errors='replace').split('\n'):
        m = LINE.match(raw)
        if m and not raw.lstrip().startswith('#'):
            out.append((raw, m.group(2).strip(), m.group(1) + m.group(2) + m.group(3), m.group(4)))
        else:
            out.append((raw, None, None, None))
    return out

def is_text(v):
    return bool(re.search(r'[A-Za-z]{2,}', re.sub(r'§.', '', v or '')))

def write(path, rows, tr):
    lines = []
    for raw, k, prefix, _ in rows:
        if k is not None and k in tr:
            lines.append(prefix + tr[k])
        else:
            lines.append(raw)
    Path(path).write_text('\n'.join(lines), encoding='utf-8', newline='\n')
