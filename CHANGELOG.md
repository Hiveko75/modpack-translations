# Changelog

## Unreleased

- CBBG 1.5.1 is now in all six packs, so the four texts about the colour format no longer offer rgba32f on 26.3
  and 26.2 either. The override that kept the old wording there for CBBG 1.5.0 is removed.

## 1.2.0

- Hungarian Translations and the optional editor packs are available on all six Minecraft versions.
- Added Hungarian text for mod settings, shortcuts and messages including Respackopts, LibJF, AsyncParticles
  and ModernFix. Flashback supports both sets of timeline scroll keys. Updated MaLiLib’s block state label.
- Matched the wording and formatting of older mods, including Jade, MiniHUD, Sodium and CBBG.
- CBBG 1.5.1: Hungarian for its new setting "Preload pipelines" ("Pipeline-ok előtöltése") and its description.
  The packs for 26.1.2, 1.21.11 and 1.21.1 have CBBG 1.5.1. The other three still have 1.5.0, which does not use
  these two texts.
- CBBG 1.5.1 on 26.1.2, 1.21.11 and 1.21.1: four texts about the colour format no longer offer rgba32f, which
  1.5.1 dropped (two command help lines, the rgba8 message and the status line of the settings screen). 26.2 and
  26.3 keep the wording with rgba32f for CBBG 1.5.0.
- "Resource pack" is "forráscsomag" everywhere, as in the game: nine texts of ModernFix, Respackopts, Polytone and
  EMF Compat said "erőforráscsomag". The term check now stops on that word.
- Banner patterns have one name each, chosen by Hiveko from their pictures: the ten items are "Csipkézett szegélyű",
  "Téglafal", "Creeper", "Virág", "Koponya", "Mojang", "Disznóorr", "Földgömb", "Légörvény" and "Széllökő zászlóminta",
  and the pattern names on banners follow where the word differed ("csipkézett szegély", "téglafal", "légörvény").
  The plain border is "szegély" too (the game says "ráma"), and the two indented patterns say "csipkézett fő" and
  "csipkézett talp" (the game says "fogas"). The two diagonal bands are "átlós sáv" and "bal átlós sáv" (the game
  says "harántpólya"): 128 banner texts in all, 16 colours each. The game's own name for eight of the items is just
  "Zászlóminta".
- Removed five more folders of mods that no pack ships (74 texts: the settings screens of Name Tag Upgrade and Cut
  Through, Fly Speed Modifier, Cull Leaves, Flashback Settings) and four Mod Menu descriptions (Flashback Settings,
  Fly Speed Modifier, Kuma API, Shogi API). Polytone and Bobby stay in, though no pack ships them either.
- The off hand is "másik kéz" in four more texts (AppleSkin, Jade, Xaero's Better PVP), as in the rest of the pack, and
  the two banner patterns with the pack's own names say "zászlóminta" like the game's other banner patterns.
- Removed the texts of 18 more mods that the packs no longer ship (814 texts): Salt's Anti-Aliasing, Gamma Utils,
  Dynamic FPS, Balm with Kuma API, LAN World Plug-n-Play, Name Tag Upgrade, Immersive Storms, Particle Core, Lumina,
  Locked In Slots, Head Tracker, Skyboxify, Better Happy Ghast Controls, GUI Scaler, JJElytraSwap, Toggle Nametags,
  Cut Through and MicroDurability. With them go the code texts of eight groups on 26.3 and 26.4 (162 texts: Better
  Happy Ghast Controls, Puzzles Lib's settings screen, Toggle Nametags, Key Overlay, Head Tracker, Lumina, Skyboxify,
  Immersive Storms), their 15 coloured variants in the Colourful Containers add-on and 29 Mod Menu descriptions.
- Removed the Hungarian texts of Client Tweaks (127) and Reach Behind (34) and their two Mod Menu descriptions.
  None of the six packs ships these mods any more. The 13 settings texts of Reach Behind in the mod's code texts
  (26.3 and 26.4) are out as well, and so are the two Client Tweaks texts of the Colourful Containers add-on.
- Reworded 18 mod texts after reading the term warnings of the whole pack. The pause screen is "játékmenü" as in the
  game (Flashback, Simple Music Control, Essential) and raids are "roham" (Essential, Gnetum). One or two texts each
  in Leawind's Third Person, Litematica, Tweakeroo, Atmospherics and MiniHUD. The term list knows "main hand" now.
- Dungeons and Taverns on 1.21.1 now asks players to find the End castle and ship.
  Piglin advancement titles on 1.21.1 and 1.21.11 follow their respective versions.
  The two remnant names follow the English labels on 1.21.11, 26.1.2 and 26.2.
- The terminology checker reports partial results for missing English pairs even with an inventory.
- Translation checks now report target-specific English coverage and check packaged shader files. Batch imports protect existing shared wording.
- Added Hungarian for 33 older Dungeons and Taverns texts, and own wording where the older versions say something else. See the details below.
- Reworded 27 Dungeons and Taverns texts after a review, and trial chambers are "Küzdőtér" everywhere. See the details below.
- 3D Remix's settings have their proper names in all 17 languages before the pack is applied too. The title is "3D Remix"
  instead of "Three D Remix". (Added on 31 December, after the first 1.2.0 files.)
- **Hungarian for the mod updates of 1 January** (added after the 1.2.0 files):
  - Bliss 3.0.0: the fog start height of the weather profiles. The flashlight's bounced light is no longer called broken.
  - Voxy Server Side 0.26: far players on Xaero's maps, and the map marker status.
  - Blur+ 6.4: the setting that keeps the HUD sharp behind screens.
  - Better Block Entities 1.5 (26.3, 26.4): the new description of the banner graphics.
  - 26.4 only: Inventory Item Groups 1.7, one text of Simple Config Lib 3.2, and the mark after block sound sets in
    Sound Physics Remastered's lists.
  - Older versions: ViaFabricPlus' description names Bedrock, and InvMove no longer mentions 26.x on 1.21.11 and 1.21.1.
- **Essential on 26.4 (Essential edition):** Essential's menus are Hungarian there too, as on 26.3. The 26.4 file only had
  Essential's own language file (key names, notifications) in Hungarian. Now it also has the 678 texts written into
  Essential's code: settings, the social menu, the wardrobe, pictures, world hosting, notices and messages. The list, its
  207 classes and the step that adds them after Essential's loader are the same as on 26.3, because these classes hold
  the same texts in Essential 1.5.3 for 26.3 and for 26.4. (Added on 1 January, after the 1.2.0 files.)
- **Shader menus in Hungarian on 26.2, 26.1.2, 1.21.11 and 1.21.1:** the settings menus of Bliss, Eclipse, Complementary
  and Euphoria Patches take their Hungarian texts from the built-in pack there too, and the pack's wording for Iris's own
  texts wins over Iris's language file. The texts were in these files already; the code that hands them to Iris was only
  in 26.3 and 26.4. Made for the Iris of each pack: 1.11.2, 1.11.3, 1.10.7 and 1.8.14. With another Iris version the
  module stays off and the log says so. (Added on 1 January, after the 1.2.0 files.)
- **Texts written into mods' code on 26.2, 26.1.2, 1.21.11 and 1.21.1:** the module that makes such texts translatable
  was only in 26.3 and 26.4, so on the older versions these texts stayed English although their Hungarian was in the
  file. Now the four older versions have the module and a list of their own: the 26.3 list without Essential, cut down
  to the mods and classes of each pack (Screenshot Gallery, Better Advancements, Axiom's messages and screens, Debugify,
  EMF Compat, Mouse Tweaks, Iris and others). Of the 486 places the list changes in the mods of 26.3, 478 are found on
  26.2, 473 on 26.1.2, 468 on 1.21.11 and 356 on 1.21.1. The rest are texts that an older version of a mod words
  differently, and they stay English: most of Screenshot Gallery 1.2 on 1.21.1, and a few texts of Atmospherics, Cloth
  Config, Elytra Trails, Better Advancements and others. Debugify 1.21.1+1.1 does not have its bug titles in its file,
  so whether they are translated on 1.21.1 is not known. (Added on 1 January, after the 1.2.0 files.)
- **Data pack texts on 26.2, 26.1.2, 1.21.11 and 1.21.1:** advancement titles and descriptions that data packs write as
  plain English (nearly all from All Mob Heads) are Hungarian on the older versions too. The Hungarian was in these
  files already; the code that looks the texts up was only in 26.3 and 26.4. On 26.2 and 26.1.2 almost every such
  text has Hungarian. 1.21.11 and 1.21.1 have an older All Mob Heads (V10.21) that words 110 of its 785 texts
  differently: drop chances ("1% + 2% per looting"), rename hints and category names. These are translated too. The
  older versions also got the English file for these keys that 26.3 and 26.4 have, so an English game with Hungarian
  as the second language keeps these texts English. (Added on 1 January, after the 1.2.0 files.)
- **Enderman:** three All Mob Heads texts said "bevégző"; they now use the game's word, Enderman.
  (Added on 1 January, after the 1.2.0 files.)
- **Extreme Sound Muffler on the older versions:** its block and sound lists use the game's language on 26.2, 26.1.2,
  1.21.11 and 1.21.1 too, and the search field finds those names. The code was only in 26.3 and 26.4, while the names
  were already in every file. The older packs have Extreme Sound Muffler 4.04, 4.05 and 4.07, which build their lists
  and their search like 4.06. Some sounds have no subtitle in the older game versions (105 on 1.21.1, 99 of them the
  blocks' "fall" sounds; two riding sounds on the other three; six Atmospherics weather sounds on 26.1.2). They get
  the name the newer versions show, in English and Hungarian, so no sound of the packs keeps its id. (Added on
  1 January, after the 1.2.0 files.)
- **Extreme Sound Muffler, two names:** the loom and stonecutter selection sounds are "Szövőszék – minta kiválasztva"
  and "Kővágó – recept kiválasztva", with a dash instead of a colon. Extreme Sound Muffler 4.07 (1.21.1) and 4.08 (26.4)
  swap the two halves of a row text that has one colon.
  The four hanging sign names in its sound list say "függőtábla", the game's word (were "függő tábla").
  (Added on 1 January, after the 1.2.0 files.)
- **Editors on the older versions:** Axiom's editor and Flashback's replay editor stay fully English while their
  Hungarian add-on is off on 26.2, 26.1.2, 1.21.11 and 1.21.1 too. The add-on packs were already in every file, but the
  code was only in 26.3 and 26.4, so with an add-on off the editor came out half Hungarian there. Made for Axiom 6.2
  on all four, Flashback 0.43 on 26.2 and 26.1.2, and Flashback 0.39 on 1.21.11 and 1.21.1. (Added on 1 January, after
  the 1.2.0 files.)
- **Der's Shaded Font settings:** the 37 texts of the font pack's settings screen (Respackopts) are in Hungarian.
  (Added on 1 January, after the 1.2.0 files.)
- **Euphoria Patches 1.12, ahead of the packs:** Hungarian for the 76 menu texts its English file has gained since
  1.11 (WindLink tuning, leaves on the ground, winter look of snowy biomes, ACT tint). The packs still have 1.11.8,
  which does not use them; the nine texts 1.12 rewords keep their 1.11 Hungarian until the packs update.
  (Added on 1 January, after the 1.2.0 files.)
- **Hungarian packs only with Hungarian, on the older versions too:** on 26.2, 26.1.2, 1.21.11 and 1.21.1 Hungarian
  Translations and its two editor add-ons are now listed only while Hungarian is one of the chosen languages, as on
  26.3 and 26.4. Until now they stayed in the pack list in every language there.
  (Added on 1 January, after the 1.2.0 files.)
- **Wording:** "képpont" is "pixel" in every mod text now, as in the shader menus (13 texts of 11 mods). Litematica's
  lowest thread profile is "Gyenge gépekhez" instead of "Krumpli", as in MiniHUD. The poplar hanging sign is "Nyárfa
  függőtábla", like the other hanging signs. (Added on 1 January, after the 1.2.0 files.)
- **Dungeons and Taverns on the older versions:** 26.2, 26.1.2 and 1.21.1 carry an older Dungeons and Taverns, with
  texts that 6.2.0 no longer has. These 33 are in Hungarian now: maps (tavern, village, shrine tiers, ancient city, End
  lighthouse), two advancements, the savanna well and, on 1.21.1, the pack's own potions and arrows ("Lebegés
  bájitala", "Enyészet nyila"), named as in 6.2.0. The pack version of 1.21.11 (5.1.0) has no text without Hungarian.
  These changes came after the published 1.2.0 files.
- **Dungeons and Taverns, texts the older versions word differently:** eight texts say something else in the older
  packs than in 6.2.0, and now have their own Hungarian there. On 26.2 and 26.1.2: the tier VI shrine is "VI. szintű
  harci szentély" (Combat, not Ominous), the Nether advancement names the four towers, and the credits line lists the
  names of that version. On 1.21.1: the tavern quest, the Nether advancement, the piglin outstation, the Ghasted
  enchantment and the credits line. On 1.21.11 (5.1.0): the same three as on 26.2, and the 14 librarian advancements,
  which there say to level a novice librarian up in the structure ("Léptess szintet egy újonc könyvtárossal …").
  The other differences (mostly "Buried" added to map names, spelling and capitals, other reworded titles) keep the shared
  text. (Added on 1 January, after the 1.2.0 files.)
- **Dungeons and Taverns wording:** 27 texts reworded after a review of all 714. They now use the names the pack itself
  uses: "Eltemetett bánya térképtekercse", "Erdei ház", village maps as "… falu térképe", snowy taverns and wells as
  "Havas …". Game words: "Ender szeme figyel", "Viharban", "struktúra". One Hungarian for one English: "Csonttörő",
  "Hibás varázslat". Three miniboss advancements lost their clumsy ending,
  and Aerial's Bane is "Légi lények veszedelme". (Added on 1 January, after the 1.2.0 files.)
- **Trial chambers are "Küzdőtér" everywhere, as in the game:** the buried map was the one vanilla name the pack
  called "próbakamrák" (it came in with the Bedrock names); it is "Elásott küzdőtér térképe" again, and the Dungeons
  and Taverns chart beside it is "Elásott küzdőtér térképtekercse". (Added on 1 January, after the 1.2.0 files.)

## 1.1.0

- **The mod updates of 28 December** (the 1.1.0 files were replaced):
  - Gnetum 4.8.0 is accepted on every version, not only on 26.4. The class the module changes is the same as in 4.7.0
    apart from the version number in all six files (26.4.1, 26.3, 26.2, 26.1.2, 1.21.11, 1.21.1), and 4.8.0 has no new
    text.
  - Detail Armor Bar Reconstructed 5.4.0 (26.3, 26.4): Hungarian for its 12 new texts (HUD Layout, Show Held Items,
    Durability Format) and the changed description of the durability HUD. Its sliders and the number input are gone, so
    the module's six texts for them and the two classes it changed there were removed.
  - EclipseUI 1.1.0 (26.3, 26.4): Hungarian for its 15 new texts (the HUD editor, its anchor names, Reset All, Cancel,
    Open).
  - 26.4 only: Litematica 0.30.3 (five new texts, two descriptions with a new last line), MaLiLib 0.31.2 (three),
    MiniHUD 0.42.2 (four, the speed averaging setting).
- **26.4: the modules follow the pack's new mod versions** (27 Dec; the 1.1.0 file for 26.4 was replaced). Gnetum 4.8.0:
  its page in Video Settings follows the game's language again (the class the module changes is the same as in 4.7.0
  apart from the version number). Iris 1.12.5: resource packs' Iris texts win over Iris' own language file, and shader
  menus take missing texts from resource packs; both were off, because the lists named Iris 1.11 only, and Iris 1.12.5
  has the same code in the two classes involved. Axiom 6.2: the editor stays English while its Hungarian add-on is
  off, as on 26.3. No text changed.
- **New name: Modpack Translations** (was Vanilla Finest Translations). The mod id is now `modpack-translations`. The
  built-in resource packs keep their place and stay on or off as they were: their saved ids are updated on the first
  start. When the old jar is still in the mods folder, only the new one is loaded. (24 Dec.)
- **Mod icon of its own:** a globe with a speech bubble on orange, in the pixel style of the other Vanilla Finest mods, in
  place of the modpack's grass block. (22 Dec.)
- **Better Block Entities 1.5.1:** Hungarian for the new choices of the Christmas chest setting (Vanilla, On, Off).
  (24 Dec.)
- **Every mod text of the six packs has Hungarian now**: 1,284 texts in 63 mods were added. (Added on 19 Dec with
  the four entries below it; the 1.1.0 files were replaced.) The mod files
  of all six packs (26.4, 26.3, 26.2, 26.1.2, 1.21.11, 1.21.1) were read; a text counts as missing when neither
  the mod nor this pack has Hungarian for it.
  - New mods and new versions in the 26.4 pack: e4all (86 texts, under both of its text groups), Bobby (23), Simple Config Lib (39), Particle
    Effects 2.0.1, Better Snow Coverage, Atmospheric Fauna (61), Snow Under Trees, the new settings texts of Name
    Tag Upgrade, Reach Behind and Cut Through, and the new texts of Jade 26.4.3, Custom Block Highlight 2.98, Better
    Clouds, Litematica, MaLiLib, Inventory Item Groups, MidnightLib, Simple Datapacks, Skin Shuffle, Emoji Type.
  - Older packs: Atmospherics 2.6.6 (202 texts the 2.6.9 version no longer has: sandstorms, Story Mode Clouds,
    wind streaks, the copy menu), Gamma Utils (152, 1.21.x), Freecam 1.3.0 (95), Pickup Notifications (70),
    ViaFabricPlus (76), Inline, Map Distance Fix, World Play Time, RRLS, Head Browser, Elytra Trails, Leawind's
    Third Person and others. 420 of the 1,284 are texts whose English is word for word the same as a text that
    already had Hungarian (mostly settings whose key was renamed between versions); they got the same Hungarian.
  - Not translated on purpose: Fabric's convention tag names and Traveler's Titles' biome names for mods that are
    not in the packs.
- **Jade 26.4:** five texts take their numbers as text now (`%s`, was `%d`): delay, power, input signal, the
  fraction and the test fuel line. The Hungarian texts follow; `%s` also works with the older Jade versions.
- **Better Clouds:** the "clouds are turned off" message names Better Clouds in full, as the 26.4 version does.
- **LSS:** the map tooltip has the new last sentence about Fill Map.
- **Bliss menu:** the five new entries of the Unstable build of 16 Dec, which the 26.4 pack uses (the Shifting
  slider with its tooltip and the two material profiles). The other entries still follow the build of 21 Sep,
  which the five other packs use.
- **AmbientSounds 6.4.0** (26.4 pack): names for its new sulfur cave sound in Extreme Sound Muffler ("Cave,
  sulfur" / "Barlang, kén") and Hungarian for its new sulfur caves region in the AmbientSounds settings. (Added on
  17 Dec; the 1.1.0 files were replaced.)
- **Hungarian wording:** Redo is "Ismét" (Scribble, Pickup Notifications), and colour settings read "Háttér színe"
  (Axiom, Enhanced Tooltips), "Szöveg színe" (Traveler's Titles) and "Szöveg színei" (ResourcefulConfig). (Added on
  17 Dec; the 1.1.0 files were replaced.)
- **26.4 pack (13 Dec):** Hungarian for the 31 texts that the 26.4 versions of eight mods have and the 26.3 versions
  don't: ResourcefulConfig 7.0.0 (Select, None, Remove, Search, opening a link), Forge Config API Port (synced and
  local settings), MiniHUD 0.42.0 (salmon size in the bucket tooltip), Simple Datapacks 2.10 (two new options), Cool
  Rain 1.4.0 (colour picker), Atmospherics 2.6.9 for 26.4 (haze style), Inventory Item Groups 1.5.4 (Dirt, Ice) and
  Litematica 0.30.0 (Modrinth sandbox warning). ResourcefulConfig's ten other new keys are only symbols or `%s`.
- **macOS Input Fixes 1.17** (16 Dec): Hungarian for its new mouse setting "Group Discrete Scrolls" and its tooltip
  ("Lépésenkénti görgetések összevonása").
- **Gnetum 4.7.0** (14 Dec): Hungarian for its new option "Auto-Disable If Slower" and its tooltip
  ("Kikapcsolás, ha lassít").
- **Gnetum module works with Gnetum 4.7.0** (20 Dec): since the packs took Gnetum 4.7.0 on 14 Dec the module was
  off, because it only accepts the version it was made for (4.6.5), so Gnetum's page in Video Settings showed its
  element list in the language the game had loaded with. In 4.7.0 the "3 passes" formatter has another internal
  name (`lambda$registerConfigLate$5`, was `$2`); the rest of the page code is the same in all six Minecraft
  versions. The module now needs 4.7.0.
- **Emoji Type instead of Twemoji:** the packs replaced Twemoji and BaguetteLib with Emoji Type, so their Hungarian
  is gone (Twemoji's texts, its Mod Menu description and Gnetum's "Emojieső" element, BaguetteLib's description) and
  Emoji Type's emoji pack screens (35 texts) and Mod Menu description are in Hungarian.
- **A Minor Convenience left the packs** (14 Dec; its creative flight is in Vanilla Finest Helper now), so its
  Hungarian settings texts and Mod Menu description are gone.
- **Disable Hotbar Wrap and Yeetus Experimentus left the packs** (14 Dec; Vanilla Finest Helper does the same), so
  their Mod Menu descriptions are gone.

## 1.0.1

- **26.3 pack update of 12 Dec:** Hungarian for the new texts of Atmospherics 2.6.9 (its new cloud layers, now
  called "Atmospheric Clouds" = "Térbeli felhők", lens flare, twilight, pixel sun and moon, colour profiles; the 45
  texts of the removed Story Mode clouds are gone), Elytra Contrails 1.6.11, Entity Model Features 3.3.16, Head
  Tracker 0.6.0, Not Enough Animations 1.12.8, Sodium Translations and Chat Reporting Helper (its new texts and the
  ones Mojang reworded). Checked: the hard-coded text lists of the updated mods (Axiom 6.2.1, Atmospherics 2.6.9,
  Better Clouds 1.15.2, Elytra Contrails, Immersive Storms 1.8.1, Sound Physics Remastered 1.5.5, YACL 3.9.12, Head
  Tracker) still find all their texts.
  Trender 1.0.18 (inside Entity Culling and Not Enough Animations) has a new Mod Menu description, now in Hungarian.
- **Axiom editor in English:** the module now also accepts Axiom 6.2 (it was 6.1 only, so since Axiom 6.2.0 in the
  pack the editor came out half Hungarian while its add-on was off). `EditorUI.isActive` and the marker key are the
  same in 6.2.1.
- **Essential (26.3, Essential edition):** Hungarian for Essential's menus. Essential's own language file (key
  names, friend and message notices, game rule texts, window titles, wardrobe categories) has a Hungarian file in
  Hungarian Translations, and 678 texts written into Essential's code (settings, social menu, wardrobe, pictures,
  world hosting, account and update windows, error and notice texts) go through the hard-coded texts module in
  three groups (`essential`, `essential-2`, `essential-3`; the same English word means different things in some
  screens, "Host" for example). The two headings in Essential's own font, which has no accented letters, are worded
  without them: "Isten hozott az Essentialben" and "Adatok a jobb Essentialhoz". Not translated: names (Essential,
  Discord, Essential Coins), the cosmetic item names, which come from Essential's servers, durations ("5m"), the macOS
  firewall window and Essential's cosmetic editor. Sentences that Essential builds from pieces keep the player name
  where Essential puts it, so some read "Biztosan törlöd: <name>?".
  Essential's loader adds the mod "essential" and its classes in its own preLaunch step, after Mixin has read the
  mixin configs, so a list naming Essential's 211 classes from the start never finds them (the first two tests of
  the Essential edition stayed English there). The Essential classes now have their own mixin config,
  `vanilla-finest-translations.essential.mixins.json`, which a preLaunch entrypoint (`EssentialMixins`) adds after
  Essential's loader has run and has Mixin read at once, the way Essential's loader does it for its own configs.
- Vanilla Finest Fixes: Hungarian names for the new "Next music track" key ("Következő zeneszám") and its
  category ("Zene").
- **Minecraft 26.4:** new jar `vanilla-finest-translations-*+mc26.4.jar`, the same as the 26.3 one: all modules, the
  English fallbacks and the four built-in Hungarian packs (their formats go up to 110; 26.4 uses 104). The game
  classes the mod hooks are unchanged in 26.4. The mod-specific modules stay off until those mods have 26.4 builds in
  the listed versions.
- **Crash fix, Essential (26.3):** opening a single-player world crashed with "WorldGameMode does not contain element
  with name 'Survival'". The hard-coded texts module had translated the names of four Essential enums (game mode
  and difficulty of a hosted world), and Essential saves and reads those names in the world's
  `essential-world-settings.json`. These classes are no longer changed; the game mode and difficulty names in
  Essential's world hosting window are translated where the window shows them. The module now never changes the
  name of an enum constant (it logs a line instead), which also leaves the names of Essential's cosmetic tiers,
  wardrobe sorting and cosmetics visibility source as Essential wrote them; the shown names that have their own
  texts (wardrobe sorting, hosting tabs) are still translated.
- **26.3 pack update of 13 Dec:** Hungarian for the new texts of Skyboxify 3.6 (texture preloading, the sky
  occluder; its other new texts come with Skyboxify's own Hungarian file), Cloth Config 26.3.172 (search field, value)
  and ViaFabricPlus 5.1.5 (the "Deep Freeze" version name stays English, like the other update names). The
  hard-coded texts of Skyboxify's sky list are the same in 3.6.
- **Extreme Sound Muffler, search (26.3, 26.4):** the search field also finds the names the lists show in the
  game's language. ESM compares the search text only with what it keeps, the sound's id or the block's English
  name, so a Hungarian word found nothing even though the rows showed Hungarian names. ESM's own comparison still comes
  first, so ids and English names are still found. Accents may be left out ("szel" finds "szél"). Made for ESM
  4.04 to 4.07, which have the same search code; with a version built differently the search stays as ESM made it.
- **Extreme Sound Muffler, names:** the two wind sounds of the Vanilla Finest Atmosphere pack are listed as
  "Homokvihar – gyenge szél" and "Homokvihar – erős szél" (they had the plain subtitle names). Vanilla Finest Fixes
  adds them to ESM's All list.

## 1.0.0

First version of **Vanilla Finest Translations**, for Minecraft 26.3, 26.2, 26.1.2, 1.21.11 and 1.21.1.

The mod:

- The translation modules of Vanilla Finest Fixes moved here, so the code and the translations it needs are
  always the same version: hard-coded texts, data pack texts, shader menu texts from resource packs, the Iris
  language fix, Extreme Sound Muffler's lists and the editor modules (all 26.3), and Gnetum's page (every version).
- Text keys are now `vanilla-finest-translations.<mod>.<name>` and `vanilla-finest-translations.dp.<English>`
  (they were `vanilla-finest-fixes.…`), and shader menu texts are read from
  `assets/vanilla-finest-translations/shader_lang/`.
- **Hungarian Translations, its two editor add-ons and Colourful Containers Fixes are built into the 26.3 jar**
  and listed under Resource Packs (`vanilla-finest-translations:hungarian`, `…:hungarian_axiom_editor`,
  `…:hungarian_flashback_editor`, `…:hungarian_colourful_containers`). Hungarian Translations is on by default;
  the others are off. They are no longer released as zips.
- **Hungarian packs only with Hungarian:** Hungarian Translations and its two editor add-ons are listed only while
  Hungarian is one of the chosen languages (the game's language or one of Language Reload's further languages).
  Otherwise neither the Resource Packs screen nor Packed Packs shows them, and pack profiles skip them. When
  Hungarian is added later, Hungarian Translations is switched on again right below Colourful Containers Fixes
  (one resource reload); when it is removed, the three packs disappear. Colourful Containers Fixes stays listed
  for every language, because it also colours ON/OFF and other values in English; its description follows the
  game's language.
- **Extreme Sound Muffler:** music discs are named from the jukebox song's text ("Music Disc – C418 – far"),
  also other mods' discs. A row that cannot be named keeps its id without the rows after it losing their
  names, and names with a "%" in them don't break the naming.

Hungarian Translations (the built-in pack):

- Made from the mods of the Vanilla Finest 26.3 pack: the texts players see first (video
  settings, Xaero's Minimap and World Map, Jade and tooltips, menus and screens, key bindings, Mod Menu),
  and the Dungeons and Taverns and Chat Reporting Helper resource packs.
- Data pack advancements in Hungarian: All Mob Heads' 662 head names,
  its collections and drop chances, and the info tabs of Mini Blocks, Almost Double Shulker Shells, Players Drop
  Heads and Wandering Trader Microblocks (`assets/vanilla_finest/lang/hu_hu.json`, keys `vanilla-finest-translations.dp.<English>`).
- Chat messages: Axiom's tips, server notices and copy and paste errors (49), the Vanilla
  Finest profile data packs' two messages, and No Creative in Survival's warning.
- Video Settings colours: Particles "Minden" is green, Texture Filtering "Nincs" is red. In English ("All", "None")
  Colourful Containers Fixes does the same.
- Improved Hungarian for Xaero's Minimap, Iris and Mod Menu, whose own Hungarian had typos and Title Case.
- **Shader menus in Hungarian** for Complementary Reimagined / Unbound, the same with Euphoria Patches, Bliss and
  Eclipse (about 6,200 texts in `assets/vanilla-finest-translations/shader_lang/`). The mod hands them to Iris; the shader packs themselves are not changed (Complementary's licence does not
  allow a modpack to modify it, and it takes no translations). A shader's own Hungarian file wins where it has one.
  Plain Hungarian terms: the light of torches and lamps is "fényforrások" (not "blokkfény"), the lowest quality level
  is "Minimális", and Euphoria Patches' setting names say what they do (Animált időugrás, Megálló animációk,
  Szélesvásznú kép, Moha / Homok / Hó fedése). The texts match Complementary r5.10.1 and Euphoria Patches 1.11.6.
- "Hide Sky Flashes" is "Ég villanásainak elrejtése" (vanilla: "Ég villogásának elrejtése"), and its tooltip now
  says it also hides End flashes, as the English does (the vanilla Hungarian still mentions only lightning).
  The End flash subtitle is "End-villanás morajlik" (vanilla: mennydörög).
- Settings screens that had no texts to translate: Cut Through, Locked In Slots, Name Tag Upgrade and Reach
  Behind (their NeoForge-style settings, `<mod>.configuration.<setting>`), Ambient Sounds (CreativeCore's
  `config.ambientsounds.…` names for its general settings, dimensions, areas, sounds and sound categories),
  and Toggle Nametags' key bindings. Key Overlay, Mouse Tweaks, Network Protocol Disconnect, Toggle Nametags
  (screen and chat messages) and EMF Compat write their texts into their code; the hard-coded texts module
  makes them translatable (`vanilla-finest-translations.<mod>.…`).
- Bedrock's Hungarian names for about 240 blocks, items, mobs, effects and enchantments (Boldog Ghast,
  Sorvasztó, Zombi falusi…), with the vanilla texts that mention them; "páncél" names, Sorvadás
  and the netherite names stay as in Java. The Pale Garden is Fakó liget (Java: Sápadt liget, Bedrock: Fakó kert), to match
  Fakótölgy, also in the biome title, the camp maps and mod texts (Dungeons and Taverns, Immersive
  Storms). The Nether as a place is "Alvilág", as in the film (advancements, game rules, Nether
  Wastes = Alvilági pusztaság, alvilági erőd, and the mods' texts); blocks, items and the Nether-portál keep their names.
  The Overworld is "Felszíni világ" (Java: Felvilág), the Illusioner is "Illuzionista" (Java: Szemfényvesztő),
  the Plains biome is "Síkság" (Java: Mező), and the single biome screen is "Egybiomos világ testreszabása".
  Lure, Wind Burst and Fire Aspect are not named here: in the Vanilla Finest packs their Bedrock names (Műcsali,
  Széllöket, Tűzpenge) come from Blob's Ench Icons, with its icons and colours.
- Opacity is "láthatóság" everywhere (74 texts, also vanilla's Háttér láthatósága and Szöveg láthatósága),
  instead of Java's long "átlátszatlanság".
- Texts that mods write into their code, made translatable by the mod's hard-coded texts module: Screenshot
  Gallery (gallery, menus, messages, settings), Better Advancements' settings screen, Head Tracker's
  compass (É, K, D, Ny), Cloth Config's "Érték:" and "Keresés...", macOS Input Fixes' options on the
  Mouse Settings screen, and MiniHUD's day ("1. nap" instead
  of "Day 1").
- Better Happy Ghast Controls' settings screen (72 texts), Debugify's 90 bug titles and the option values of
  Cherished Worlds' settings screen, also through the hard-coded texts module.
- Cherished Worlds' option name and description, and Cool Rain's whole settings screen (34 options: its
  MidnightLib entries use their English names as text keys, which the pack now fills).
- Cloth Config's own Hungarian rewritten in sentence case and plain words ("Mentés és kilépés",
  "Változtatások elvetése", "Érvénytelen szám!").
- **New add-on: Hungarian Translations - Axiom Editor** (`addons/axiom-editor/`, 821 texts): Axiom's
  full-screen editor with its menus, windows, tutorial, tools and history. Separate from the main pack.
- Mod Menu descriptions for every mod in the 26.3 packs (220 more, 242 in all), including the libraries
  bundled inside other mods and the Fabric API modules. Mod Menu shows them for any mod with that id, so
  the other packs benefit too.
- Ticks explained: settings measured in ticks say "(20 tick = 1 másodperc)" in their description (Sprint
  Window, ClientSort, Tweakeroo, XaeroPlus, MaLiLib, MiniHUD, Flashback, Perspective, Sound Physics, Elytra
  Trails). Sprint Window ("Futásindítási idő"), Attack/Destroy ("Támadás/Rombolás") and Use Item/Place Block
  ("Használat/Lerakás") have new names,
  since vanilla's Hungarian for both read badly.
- Armor is "páncél" everywhere, also the Armor attribute (vanilla: vértezet) and in Jade, Inline Tooltips,
  Enhanced Tooltips, Xaero's Better PvP and EMF; Armor Toughness is "páncélkeménység" (vanilla:
  páncél-ellenállás).
- Armor trims use Bedrock's shorter names, each as "… páncéldísz" (Villám-, Folyam-, Torony-, Őrző-,
  Navigátor-páncéldísz…), on the smithing templates and on trimmed armor.
- The hotbar is "eszköztár" (Bedrock's word; vanilla Java: gyorstár) and a slot is "hely" (vanilla:
  rekesz), in vanilla and mod texts alike (178 texts): "Eszköztár 1. helye" for the hotbar keys,
  Eszköztárcsere, Eszköztár-felirat (action bar). Inventory is "Felszerelés" on screens and tabs (also the
  key category and /clear's messages, which said eszköztár), and Bedrock's "felszereléstár" where you open
  it: "Felszereléstár megnyitása/bezárása", "Nyisd meg a felszereléstárad". ClientSort's container screens
  are "tároló". The creative inventory's Survival Inventory tab is "Felszerelés" (vanilla: Túlélő
  felszerelés). Also fixes vanilla's /item message that showed the slot count instead of
  the item, and its "visszállítás" typo.
- Axiom outside its editor (414 texts): the Alt menu and its tooltips (capabilities such as Buldózer,
  Végtelen elérés, Csere mód; flight, liquid opacity, brightness), block attributes, the colour picker
  (Színválasztó) and gradient helper (Színátmenet-segéd) in the creative inventory, builder tool hints, the
  display entity windows, world properties (time, weather), the key press overlay, undo/redo history
  messages of the builder tools, Axiom's settings, key bindings and game rules. The Editor UI stays English
  for now.
- Armor Stands (305 texts: the armor stand and mannequin screens, pose names, alignment, settings), the
  Better Clouds settings screen (204), and the rest of Big Sign Writer (47), Chat Heads (30) and Cubes Without
  Borders (33). Better Clouds' old-renderer warning names the Hungarian menu path.
- Every remaining settings screen (about 10,150 texts in 68 mods): MiniHUD, Tweakeroo, Litematica and
  MaLiLib, Atmospherics, Flashback, Elytra Trails, Jade's settings, XaeroPlus, Entity Texture/Model Features,
  Fzzy Config, Voxy server side, ClientSort, EaseGUI and about fifty smaller mods. Shared terms: gyorsbillentyű
  (hotkey), fedőréteg (overlay), séma / elhelyezés / origó (Litematica), tárolóelőnézet (inventory preview),
  előbeállítás (preset), felvétel (replay). Traveler's Titles' settings screen (104 texts), with "felirat"
  for the biome and dimension titles. Gnetum's HUD element list (in Sodium's video settings) has Hungarian
  names instead of English ones made from the ids: Páncél védelme, Életerő, Éhség, Levegő, Infósáv,
  Hatásikonok, Főellenség életereje…, with tooltips for the Air, Info and Boss bars, and its page names
  "Általános" / "Elemek" and "%s menet" (made translatable by the mod's Gnetum module, which
  also keeps the list in the current language without a restart).
- **Colourful Containers Fixes** (add-on pack, id kept from its old name Hungarian Translations - Colourful
  Containers): Darkmode Colourful Containers' texts (143) in
  Hungarian with its colours (white creative tab titles, coloured ON/OFF, difficulty and graphics values,
  hidden container titles as in its default, its settings screen). Goes directly above Colourful Containers
  and above Hungarian Translations.
- Head Browser 3.0.0: the new texts (Cloth Config settings screen, search, close, progress bar, head
  info texture, skin download errors), "Mojang API nem érhető el" instead of "a hálózat nem érhető el";
  the texts of the owo-lib versions are removed.
- On/off values are BE/KI everywhere, as in Minecraft's own Hungarian (were Be/Ki in Iris, Jade, Sodium,
  Xaero Plus, Voxy, Reacharound, Accurate Block Placement, Smooth Scroll, ModernFix, Custom Block Highlight,
  Leawind's Third Person, MiniHUD's "alapértelmezés", Vanilla Finest Fixes and in the Eclipse, Euphoria
  Patches, Complementary and Mellow shader menus).
- Colourful Containers Fixes: the mods' on/off values are coloured like the game's (BE/ON green, KI/OFF red,
  Gnetum's AUTO yellow), in Hungarian and English.
- Flashback's replay editor (314 texts) moved to its own add-on, **Hungarian Translations - Flashback Editor**,
  like the Axiom Editor add-on; the title screen and pause menu buttons, the replay list, recording messages
  and Flashback's settings stay in the main pack. Flashback 0.50.0: "Record First Person" (Első személyű nézet
  felvétele) replaces "Record Hotbar".
- Consistency pass: "fényerőszint" also in Xaero's maps, Inline Tooltips, LambDynamicLights, Litematica, ETF and
  Debugify (was "fényszint"); Axiom editor "Nem átlátszó"; Sound Muffler's button click sounds "– kikapcsolás /
  – bekapcsolás". Mellow: Tükröződés (forráscsomag), Felületi egyenetlenség (forráscsomag), Színes fények
  távolsága, Fényforrások (vibrálás, erősség, szín), Eső dőlésszöge, Árnyékok lágysága (PCF).
- Cull Leaves' settings, on its own screen and on Sodium's video settings page: Levélselejtezés,
  Mangrovegyökér-selejtezés ("selejtezés", as in More Culling).
- Client Tweaks 26.3.0.2: its new option "Disable Double Click Stacking" (Dupla kattintásos gyűjtés tiltása).
- English texts for the data pack text keys and the data pack profile message (26.3), so an English game with
  Hungarian as second language shows them in English (Language Reload took them from Hungarian before).
- English texts for No Creative in Survival's title and chat message and for seven HUD elements on Gnetum's page
  (26.3), for the same reason. `tools/check_english.py` lists Hungarian keys that have no English text anywhere.
- New Hungarian: Polytone (its settings screen, the pack loading messages, the OpenGL/Vulkan warnings) and Fabric
  API's new mod version check screen ("A szükséges modok verziói nem egyeznek!") when joining a server.
- Updated mods: Litematica 0.29.2 (30 new texts: line widths, coordinate hiding, item frames in the material
  list), MaLiLib 0.30.3 (32: network status and data tag messages, new alignments), MiniHUD 0.41.3 (9), Tweakeroo
  0.30.2 (6: Free Camera presets; villager trade locking description changed), Client Tweaks on 1.21.1 (27, its
  key names and lists differ from the 26.x versions), Horseman on 1.21.1 (7 texts that only that version has).
- Zoomify (122 texts), Salt's Anti-Aliasing's whole settings screen (218 texts; anti-aliasing is "élsimítás",
  upscaling "felskálázás", sharpening "élesítés", DLSS/FSR mode names stay as they are), Voxy server side's map
  fill ("Térkép kitöltése") and status messages, and Simple Music Control's "Egyenletes zeneválasztás".
- Skin Shuffle: presets are "kinézet" everywhere (Kinézet beállításai, Új kinézet, Kinézet neve, keys
  "1. Kinézet" … "9. Kinézet", "Gyorsbillentyű"); "Kinézetek képernyő" and "lapozás" instead of "karusszel"; the
  Mojang API upload setting in Hiveko's words, with a red warning that it overwrites the skin stored in the
  Minecraft account; the tooltip of Vanilla Finest Fixes' greyed-out quick-change key button.
- No "szorzó" in any mod's texts: the setting says what changes instead (78 texts in 24 mods). Every Default
  button or list value is "Alap" (vanilla and mods, also shader menus); Flashback's "Reset to Default" is
  "Visszaállítás".
- Dungeons and Taverns: Swift Soar's tooltip says the rider holds the Futás key; Aerial's Bane is "Levegőben
  lévők veszedelme".
- More texts that mods write into their code (the hard-coded texts module now covers about 880 texts of 36
  mods): Raise Sound Limit Simplified's settings screen ("RSLS beállításai"); Axiom's introduction screen, the
  colour and gradient tabs of the creative menu, the display and marker entity screens with the values and key
  hints shown while moving them, tool and toolbar switching, its toasts and overlay messages; Iris's page in
  Video Settings, its Vulkan warning and "Download Shaders"; Sodium's "Prefer Vulkan" ("Inkább Vulkan", as in
  vanilla); and smaller ones in Atmospherics, Resourceful Config, YetAnotherConfigLib, Cloth Config, More
  Culling, Schematic Preview, Skyboxify, Detail Armor Bar, Elytra Trails, Lumina, Sound Physics Remastered,
  LambDynamicLights, Better Clouds, CreativeCore, EclipseUI and Immersive Storms.
- Shader menus: "volumetric" is "térhatású" (Térhatású köd, Térhatású felhők) in Complementary, Euphoria
  Patches, Bliss, Eclipse and Mellow; Bliss's Volumetrics screen is "Térhatású köd és felhők", the resolution
  options "Térhatás felbontása", Euphoria Patches' End Volumetrics "Térhatás az Endben".
- Packed Packs 2.5.0: "Archiválás" and "Profil archiválása".
- Salt's Anti Aliasing (our build): the status line "Shadercsomag használata közben kikapcsolva".
- cbbg (83 texts): its settings screen, the Mod Menu description, the chat and pop-up notices and the `/cbbg`
  command messages. Colour banding is "színsáv", dithering "simítás" (with noise).
