"""Configure one analysis over the original files and check its published inventory."""

import json
import os
from pathlib import Path
import subprocess
import sys
import time
from urllib.parse import urlencode
from urllib.request import urlopen

PROJECT = "Hiveko75_modpack-translations"
OUTPUT = Path(os.environ["RUNNER_TEMP"]) / "sonar-classes"
LANGUAGES = {"java": "Java", "py": "Python"}


def tracked_files():
    return subprocess.check_output(
        ["git", "ls-tree", "-r", "--name-only", "-z", os.environ["GITHUB_SHA"]],
        text=True,
    ).split("\0")[:-1]


def api(endpoint, **params):
    url = f"https://sonarcloud.io/api/{endpoint}?{urlencode(params)}"
    with urlopen(url, timeout=30) as response:
        return json.load(response)


def latest():
    analyses = api("project_analyses/search", project=PROJECT, ps=1)["analyses"]
    return analyses[0] if analyses else {"key": ""}


# Index shared files once. Each platform has a separate classpath because
# different Minecraft versions provide classes with identical names.
MODULES = {
    "mod/src/main": ("26.3", "25"),
    "mod/platform/mc1.21.1": ("1.21.1", "21"),
    "mod/platform/legacy-v1": ("1.21.11", "21"),
    "mod/platform/mc26.3": ("26.3", "25"),
    "mod/platform/mc26.4": ("26.4", "25"),
}


def configure():
    settings = {
        "sonar.projectKey": PROJECT,
        "sonar.organization": "hiveko75",
        "sonar.sources": ".github,tools,shaders/tools,mod/build.gradle,mod/mc1.21.1/build.gradle,mod/mc1.21.11/build.gradle",
        "sonar.tests": "tests",
        "sonar.java.test.binaries": str(OUTPUT / "26.3" / "test"),
        "sonar.java.test.libraries": (OUTPUT / "26.3" / "libraries").read_text() + "," + str(OUTPUT / "mock/*.jar"),
        "sonar.python.coverage.reportPaths": "coverage.xml",
        "sonar.python.version": "3.13,3.14",
        "sonar.java.binaries": str(OUTPUT / "26.3" / "main"),
        "sonar.sourceEncoding": "UTF-8",
    }
    names = []
    for path, (version, java) in MODULES.items():
        folder = Path(path)
        name = folder.name.replace(".", "_")
        names.append(name)
        out = (OUTPUT / version).resolve()
        libs = (out / "libraries").read_text()
        if not libs or not any((out / "main").rglob("*.class")):
            raise SystemExit(f"Missing bytecode or dependencies for {version}")
        sources = ["java", "resources"]
        prefix = name + ".sonar."
        settings[prefix + "projectBaseDir"] = folder.as_posix()
        settings[prefix + "sources"] = ",".join(s for s in sources if (folder / s).is_dir())
        settings[prefix + "java.source"] = java
        settings[prefix + "java.jdkHome"] = os.environ[f"JAVA_HOME_{java}_X64"]
        settings[prefix + "java.binaries"] = str(out / "main")
        settings[prefix + "java.libraries"] = libs
        settings[prefix + "coverage.jacoco.xmlReportPaths"] = str(out / "jacoco.xml")
        print(f"{folder} uses Minecraft {version}, Java {java}")
    settings["sonar.modules"] = ",".join(names)
    Path("sonar-project.properties").write_text("".join(f"{k}={v}\n" for k, v in settings.items()))
    (OUTPUT / "previous").write_text(latest()["key"])


def inventory():
    page = 1
    result = []
    while True:
        data = api("components/tree", component=PROJECT, qualifiers="FIL,UTS", ps=500, p=page)
        result.extend((c["language"], c["path"], c["qualifier"]) for c in data["components"]
                      if c.get("language") in LANGUAGES)
        if page * 500 >= data["paging"]["total"]:
            return sorted(result)
        page += 1


def verify():
    revision = os.environ["GITHUB_SHA"]
    previous = (OUTPUT / "previous").read_text()
    expected = sorted((lang, path, "UTS" if path.startswith("tests/") else "FIL")
                      for path in tracked_files() for lang in LANGUAGES if path.endswith("." + lang))
    for _ in range(60):
        analysis = latest()
        if analysis["key"] != previous and analysis.get("revision") == revision:
            actual = inventory()
            if latest()["key"] != analysis["key"]:
                raise SystemExit("Analysis changed during verification")
            if actual != expected or not expected:
                print("Missing:", sorted(set(expected) - set(actual)))
                print("Unexpected:", sorted(set(actual) - set(expected)))
                raise SystemExit(f"Inventory mismatch: {len(actual)} reported, {len(expected)} tracked")
            counts = []
            for lang, name in LANGUAGES.items():
                kinds = [kind for language, _, kind in actual if language == lang]
                counts.append(f"{len(kinds)} {name} files ({kinds.count('FIL')} source, {kinds.count('UTS')} test)")
            message = f"SonarQube analysis {analysis['key']} verified {' and '.join(counts)} at {revision}."
            print(message)
            with open(os.environ["GITHUB_STEP_SUMMARY"], "a") as summary:
                print(message, file=summary)
            return
        time.sleep(10)
    raise SystemExit(f"No new SonarQube analysis for {revision} within ten minutes")


if __name__ == "__main__":
    {"configure": configure, "verify": verify}[sys.argv[1]]()
