# Manual GitGuardian checks

Use the `gitguardian.yml` workflow on `account-range-checks` in
`Hiveko75/modpack-translations`. Only the owner can dispatch or retry it.
Supply one current branch tip at a time. Use `FULL` for all commits reachable
from that tip, including the root and merged history. Unmerged branches need
separate runs. A range excludes the base and includes the tip.
Recheck the target after a run and record the actual revision privately.

## Private targets

The workflow runs in a public repository. Keep names, IDs, private commit
SHAs, logs and findings out of dispatches. Use the private inventory slot
and numeric ID from the same entry. Run the following locally to prepare
the REST request body. This command only prints JSON.

```text
python .github/private-scan-inputs.py SLOT NUMERIC_ID HEAD_SHA FULL
```

Replace `FULL` with the exclusive base SHA for a range. Send the JSON only
when a scan is authorized, using the Actions workflow dispatch endpoint
for this repository and workflow. The slot, fingerprints, commit count,
timing and result are public. Keep the mapping and original SHAs private.
Each fingerprint hashes the decimal ID, a colon and the lowercase full SHA
without a newline. A wrong slot or moved tip fails verification.

## Public targets

Existing public requests use the numeric repository ID and raw full SHAs.
Public targets also support `FULL`. They use anonymous GitHub access.

## Access and rotation

Restrict the `gitguardian-private` environment to the exact scanner branch.
Keep `PRIVATE_SCAN_TARGETS` as a JSON array of 17 unique
`["name","decimal ID"]` pairs in fixed, one-based slot order.
Keep `PRIVATE_SCAN_READ_TOKEN` limited to those repositories with read-only
Contents and Metadata. Rotate it before expiry. Never put it in a repository
secret, workflow input or URL. The separate `GITGUARDIAN_API_KEY` needs
scan permission only. The scanner container receives only the scan key.
Target files are never checked out, run, cached or uploaded as artifacts.
The scanner sends scan material to GitGuardian. A failure or skipped run
does not establish coverage.
