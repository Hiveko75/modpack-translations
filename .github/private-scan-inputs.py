"""Print dispatch inputs locally. No network, credentials or workflow execution."""

import argparse
import hashlib
import json
import re


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("slot", type=int, choices=range(1, 18))
    parser.add_argument("repository_id", help="Numeric GitHub repository ID")
    parser.add_argument("head", help="Full SHA of the current target branch tip")
    parser.add_argument("base", help="Full exclusive ancestor SHA or FULL")
    args = parser.parse_args()
    if not re.fullmatch(r"[1-9][0-9]*", args.repository_id):
        parser.error("Expected a numeric ID")
    if args.base == args.head:
        parser.error("Empty range")

    def fingerprint(sha):
        if not re.fullmatch(r"[0-9a-f]{40}", sha):
            parser.error("Expected a lowercase 40-character commit SHA")
        return hashlib.sha256(f"{args.repository_id}:{sha}".encode()).hexdigest()

    print(json.dumps({
        "ref": "account-range-checks",
        "inputs": {
            "repository_id": f"private-{args.slot:02}",
            "head": fingerprint(args.head),
            "base": "FULL" if args.base == "FULL" else fingerprint(args.base),
        },
    }))


if __name__ == "__main__":
    main()
