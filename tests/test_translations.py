"""Regression tests for the translation tools and CI source inventory."""
import io
import json
import os
from pathlib import Path
import runpy
import sys
import tempfile
import unittest
from unittest.mock import patch
from zipfile import ZipFile

ROOT = Path(__file__).resolve().parents[1]


def run_tool(script, *args):
    with patch.object(sys, "argv", [script, *map(str, args)]):
        return runpy.run_path(str(ROOT / script), run_name="__main__")


class ToolTests(unittest.TestCase):
    def setUp(self):
        work = tempfile.TemporaryDirectory()
        self.addCleanup(work.cleanup)
        self.folder = Path(work.name) / "batch [one]"
        self.parts = self.folder / "parts"
        self.parts.mkdir(parents=True)
        self.write_batch("Sound %1$02d", "Hang %1$02d")

    def write_batch(self, en, hu, namespace="demo"):
        data = {namespace: {"name": {"en": en}}}
        (self.folder / "input.json").write_text(json.dumps(data), encoding="utf8")
        (self.parts / "part.json").write_text(json.dumps({namespace: {"name": hu}}), encoding="utf8")

    def test_placeholders(self):
        for text, expected in [("Hang %1$02d", 0), ("Hang %s", 1), ("Hang", 1)]:
            self.write_batch("Sound %1$02d", text)
            with self.assertRaises(SystemExit) as result:
                run_tool("tools/check.py", self.folder)
            self.assertEqual(expected, result.exception.code)

    def test_shader_batch(self):
        run_tool("shaders/tools/check_shader.py", self.folder)
        merged = json.loads((self.folder / "hu.json").read_bytes())
        self.assertEqual(merged["demo"]["name"], "Hang %1$02d")

    def test_shader_layout(self):
        lang = runpy.run_path(str(ROOT / "shaders/tools/langio.py"))
        path = self.folder / "hu.lang"
        path.write_text("# note\n key  =\tfoo=bar\nempty=\n", encoding="utf8")
        rows = lang["parse"](path)
        self.assertEqual(rows[1][3], "foo=bar")
        lang["write"](path, rows, {"key": "Filmszemcse"})
        self.assertEqual(path.read_text(encoding="utf8"), "# note\n key  =\tFilmszemcse\nempty=\n")
        path.write_text("key=Filmszemcse\n", encoding="utf8")
        run_tool("shaders/tools/fix_terms.py", path)
        self.assertIn("Filmszemcsézettség", path.read_text(encoding="utf8"))

    def test_unrelated_files(self):
        wrong = self.folder / "note.txt"
        wrong.write_text("unchanged", encoding="utf8")
        for script, args in [
            ("shaders/tools/fix_terms.py", [wrong]),
            ("tools/extract_texts.py", [self.folder, wrong]),
            ("tools/check_terms.py", ["--terms", wrong, self.folder]),
        ]:
            with self.assertRaises(SystemExit):
                run_tool(script, *args)
        self.assertEqual(wrong.read_text(encoding="utf8"), "unchanged")

    def test_shader_export(self):
        dest = self.folder / "editor.lang"
        # Suppress the independent pack-copy step. Only the test export may be written.
        with patch.object(Path, "write_bytes"):
            run_tool("shaders/tools/sync_pack.py", "--crowdin", dest)
            with self.assertRaises(SystemExit):
                run_tool("shaders/tools/sync_pack.py", "--crowdin", self.folder / "note.txt")
        self.assertTrue(dest.read_text(encoding="utf8").strip())

    @unittest.skipIf(os.name == "nt", "Windows symlink creation may require elevation")
    def test_links_outside_batch(self):
        destination = self.folder.parent / "other.json"
        destination.write_text("{}", encoding="utf8")
        (self.folder / "hu.json").symlink_to(destination)
        for script in ("tools/check.py", "shaders/tools/check_shader.py"):
            with self.assertRaisesRegex(SystemExit, "outside batch"):
                run_tool(script, self.folder)
        for script, args in [
            ("tools/check_terms.py", ["--terms", self.folder / "hu.json", self.folder]),
            ("tools/extract_texts.py", [self.folder, self.folder / "hu.json"]),
            ("shaders/tools/fix_terms.py", [self.folder / "hu.json"]),
        ]:
            with self.assertRaisesRegex(SystemExit, "Unsafe file path"):
                run_tool(script, *args)
        self.assertEqual(destination.read_text(encoding="utf8"), "{}")

    def test_extract(self):
        with ZipFile(self.folder / "fixture.jar", "w") as archive:
            archive.writestr("assets/demo/lang/en_us.json", '{"name":"Sound"}')
        out = self.folder / "texts.json"
        run_tool("tools/extract_texts.py", self.folder, out)
        self.assertEqual(json.loads(out.read_bytes())["demo"]["en"], {"name": "Sound"})

    def test_terms(self):
        terms = runpy.run_path(str(ROOT / "tools/check_terms.py"))
        self.assertIn("concepts", terms["load_json"](ROOT / "tools/terms.json"))

    def test_term_matching(self):
        contains = runpy.run_path(str(ROOT / "tools/check_terms.py"))["contains"]
        for text, form, lang, expected in [
            ("A másik kezedben tartott étel", "másik kez", "hu_hu", True),
            ("A másik gomb a kézikönyvet nyitja", "másik kéz", "hu_hu", False),
            ("menú de pausa; las reglas del juego", "Menú del juego", "es_es", False),
            ("Ha a játékszabályok engedik (szünetmenü)", "Játékmenü", "hu_hu", False),
            ("Nyisd meg a játékmenüben", "Játékmenü", "hu_hu", True),
            ("als de spelregels en spelmodi het toestaan (pauzemenu)", "Spelmenu", "nl_nl", False),
            ("Otwórz skrzynię", "Skrzynia", "pl_pl", True),
            ("Mit Überfällen", "Überfall", "de_de", False),
            ("Mit Überfällen", "Überfäll", "de_de", True),
            ("Bloc de spéléothème", "Bloc de spéléothème", "fr_fr", True),
            ("v druhé ruce", "druhé ru", "cs_cz", True),
            ("La couleur de l'eau", "Eau", "fr_fr", True),
            ("Kopott rézláda", "Láda", "hu_hu", True),
            ("Fürödj meg porhóban", "Hó", "hu_hu", True),
            ("Suche im Kreativinventar", "Inventar", "de_de", True),
            ("Takarékosság", "Kar", "hu_hu", False),
            ("§c⚠ Alacsony élettartam", "Élettartam: %s / %s", "hu_hu", True),
            ("耐久度が低い", "耐久度", "ja_jp", True),
            ("耐久が低い", "耐久度", "ja_jp", False),
        ]:
            with self.subTest(text=text, form=form):
                self.assertIs(contains(text, form, lang), expected)

    def test_shared_import_requires_explicit_replacement(self):
        merge = runpy.run_path(str(ROOT / "tools/build_pack.py"))["merge_batches"]
        repo = self.folder.parent
        merge(repo, ["26.2", str(self.folder)])
        self.write_batch("Sound", "Más")
        args = ["1.21.1", str(self.folder)]
        with self.assertRaisesRegex(SystemExit, "shared translation"):
            merge(repo, args)
        self.assertFalse((repo / "source/1.21.1/en_us.json").exists())
        merge(repo, ["--replace-shared", *args])
        output = repo / "pack/assets/demo/lang/hu_hu.json"
        self.assertEqual(json.loads(output.read_bytes()), {"name": "Más"})

    def test_target_inventory(self):
        audit = runpy.run_path(str(ROOT / "tools/check_english.py"))
        for path, data in [
            ("mod/build/resources/main/assets/demo/lang/en_us.json", {"stale": "old"}),
            ("pack/assets/demo/lang/hu_hu.json", {"old": "A", "stale": "B"}),
            ("source/1.21.1/en_us.json", {"demo": {"old": "A"}}),
            ("mod/platform/mc26.2/resources/assets/demo/lang/en_us.json", {"new": "C"}),
        ]:
            dest = self.folder / path
            dest.parent.mkdir(parents=True, exist_ok=True)
            dest.write_text(json.dumps(data), encoding="utf8")
        english = audit["english_for"]
        self.assertEqual(english(self.folder, "26.2"), {"new": "C"})
        self.assertEqual(english(self.folder), {"old": "A", "new": "C"})
        target = english(self.folder, "1.21.1")
        self.assertEqual(audit["audit"](self.folder, target, "1.21.1", {"old"})[:2], (1, 1))
        self.assertEqual(len(audit["audit"](self.folder, target)[2]), 1)
        self.assertEqual(english(self.folder, "26.2", dest), {"new": "C"})
        with self.assertRaises(ValueError):
            english(self.folder, "26.2", self.folder / "input.json")

    def test_effective_terms(self):
        terms = runpy.run_path(str(ROOT / "tools/check_terms.py"))
        context = terms["pack_context"]("1.21.1", None, {})
        path = ROOT / "pack/assets/dnt/lang/hu_hu.json"
        self.assertTrue(terms["is_pack_file"](path))
        english, pairs = terms["pack_pairs"](path, context)
        key = "advancement.dnt.nether.find_skeleton_tower"
        self.assertIn(key, english)
        self.assertIn("összes", dict(pairs)[key])
        overrides = ROOT / "overrides/hu_hu.json"
        self.assertIn((key, dict(pairs)[key]), terms["pack_pairs"](overrides, context)[1])
        self.assertEqual(terms["check_file"](path, {}, {"concepts": {}}, [], context), (0, 0))

    def test_partial_snapshot_and_shared_override(self):
        terms = runpy.run_path(str(ROOT / "tools/check_terms.py"))
        path = ROOT / "pack/assets/dnt/lang/hu_hu.json"
        key = "structure.dnt.shrine_combat_tier_6"
        shared = json.loads(path.read_bytes())
        for version in ("1.21.11", "26.1.2", "26.2", "26.3", "26.4", "1.21.1"):
            with self.subTest(version=version):
                context = terms["pack_context"](version, None, {})
                english, pairs = terms["pack_pairs"](path, context)
                self.assertEqual(len(shared), len(pairs))
                if version in ("1.21.11", "26.1.2", "26.2"):
                    self.assertEqual("Combat Shrine Tier VI", english[key])
                    self.assertEqual("VI. szintű harci szentély", dict(pairs)[key])
                else:
                    self.assertEqual(shared[key], dict(pairs)[key])
                if version == "1.21.11":
                    self.assertGreater(context.unpaired, 0)
                    self.assertEqual(len(shared), context.matched + context.unpaired)
                    self.assertIn("újonc", dict(pairs)["advancement.dnt.story.librarian_ancient_city"])

    def test_target_commands(self):
        for name in ("en_us", "hu_hu"):
            (self.folder / f"{name}.json").write_text("{}", encoding="utf8")
        path = ROOT / "pack/assets/dnt/lang/hu_hu.json"
        inventory = self.folder / "inventory.json"
        active = self.folder / "active.json"
        castle = "advancement.dnt.end.find_end_castle"
        ship = "advancement.dnt.end.find_end_ship"
        active.write_text(json.dumps({castle: True, ship: True}), encoding="utf8")
        inventory.write_text(json.dumps({castle: "Find the End Castle"}), encoding="utf8")
        args = ["--game", self.folder, "--target", "1.21.1", path]
        audit = ["--target", "1.21.1", "--inventory", inventory, "--active", active]
        self.assert_exit(2, "tools/check_terms.py", *args)
        self.assert_exit(2, "tools/check_terms.py", *args, "--inventory", inventory)
        self.assert_exit(2, "tools/check_terms.py", *args, *audit[2:])
        self.assert_exit(1, "tools/check_english.py", *audit)
        outside = self.folder / "outside.json"
        outside.write_text('{"other": true}', encoding="utf8")
        self.assert_exit(2, "tools/check_terms.py", *args, *audit[2:-1], outside)
        inventory.write_text(json.dumps({castle: "Find the End Castle", ship: "Find a Lone End Ship"}),
                             encoding="utf8")
        self.assert_exit(0, "tools/check_terms.py", *args, *audit[2:])
        self.assert_exit(0, "tools/check_english.py", *audit)
        self.assert_exit(0, "tools/check_english.py")
        with self.assertRaisesRegex(SystemExit, "independent"):
            run_tool("tools/check_english.py", *audit[:-1], inventory)

    def assert_exit(self, code, script, *args):
        with self.assertRaises(SystemExit) as result:
            run_tool(script, *args)
        self.assertEqual(code, result.exception.code)

    def test_shader_contents(self):
        jars = runpy.run_path(str(ROOT / "tools/check_jars.py"))
        files = jars["expected_files"]("1.21.1")
        shaders = [key for key in files if key.endswith(".lang")]
        self.assertEqual(len(shaders), 4)
        self.assertTrue(all(isinstance(files[key], bytes) and files[key] for key in shaders))

    def test_missing_shader_rejected(self):
        verify = runpy.run_path(str(ROOT / "tools/check_jars.py"))["verify"]
        entry = "io.github.hiveko.vanillafinest.translations.HungarianPacks"
        metadata = {"id": "modpack-translations", "version": "test", "entrypoints": {"client": [entry]}}
        shader = "resourcepacks/hungarian/assets/modpack-translations/shader_lang/bliss/hu_hu.lang"
        expected = {"expected_files": lambda _: {shader: b"expected"}}
        with patch.dict(verify.__globals__, expected), ZipFile(io.BytesIO(), "w") as archive:
            archive.writestr("fabric.mod.json", json.dumps(metadata))
            archive.writestr(entry.replace(".", "/") + ".class", b"")
            with self.assertRaisesRegex(ValueError, "expected one copy"):
                verify(archive, "26.4", "test")
            archive.writestr(shader, b"wrong")
            with self.assertRaisesRegex(ValueError, "incorrect"):
                verify(archive, "26.4", "test")

    def test_pack_destinations(self):
        merge = runpy.run_path(str(ROOT / "tools/build_pack.py"))["merge_batches"]
        repo = self.folder.parent
        for args in [["../bad"], ["--into", "../other", "26.4"]]:
            with self.assertRaises(SystemExit):
                merge(repo, args)
        args = ["--into", "addons/demo", "26.4", str(self.folder)]
        merge(repo, args)
        output = repo / "addons/demo/assets/demo/lang/hu_hu.json"
        self.assertEqual(json.loads(output.read_bytes()), {"name": "Hang %1$02d"})
        self.write_batch("Name", "Nev", "../escape")
        with self.assertRaises(SystemExit):
            merge(repo, args)


class InventoryTests(unittest.TestCase):
    def setUp(self):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        self.root = Path(temp.name)
        env = patch.dict(os.environ, {"RUNNER_TEMP": temp.name, "GITHUB_SHA": "HEAD",
                                      "GITHUB_STEP_SUMMARY": str(self.root / "summary")})
        env.start()
        self.addCleanup(env.stop)
        self.analysis = runpy.run_path(str(ROOT / ".github/sonar/analysis.py"))
        self.output = self.analysis["OUTPUT"]
        self.output.mkdir()
        (self.output / "previous").write_text("before")
        self.files = [{"path": "tools/check.py", "language": "py", "qualifier": "FIL"},
                      {"path": "tests/Test.java", "language": "java", "qualifier": "UTS"}]

    def test_inventory(self):
        verify = self.analysis["verify"]
        latest = {"analyses": [{"key": "after", "revision": "HEAD"}]}
        inventory = {"paging": {"total": 2}, "components": self.files}
        with patch.dict(verify.__globals__, {
                "api": lambda endpoint, **kw: inventory if endpoint == "components/tree" else latest,
                "tracked_files": lambda: ["tools/check.py", "tests/Test.java"]}):
            verify()
            self.assertIn("1 Java", (self.root / "summary").read_text())
            self.files.pop()
            with self.assertRaisesRegex(SystemExit, "Inventory mismatch"):
                verify()

    def test_stale_analysis(self):
        verify = self.analysis["verify"]
        with patch.dict(verify.__globals__, {
                "latest": lambda: {"key": "other", "revision": "stale"},
                "tracked_files": lambda: ["tools/check.py"]}), patch("time.sleep"), \
                self.assertRaisesRegex(SystemExit, "No new SonarQube analysis"):
            verify()

    def test_paginated_inventory(self):
        inventory = self.analysis["inventory"]
        def page(endpoint, **params):
            return {"paging": {"total": 501}, "components": [self.files[params["p"] - 1]]}
        with patch.dict(inventory.__globals__, {"api": page}):
            self.assertEqual(len(inventory()), 2)

    def test_remote_response(self):
        api = self.analysis["api"]
        with patch.dict(api.__globals__, {"urlopen": lambda *a, **kw: io.BytesIO(b'{"analyses": []}')}):
            self.assertEqual(self.analysis["latest"](), {"key": ""})
        with patch("subprocess.check_output", return_value="example file.py\0"):
            self.assertEqual(self.analysis["tracked_files"](), ["example file.py"])
