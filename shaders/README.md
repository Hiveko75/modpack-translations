# Hungarian shader menus

Iris reads a shader's menu texts only from the shader's own `shaders/lang` folder, so these can't go into the
resource pack; each file is meant for the shader's developer (or, for Mellow v3.5 Fix, our own release).

| Folder | Made from | Texts | Goes to |
|---|---|---|---|
| euphoria-patches | Euphoria Patches 1.11.2 en_US.lang (= langFiles main, 22 Nov), plus the 76 texts langFiles main had added by 31 Dec (877ca7e, for 1.12) | 2,376 + 76 | SpacEagle17, Crowdin project EuphoriaPatchesShader |
| complementary | Complementary Reimagined/Unbound r5.10 en_US.lang (855 texts shared with EP) | 865 | EminGT |
| bliss | Bliss 3.0.0 en_us.lang (Modrinth, 1 Jan 2027) | 1,007 | X0nk/Bliss-Shader (pull request) |
| eclipse | Eclipse unstable e89e6c6 en_us.lang (417 texts shared with Bliss) | 1,118 | Merlin1809/Eclipse-Shader (pull request) |
| mellow | Mellow 3.5 en_US.lang | 325 | in Mellow v3.5 Fix v3.5-fix2; TheCMK (Codeberg) |

Each file keeps the English file's lines and order; only the values are translated. Rules and words:
../tools/STYLE.md (one file for all Hungarian texts); check: `python3 -I tools/check_shader.py <batch>`.
Translated 27 Nov 2026 (Fable helpers, reviewed); not yet checked in game.

## How the texts reach the game
- **In the Vanilla Finest packs:** the resource pack carries them (`pack/assets/modpack-translations/shader_lang/`,
  copied from here by `tools/sync_pack.py`; run it after every change), and Modpack Translations hands them to
  Iris on all six versions. The shader packs are not changed. Mellow is our own fork and has its file built in.
- **Officially:** Euphoria Patches through Crowdin (only texts the English file has:
  `python3 -I shaders/tools/sync_pack.py --crowdin <file>` writes the file without the tooltips listed in
  `euphoria-patches/extra_keys.txt`), Bliss and Eclipse as pull requests. Complementary takes no translations.
