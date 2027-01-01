# The mod

Modpack Translations' code: what each module does and how. The overview is in the
[repository's README](../README.md).

## Iris texts (all versions)

The four older versions (26.2, 26.1.2, 1.21.11, 1.21.1) have both parts since 1 January 2027, for Iris 1.11.2, 1.11.3,
1.10.7 and 1.8.14. Iris's own code for its texts is the same in all six. The files for 26.2, 26.1.2 and 1.21.11 are in
`platform/legacy-v1`; 1.21.1 has its own in `platform/mc1.21.1`, because the game class is called `ResourceLocation`
there and `loadFrom` ends with `ImmutableMap.copyOf`.

- **Resource packs can translate Iris again (26.3 with Iris 1.11.7, 26.4 with Iris 1.12.5).** Iris copies its own language file
  into Minecraft's texts again each time the next mod's language file is read, so a resource pack's
  Iris texts were always overwritten (in Hungarian, Iris's own "Be-" / "Ki-" stayed on every shader
  on/off button). When the texts are finished, Iris's language files are read once more in the normal
  order, Iris's own first and resource packs on top. Only Iris's own texts are affected.
- **Shader menu texts from resource packs (26.3 with Iris 1.11, 26.4 with Iris 1.12).** A shader pack's settings menu is
  translated by the language files inside the pack, and a pack without one for the game's language
  shows English (Complementary only has English). A resource pack can now supply the missing texts:
  `assets/modpack-translations/shader_lang/index.json` lists which shader pack names (regular
  expressions) use which folder, and `shader_lang/<folder>/<language>.lang` holds the texts in the
  shader's own file format. The shader pack is never opened, copied or changed; Iris is only handed
  the texts when it asks for them, and a text the shader pack has itself always wins.

## Hard-coded texts module (all versions; the list below is the one of 26.3)

Some mods write their texts straight into their code instead of a language file, so no resource pack can
translate them and English players sometimes see raw option ids. This module makes them normal texts:
when one of the listed classes loads and its mod is installed, each listed text the class uses is looked
up under a `modpack-translations.<mod>.<name>` key, with the mod's own text as the fallback. The English
is in this mod's `en_us.json` (readable names where the mod showed ids); other languages come from
resource packs (the built-in Hungarian Translations pack has them).

- **Screenshot Gallery 2.1:** the gallery, its menus, messages and settings screen.
- **Better Advancements 0.6:** the settings screen (it showed ids like `defaultUncompletedIconColor`),
  the tooltips and the criteria detail explanation.
- **Head Tracker 0.5:** the compass letters N, E, S, W on the locator bar.
- **Cloth Config:** "Value: %d" on sliders and the "Search..." field.
- **Better Happy Ghast Controls 1.0.6:** its whole settings screen (profiles, speeds, toggles, server
  settings, the delete dialog).
- **Debugify 26.3:** the bug titles on its settings screen (Debugify keeps them in its code; the explanations
  under them were already translatable).
- **SpectreLib 0.23 (inside Cherished Worlds):** the values of an option with fixed choices (NONE,
  FAVORITED, ALL) and the "Allowed Values:" line in its tooltip. Option names and descriptions are normal
  texts (`<key>.name`, `<key>.description`), which the Hungarian pack fills in.
- **macOS Input Fixes 1.16:** its eight options on the Mouse Settings screen (names, tooltips, ON/OFF).
- **Key Overlay (26.3):** its whole settings screen (12 texts).
- **Mouse Tweaks 2.31:** its whole settings screen, with the value names (17 texts).
- **Network Protocol Disconnect 2.0.0:** its settings screen (5 texts; the title is the mod's name).
- **Toggle Nametags 2.7.9:** its settings screen (options with their values, Yes/No, the Essential note,
  the back buttons) and its chat messages. Its key binding names are already translation keys (the English
  labels), which the Hungarian pack fills in.
- **EMF Compat Core 2.4.0:** its settings screen and the options its addons put there (Core, Not Enough
  Animations: names, value descriptions, On/Off), looked up when the screen draws them.
- **MiniHUD 0.41:** the world time line when `dateFormatMinecraft` is the packs' "Day {DAY_1}" (or
  MiniHUD's own default), so each language can write the day its own way ("{DAY_1}. nap"). A format the
  player typed in stays as it is.
- **Axiom 6.2:** its chat messages (49): the three tips on joining a world, the server permission and
  restriction notices, blueprint and schematic messages, "Pasted entity", and since 6.2 the failed copy,
  paste and placement notices, the decorated pot notices of Tinker and the blocked image annotation warning.
  The "[Axiom]" prefix stays. Messages the server sends (also in single player) stay English.

The list is `platform/mc26.3/resources/modpack-translations.texts.json`; `mixin.texts.HardcodedTextsMixin`
lists the same classes. Texts not in the list are not touched, and when a mod update changes a text, that
text simply stays in the mod's words. A text built from values ("Delete 3 screenshots?") is listed with
`%s` and keeps its values in the translation (`%1$s` lets a translation leave out the English plural "s").

The four older versions (26.2, 26.1.2, 1.21.11, 1.21.1) have the module since 1 January 2027. Their lists
(`platform/mc<version>/resources/modpack-translations.texts.json`) are the 26.3 list without Essential, cut down to
the mods of each pack and to the classes that have at least one of the texts in the pack's version of the mod. Run on
the packs' mod files, the 26.3 list changes 486 places, the older ones 478 (26.2), 473 (26.1.2), 468 (1.21.11) and 356
(1.21.1). The difference is texts that an older version of a mod words differently; they stay in the mod's words.
Most of them are Screenshot Gallery 1.2 on 1.21.1. `platform/legacy-v1` has one class list for 26.2, 26.1.2 and
1.21.11 (every class of the three lists; the plugin applies it only to the classes in the running version's list),
and 1.21.1 has its own. On 1.21.11 and 1.21.1 other mods call `Component.literal` under its intermediary name
(`class_2561.method_43470`), so `TextPatcher` looks for both names.

## Data pack texts module (all versions)

Many data packs write their advancement titles and descriptions, and some chat or action bar messages, as plain
English text instead of a translation key, so no resource pack can translate them and changing the data packs
would mean editing other people's work. This module looks at those texts as the game receives them
(`DisplayInfo.title()/description()`, the system chat, action bar, title and subtitle packets): each plain part
is looked up under `modpack-translations.dp.<the exact English text>`, and when the current language has that
key, the part becomes a translatable text with the English as its fallback, keeping its colour. Without a
translation nothing changes, so English is untouched. The keys are written with the English text itself, e.g.
`"modpack-translations.dp.Angry Bee": "Dühös méh"` (Hungarian Translations has them in
`assets/vanilla_finest/lang/hu_hu.json`). The mixins are in the optional list (`mixin.datapacktexts`).

The four older versions (26.2, 26.1.2, 1.21.11, 1.21.1) have the module since 1 January 2027: the same code in
`platform/legacy-v1` and `platform/mc1.21.1`, with one difference. Up to 26.2 `DisplayInfo` is a class with
`getTitle()` and `getDescription()`, so the mixin hooks those; from 26.3 on it is a record with `title()` and
`description()`. The keys are the ones made for 26.3. Nearly all of them are advancement texts of All Mob Heads,
which is the same file on 26.2 and 26.1.2. 1.21.11 and 1.21.1 have All Mob Heads V10.21, which words 110 of its 785
texts differently (drop chances, rename hints, category names); these have keys of their own. Every version has
`assets/vanilla_finest/lang/en_us.json` with each key's own English, so an English game with Hungarian as the
second language (Language Reload) stays English.

## Extreme Sound Muffler module (any Extreme Sound Muffler version; all versions)

The Blocks list shows block names in the game's language. ESM names each block once, when it first fills its
block cache, and saves that cache, so the names stayed in the language of that first start (English on a new
instance). The module maps such an English name back to the block (from the en_us language files) and shows
the current language's name. Only the shown text changes; ESM's saved names and muffled blocks stay as they are.
Searching still matches ESM's saved (English) names.

## Gnetum module (needs Gnetum 4.7.0 or 4.8.0; all versions)

Gnetum's page in Sodium's Video Settings (*Gnetum*: General, Elements) follows the current language. Gnetum
builds the page once, when the game has loaded, and turns its HUD element names and their tooltips into
plain text at that moment, so a language picked later (the setup screen adds the computer's language on a
first start) or a resource pack added later only reached them after a restart. Now:

- the element names use Gnetum's own keys (`gnetum.config.element.<id>`, ":" written as "."), looked up each
  time they are drawn, with Gnetum's English name made from the id as the fallback;
- their tooltips use `gnetum.config.element.<id>.tooltip` the same way, also when a tooltip only exists in
  the current language;
- the page names "General" and "Elements" and the "3 passes" value of *Number of Passes*, which are
  English in Gnetum's code, are `modpack-translations.gnetum.page.general`, `.page.elements` and
  `.passes` ("%s passes"), so resource packs can translate them.

The Hungarian Translations pack has all of them.

## How it works

- Hard-coded texts: `HardcodedTextsMixin` is empty and only applied to listed classes whose mod is
  installed; `MixinPlugin.postApply` hands the class to `TextPatcher`, which puts a call to `Texts`
  after each listed text constant (`Texts.tr`) and string concatenation (`Texts.concat`), and, where a
  group says so, before `Component.literal` (`literal`), after reading a static text array (`arrays`) or
  after listed methods that return a text (`calls`, MiniHUD's `ConfigString.getStringValue`).
  Priority 2000, so code other mods' mixins put into a class (Head Tracker in `LocatorBar`) is there.
- Gnetum: `GnetumSodiumPageMixin` (optional configuration) changes `SodiumEntrypoint`: the two
  `OptionPageBuilder.setName` calls and the "passes" formatter lambda get translatable texts, the element's
  `EnumOptionBuilder.setName` gets `GnetumTexts.name(id)` (the map entry's key, via MixinExtras `@Local`),
  and the tooltip lambda's name, "has tooltip" flag and tooltip text are replaced at its start. No target
  names a Minecraft class, so the same mixin works on 1.21.x, where Loom remaps in place.

## Building

GitHub Actions: *Build* builds every jar; *Release* builds them and publishes a release with the
version's `CHANGELOG.md` section as notes. Locally, in this folder (Java 25 and 21):

```
./gradlew build -Pmc=26.3        # or 26.4, 26.2, 26.1.2 -> build/libs
./gradlew -p mc1.21.11 build     # -> mc1.21.11/build/libs
./gradlew -p mc1.21.1 build      # -> mc1.21.1/build/libs
```

The 26.3 build copies `../pack` and `../addons/*` into the jar as built-in resource packs
(`resourcepacks/hungarian…`, registered by `HungarianPacks`). Client-side only; no settings file.
