# Hungarian texts: rules and words (Vanilla Finest)

The one reference for every Hungarian text in the Vanilla Finest projects. It replaces the earlier
shaders/tools/TERMS.md, shaders/tools/SHADER_RULES.md and shaders/WORDS.md (merged here on 17 Dec 2026; where they
disagreed, the later decision is kept, see "Merged on 17 Dec" at the end).

It applies to:
- the mod texts of this resource pack (`pack/`), which add `hu_hu` to mods that have none;
- the shader menus in `shaders/` (Bliss, Complementary, Eclipse, Euphoria Patches, Mellow);
- the Hungarian files of our own mods: Convenience Tweaks, Modpack Patches, Modpack Setup, Keycaps, Sky Fade,
  Atmosphere (`assets/<mod>/lang/hu_hu.json` in each repository).

The readers are Hungarian players, from children to adults. The texts appear on settings screens, on narrow
buttons, in tooltips, on the HUD, in toasts and in chat, next to Minecraft's own Hungarian, and must read like it.

## 1. Rules

1. **Informal "te"**, as vanilla: "Biztos, hogy törölni akarod ezt a világot?", "Kattints", "Nyomd meg". Never
   "Ön". Friendly and plain, not stiff; no slang.
2. **The game's words first.** Look up how the game says it (its `en_us.json` and `hu_hu.json`, same keys) before
   choosing a word yourself, then the word list below. Grep the game's files when unsure.
3. **Names of blocks, items, mobs, effects and biomes**:
   - in the pack and in our mods: the names the pack uses. The pack changes about 240 Java names to Minecraft
     Bedrock's (Boldog Ghast, Sorvasztó, Fakótölgy…); the source is `pack/assets/minecraft/lang/hu_hu.json`.
   - three enchantment names are ours too but are **not** in the pack: Lure = **Műcsali**, Wind Burst =
     **Széllöket**, Fire Aspect = **Tűzpenge** (Hiveko, 28 Nov 2026; Java says Csalétek, Förgeteg, Lángpallos).
     They live in the patched `Blob's Ench Icons 1.2.2.zip` of every Vanilla Finest pack (all six), because
     that pack sets the enchantment names with their icons. The six copies must carry the same three names;
     never "correct" them back to Java's. Mending stays Önjavítás.
   - in the shader menus, which also go to players without our pack: Java's names, except Fakó liget (Pale
     Garden) and Endportál (End Portal), as in our pack.
4. **Don't translate names**: mod and product names (Sodium, Iris, Voxy, Jade, Xaero's Minimap, Mod Menu,
   Modrinth, Discord…), commands and their arguments (`/waypoint`, `@p`), file and folder names, URLs, ids
   (`minecraft:stone`), keys on the keyboard ("C", "F3", Shift, Ctrl). Translate a name only when it is plainly a
   description (a setting called "Fast Leaves").
5. **Sentence case.** Only the first word and proper names start with a capital: "Útpont szerkesztése". ALL CAPS
   only where the English is all caps, and for BE/KI.
6. **Placeholders and codes stay exactly**: `%s`, `%d`, `%.1f`, `%1$s`, `%%`, `{0}`, `{}`, `§a`…`§r`, `\n`,
   `<b>`/`</>`. Positional forms (`%2$s … %1$s`) may reorder arguments; then every argument of that text uses
   them. Never glue a suffix to a placeholder ("%s-t", "%s-ban"): use a colon or a noun ("Törölve: %s"). After
   a number the noun is singular: "%s blokk", "%s másodperc", "%s chunk".
7. **Length.** Buttons and setting names have a fixed width: about the English length, at most ~1.3× (shader
   buttons ~1.2×, Iris shows two or three per row). Drop articles, use the noun form ("Felhők magassága", not "A
   felhők magasságának beállítása"). Tooltips are full sentences and may be longer.
8. **Punctuation**: keep the English ending (".", ":", "!", "…", none), its quote characters and its leading or
   trailing spaces.
9. **Units**: blokk, chunk, tick, másodperc (mp in tight labels), perc, ms, px. Where a setting is measured in
   ticks, its description adds "(20 tick = 1 másodperc)".
10. **Unclear meaning**: work it out from the key name and the keys next to it. If still unsure, take the most
    likely meaning, keep it short and note the key for a check in game.
11. **Hiveko's own wording** is used word for word when he gives a full sentence; don't "improve" it.

## 2. Words

Where a word is not listed, rule 2 applies. Decisions are dated where it helps to know they were made on purpose.

### Interface
| English | Hungarian |
|---|---|
| Done, Cancel, Back, Yes/No | Kész, Mégse, Vissza, Igen/Nem |
| ON / OFF, On / Off, Enabled / Disabled as values | BE / KI (keep § codes). In sentences the verb stays lowercase: "kapcsold ki". Bekapcsolva / Kikapcsolva only where a sentence needs it |
| True / False | Igaz / Hamis |
| Default | "Alap" on buttons and values ("Zene gyakorisága: Alap", "5 (alap)"); "alapértelmezett" only inside sentences and labels such as "Alapértelmezett nyelv" (30 Nov) |
| Reset, Reset to Default | Visszaállítás |
| Auto / AUTO | Automatikus |
| Custom / Both / Always / Never / Normal / Simple / Subtle | Egyéni / Mindkettő / Mindig / Soha / Normál / Egyszerű / Finom |
| General / Advanced / Miscellaneous, Other | Általános / Speciális / Egyéb |
| Settings, Options | Beállítások |
| X Settings (a menu button) | Just the name: "Felhők", "Köd", "Élsimítás" (29 Nov). "X beállításai" only when a setting or switch with the same or a matching name stands next to the menu button ("Peremköd beállításai", "Hullámok" + "Hullámok beállításai") or the bare name would be mixed up with another menu ("Fények beállításai" next to "Megvilágítás", 4 Dec). Never one word ("Felhőbeállítások"); "Videobeállítások", "Teljesítmény-beállítások", "Egyéb beállítások" stay |
| Preset | Előbeállítás (the game's world presets: Minta). A look in Euphoria Patches (lava, portal, aurora colours): "… stílusa", "… színsémája" |
| Profile / Mode / Style / Condition | Profil / mód / stílus / Feltétel |
| Set by Style / Set by DQ (Detail Quality) | Stílus szerint / Részletesség szerint |
| Potato / Very Low / Low / Medium / High / Very High / Ultra | Minimális / Nagyon alacsony / Alacsony / Közepes / Magas / Nagyon magas / Ultra (never "Krumpli"). Where the list also has a Minimum, as the thread profiles of Litematica and MiniHUD (Maximum / Default / Minimum / Potato), Minimum is Minimális and Potato is "Gyenge gépekhez" (1 Jan 2027) |
| Information / Credits / FAQ / Page 2 | Információ / Közreműködők / Gyakori kérdések / 2. oldal |
| Tooltip | leírás (of an item: tárgyleírás) |
| Key binding | billentyű, gyorsbillentyű |
| Toggle X (a key binding) | "X ki-/bekapcsolása" |
| Redo / Undo | Ismét / Visszavonás (17 Dec) |
| Improved X | Jobb X (Jobb üveg, Jobb tükröződések); "javítás" only for a real fix |
| Chat | "Chat" on buttons and short labels (Chat megnyitása), "csevegés" in sentences, as the game |
| Debug overlay | debugfelület; Debug (a mode) → Hibakeresés, Hibakereső mód |
| Carousel (Skin Shuffle) | the screen is "Kinézetek képernyő"; moving through it: lapozás |
| Position (corner) | Pozíció; corners: Bal felső, Jobb alsó…, Fent középen, Lent középen |

### Tooltips that explain a setting
- "Adjusts / Changes / Determines X" → "Azt állítja be, hogy…" / "Azt állítja be, mennyi…" (never "Azt állítja", which
  means "it claims").
- "Configure X" → "Állítsd be…"; "Toggle X" → "Kapcsold be vagy ki…" (Bliss, Eclipse; 29 Nov). The same English
  sentence gets the same Hungarian sentence everywhere.
- Performance cost → "… teljesítményigény" (Közepes teljesítményigény, NAGY TELJESÍTMÉNYIGÉNY), never "hatás a
  teljesítményre".
- An English abbreviation may be spelled out once in a tooltip: "(POM, Parallax Occlusion Mapping)".

### The game, the player, the world
| English | Hungarian |
|---|---|
| Hotbar | eszköztár (as Bedrock and our pack; Java's own word is gyorstár). Its slots: "Eszköztár 1. helye", "az eszköztárban" |
| Slot | hely (helyen, helyre, helyről); never mező or rekesz |
| Inventory | felszerelés (short on screens and tabs); where it is opened or closed: felszereléstár ("Felszereléstár megnyitása"); never eszköztár. A mod's "inventory" meaning any container screen (ClientSort): tároló |
| Action bar | eszköztár-felirat |
| Resource pack / Data pack | forráscsomag / adatcsomag ("RP Support" → Forráscsomag-támogatás) |
| Shader, shader pack | shader (shaderek), shadercsomag |
| Mod | mod (modok) |
| Screenshot / Advancements / Crosshair | Képernyőkép / Előrelépések / Célkereszt |
| Render distance / FOV | Látótávolság / látószög (FOV) |
| Chunk / Tick | chunk ("%s chunk") / tick (tickben, ticken, tickenként) |
| Entity / Player / World / Server / Biome | Entitás / Játékos / Világ / Szerver / Biom |
| Overworld / The End / End | Felszíni világ / Az End / End ("az Endben" in sentences) |
| The Nether | As a place: Alvilág (az Alvilágban, Alvilág fényereje). Its weather, fog and structures: alvilági (alvilági erőd, Alvilági vihar, alvilági pára). Things named after it keep Nether: Nether-portál, Nether-fák, nethertégla, netherit (28 Nov) |
| End Rod / End Crystal / End Portal | End-rúd / Endkristály / Endportál |
| Pale Garden | Fakó liget |
| Elytra | kitinszárny |
| Status effect | állapothatás (Bedrock's word; Java says only "hatás"). Convenience Tweaks' switch for the effect swirl around yourself: "Saját állapothatások" (Hiveko, 17 Dec 2026; "részecskék" avoided there) |
| Armor / Armor Toughness | páncél (also the attribute) / páncélkeménység |
| Waypoint (Xaero) | útpont; the game's own locator-bar waypoints: irányjelző (don't mix them) |
| Minimap / World map / Cave mode / Sub-world | minitérkép / világtérkép / barlangmód / részvilág |
| Culling | selejtezés |
| Seed | Mag |
| Redstone | redstone (Redstone-…), as Java |
| Banner patterns | Hiveko's own names, chosen from the pictures on 1 Jan 2027; not Bedrock's and not Java's. The ten items: Csipkézett szegélyű, Téglafal, Creeper, Virág, Koponya, Mojang, Disznóorr, Földgömb, Légörvény, Széllökő **zászlóminta** (never lobogóminta). On a banner, after the colour: szegély (Bordure), csipkézett szegély (Bordure Indented), csipkézett fő / csipkézett talp (Chief / Base Indented), téglafal (Field Masoned), légörvény (Flow), átlós sáv / bal átlós sáv (Bend / Bend Sinister). The other patterns keep Java's words. The source is `pack/assets/minecraft/lang/hu_hu.json`; don't "correct" these back to ráma, fogas, téglaminta, örvény or harántpólya |

### Settings words
| English | Hungarian |
|---|---|
| Multiplier, Factor | never "szorzó" in a name: say what changes ("Rotation Speed Multiplier" → Forgási sebesség, "Fog Density Factor" → Köd sűrűsége, "Bloom Multiplier" → Ragyogás erőssége, "Sun Size Factor" → Nap mérete, "Exposure Multiplier" → Expozíció). In descriptions "ennyiszeresére változik" where the factor matters. Real arithmetic (blend mode Multiply = Szorzás) stays |
| Opacity, Alpha, a "Transparency" that sets how visible something is | láthatóság ("Csík láthatósága", "Vízfelszín láthatósága"); never "áttetszőség", which means the opposite |
| Transparency (a real transparency feature, Improved Transparency) | átlátszóság |
| Scale / Offset / Rotation / Angle | méret (zoom: nagyítás) / eltolás / forgatás / szög |
| Size / Speed / Amount / Density / Distance | méret / sebesség / mennyiség / sűrűség / távolság |
| Strength / Intensity | erősség / intenzitás, as the English has it |
| Height / Altitude / Width / Thickness / Radius | magasság / magasság / szélesség / vastagság / sugár. Clouds: Cloud Height (thickness) → Felhők vastagsága, Cloud Altitude → Felhők magassága |
| Quality / Resolution / Performance | minőség / felbontás / teljesítmény |
| Colour / Brightness / Contrast / Saturation | szín / fényerő / kontraszt / telítettség |
| Red / Green / Blue (a colour channel) | vörös / zöld / kék ("Felhők – vörös", "Barlangi köd – vörös") |
| Coverage | borítottság (clouds); kiterjedés (puddles, nebula) |
| Background colour / Text colour | Háttér színe / Szöveg színe, two words (17 Dec) |
| Influence | hatás |
| Pixel | pixel (never képpont) |
| Only at night | Csak éjszaka |

### Graphics and shader words
Kept in English on purpose: bokeh, voxel, LOD, FPS, GUI, HUD, VSync, OpenGL, SSAO, FXAA, TAA, SMAA, POM, SSS, PBR,
LabPBR (capital L), IntegratedPBR+ (IPBR+), ACT, WSR, GI, GN, ReSTIR, LUT, RGB, HDR, Catmull-Rom, tonemap names
(ACES, AgX, Reinhard, Lottes, Uchimura, Filmic…), "vanilla" (vanilla clouds), profile names like Ultra; skybox on
buttons only (tooltips: égbolt, or "egyéni égbolt" for a resource pack's or mod's sky).

| English | Hungarian |
|---|---|
| Bloom | ragyogás: main switch "Ragyogás (Bloom)", its page "Ragyogás (Bloom) beállításai", others "Ragyogás erőssége / simasága / ködben / víz alatt / esőben és hóban"; tooltips "fényudvarszerű ragyogás" |
| Glow / Glowing, Emissive / Emission | ragyogás / világító (Világító ércek, Világító virágok) / fénykibocsátás |
| Fog / Atmosphere / Atmospheric fog / Border fog / Cave fog | köd / légkör / légköri köd / peremköd / barlangi köd |
| Water fog / Underwater fog | Víz opálossága / Víz alatti opálosság (not köd) |
| Haze | pára (Alvilági pára, Felszíni pára) |
| Haze ring / Band of haze at the horizon | légköri pára, never párasáv or páragyűrű (Hiveko, 24 Dec). Not the same as Atmospherics' Air haze, which is légpára |
| Smoke | "füst" only where something burns; swirling haze is pára or köd ("Párás fénynyalábok", Nether Storm "füstszerű, térhatású pára", "Gomolygó barlangi köd"; 13 Dec) |
| Volumetric / Volumetrics | térhatású (térhatású köd, felhők) / Térhatás (Térhatás felbontása); Bliss's Volumetrics screen: Térhatású köd és felhők (6 Dec) |
| Light shafts, god rays | fénynyalábok ("Nyalábok erőssége délben", "Nyalábok színe napnyugtakor") |
| End / Ender / Overworld beams | End-sugarak / Ender-sugarak / Éjszakai sugarak |
| Lighting / Light / Colored lighting | megvilágítás / fény / színes megvilágítás |
| Light level | fényerő, fényerőszint ("Fényerőszintek mutatása", "Tárgy fényereje szerint"; never fényszint) |
| Blocklight | fényforrások; the light itself: "a fényforrások fénye" (Fényforrások pixeles fénye, Lerakott fényforrások). Mods that show the light level number (MiniHUD, Axiom, Xaero) keep blokkfény |
| Skylight | az égbolt fénye (never égfény) |
| Handheld light | kézi fényforrás (never "kézi fény") |
| Lightmap | fénytérkép |
| Global illumination / Advanced Colored Tracing | globális megvilágítás (GI) / fejlett színkövetés (ACT) |
| Flickering | vibrálás |
| Real-time shadows / Shadow distance / Shadowmap / Entity shadows | valós idejű árnyékok / árnyéktávolság / árnyéktérkép / entitások árnyéka |
| Ambient occlusion / Edge Shadow | környezeti árnyékolás (SSAO: képalapú környezeti árnyékolás) / Élárnyékolás (SSAO) |
| Screen-space / World-space | képalapú / térbeli (World-Space Reflections → térbeli tükröződések (WSR)) |
| Reflections / Refraction / Specular | tükröződések / fénytörés / "Tükröződés (forráscsomag)" on the setting, "tükröződési textúra (specular)" in tooltips |
| Anti-aliasing | élsimítás; FXAA switch "Gyors élsimítás (FXAA)" |
| Texture filtering / Anisotropic / Sharpening | textúraszűrés / anizotróp / élesítés, képélesítés |
| Temporal filtering / smoothing / jitter / upscaling | időbeli szűrés / simítás / szórás / felskálázás (jitter is always szórás; scatter: szóródás; dispersion: színszóródás) |
| Sampling / Samples / Denoiser / Accumulation frames | mintavételezés / minták / zajszűrő / halmozott képkockák |
| Noise | a generated pattern (surface, sky, portal, snow, moss): mintázat; picture noise only: zaj (képzaj, zajszűrés, Kamerazaj) |
| Procedural | algoritmikusan (generált) |
| Baked | tárolt (never sütött) |
| Tonemap / Exposure / Auto exposure | tónusleképezés / expozíció / autoexpozíció |
| Color grading / Color balance / Channel mixer | színkorrekció / színegyensúly / színcsatorna-keverő |
| Curve / White Reachability | görbe (fehérgörbe) / kifehéredés mértéke |
| Desaturation | színhalványítás (never színtelenítés, fakítás) |
| Lens flare / Anamorphic | lencse becsillanása (Becsillanás intenzitása / mérete / alakja) / anamorf |
| Motion blur / Blur / Distance blur | mozgási elmosódás / elmosódás / távoli elmosódás (short: Táv. elmosódás) |
| Depth of field (DoF) | mélységi életlenség (written out; never DoF or mélységélesség) |
| Focus / Distant light bokeh | fókusz / távoli fények elmosása |
| Vignette / Chromatic aberration / Film grain | vinyetta / kromatikus aberráció / filmszemcsézettség |
| Panini projection / Render scale | Panini-vetítés / megjelenítési arány |
| Materials / Roughness / Porosity / Mirrorness | anyagok / érdesség / porozitás / tükrösség |
| Normals, normal map, Generated Normals | felületi egyenetlenség, never "normál…" (a plain "Normál" value stays); the button "Felületi egyenetlenség (GN)", in sentences "generált felületi egyenetlenség (GN)", water: "Víz felületi egyenetlensége" |
| Parallax Occlusion Mapping | térbeli felületmélység (POM); its settings "POM …" |
| Coated textures | felületi bevonat |
| Subsurface scattering | fény átszűrődése (SSS); "SSS az égbolt fényéből", "SSS a fényforrásokból" |
| Waving (blocks, leaves, grass, plants, water, lava) | hullámzó (Hullámzó levelek, Hullámzás sebessége); never lengő or mozgó. Only pendulums (lanterns, chains) "lengenek". Water waves: Hullámerősség / Hullámméret / Hullámsebesség |
| Caustics | víz alatti fényjáték (never kausztika) |
| Surface of a liquid | felszín (Vízfelszín, lávafelszín); "Pixeles vízfelület" stays as Hiveko worded it |
| Foam / Underwater / Puddles / Rain puddles | hab / víz alatti / tócsák / esőtócsák |
| Pixelated / Pixelation / Dithering | pixeles / pixelesítés / pixelkeverés (switch "Pixelkeverés (Dithering)") |
| Posterization / Halftone / Scanline / Palette | poszterizálás / féltónus / képsorok / paletta |
| Grayscale / Monochrome | szürkeárnyalatos / egyszínű |
| Letterbox / Aspect ratio | fekete sávok (the bars); Euphoria Patches' Letterboxes menu and its switch: Szélesvásznú kép (3 Dec) / képarány |
| Glitch / Static noise / Speed lines / Shockwave | képhiba / képzaj / sebességvonalak / lökéshullám |
| Curvature / Curved display / Heat distortion | görbület (világ görbülete) / ívelt kijelző / hőremegés |
| Silhouette / Watermark | sziluett / vízjel |
| Outline | körvonal (Selection Outline → kijelölés körvonala); World Outline / Dark Outline: világos / sötét kontúr (drawn on the finished picture) |
| Connected glass / textures | egybefüggő üveg / egybefüggő textúrák |
| Sky / Sun / Moon / Moon phase | égbolt / Nap / Hold / holdfázis |
| Full / Partial / Dark moon / Blood moon | telihold / részleges hold / újhold / vérhold |
| Stars / Shooting stars / Nebula | csillagok / hullócsillagok / csillagköd ("Csillagköd csillagainak …", "Csillagköd kiterjedése") |
| Aurora / Black hole / Gravitational lensing | sarki fény / fekete lyuk / gravitációs lencsehatás |
| Rainbow stars / clouds | szivárványszínű csillagok / felhők |
| Cumulus / Altostratus / Cirrus / Cumulonimbus | gomolyfelhők / lepelfelhők / pehelyfelhők / zivatarfelhők |
| Weather / Thunderstorm / Seasons | időjárás / zivatar / évszakok (tél, ősz, tavasz, nyár) |
| Swirl | örvény |

## 3. Shader menu files

These texts are a shader pack's settings menu, shown by Iris (Video Settings → Shader Packs → Shader Pack
Settings). They are also sent to the shaders' developers, so they must be right for every Hungarian player.

- **Keys**: `screen.X` is a menu button, `option.X` a setting's name, `value.X.N` the value after the name
  ("Felhők: Magas"), `profile.X` a profile button, `prefix.X` / `suffix.X` text around a slider value, `…comment` the
  tooltip (full sentences).
- **Copy exactly**: `§` codes in the same order around the same words (yellow = costs performance, red = costs a
  lot, green = cheap); `\n` in the same places; a leading `\ ` and `\%`; `[*]`, `[-]`, `>`, `<`, `->`, `+`, `%`, `°`,
  "4x", numbers, "X.Y.Z"; URLs. Tooltips that list points with " - " keep the same points in the same order.
- The developers write tooltips in the first person ("I recommend…"): keep it ("…ajánlom").
- A quoted name of another setting or menu uses that setting's Hungarian name in the same quotes.
- **Iris splits tooltips at every ". "** and drops those periods: write "például", not "pl."; put a no-break space
  after a period inside a name ("Max. fényszám"); a sentence ending in "stb." ends "stb..". `fix_periods.py` does
  this.
- Each file keeps the English file's lines and order; check with `python3 -I shaders/tools/check_shader.py
  <batch>` and copy into the pack with `shaders/tools/sync_pack.py`.

## 4. Working in batches (helpers)

- A batch folder has `input.json` (`{"namespace": {"key": {"en": "…"}}}`; optional `ref`, an older community
  translation (MIT) to use or fix, and `current` with `"review": true`, the mod's own Hungarian to improve or keep),
  and `existing_hu.json` (Hungarian the mods already have, for context).
- Write the translations to `parts/*.json` (`{"namespace": {"key": "Hungarian"}}`, plain UTF-8), run `python3 -I
  tools/check.py <batch>` (shaders: `check_shader.py`) and fix every ERROR. "Left in English" warnings are fine only
  for names; "much longer" needs a shorter wording.
- Write `notes.md` (at most ~25 lines): unsure keys with your choice and why, and anything to check in game.
- Values that aren't text (hex colours, numbers, ids) are returned unchanged. Touch nothing outside the batch folder.

## Open questions (Hiveko)
None open.

Closed on 1 Jan 2027 (Hiveko: "leave nine names"): nine Euphoria Patches menus share their name with their switch
and stay without "beállításai" (Ender-sugarak, End-villanások, End csillagai, Fekete lyuk, End csillagköde,
Sebességvonalak, Szélesvásznú kép, Lencse becsillanása, Lökéshullám). The rule for "X Settings" above already says
so: in the menu layout of Euphoria Patches 1.11.8 none of these switches stands beside its menu button (eight are
the first switch inside the menu, the End-villanások switch is on another screen), and with "beállításai" the names
would be 1.2 to 1.8 times the English length.

## Texts that don't follow the rules yet (found 17 Dec)
Both were put right on 1 Jan 2027:
- "képpont" for pixel in the pack's mod texts is now pixel everywhere (13 texts of 11 mods, and the Sodium text for
  1.21.11 in `overrides/hu_hu.json`).
- Litematica's thread profile "potato" was "Krumpli". It is "Gyenge gépekhez" now, the word MiniHUD's same profile
  already had, and not Minimális, because the level above it, Minimum, is already "Minimális" in both mods
  (Claude's choice of word; Hiveko has not confirmed it).

Seen on 1 Jan 2027, left as it is: All Mob Heads' potato mobs ("Snapshot 2024 Potatoes") are "Krumplis méh",
"Krumplik" and so on in 17 data pack texts, while the game's crop is "Burgonya".

## Merged on 17 Dec
Where the old files disagreed, the later decision is kept (and is what the translated files already use):
Skylight is "az égbolt fénye" (TERMS.md still said égfény); Coated textures "felületi bevonat" (TERMS.md: bevont
textúrák); Noise as a pattern "mintázat" (TERMS.md listed zaj among the UI words); Bloom "ragyogás" (WORDS.md also
listed it as kept in English); Dithering "pixelkeverés" (TERMS.md listed it as kept in English); Volumetric
"térhatású" (6 Dec; earlier térfogati and volumetrikus). The rule for names of things (rule 3) states what the pack
and the shader files already did: the pack uses Bedrock names where it changed them, the shader menus Java names.
