package io.github.hiveko.vanillafinest.translations;

import net.minecraft.resources.Identifier;

/**
 * Readable names for the sounds in Extreme Sound Muffler's lists
 * ({@link io.github.hiveko.vanillafinest.translations.mixin.esm.EsmSliderMixin}), in the game's language; the sound id
 * stays in the row's tooltip. In this order:
 * <ol>
 *   <li>our own name, {@code modpack-translations.esm.sound.<namespace>.<path>} (sounds without a subtitle);</li>
 *   <li>names built from the game's own texts: music ("Music – Lush Caves", from the biome name), music discs
 *       (the jukebox song's text, else the disc's text; any mod's discs), the Nether biomes' ambient loops, and AmbientSounds' numbered sounds
 *       ({@code modpack-translations.esm.sound.ambientsounds.<path without the number>} + the number);</li>
 *   <li>the sound's subtitle (what the game shows with subtitles on). When other sounds share that subtitle, the
 *       part of the id that tells them apart is added: "Footsteps – Grass" (a block, item or mob of that name, or
 *       {@code modpack-translations.esm.part.<word>}).</li>
 * </ol>
 * Anything else keeps its id. Only the shown text changes: ESM keeps the ids, so muffled sounds stay muffled.
 */
public final class EsmSoundNames {
    private EsmSoundNames() {
    }

    static Identifier parse(String id) {
        return SoundLabels.parse(id, Identifier::tryBuild, Identifier::tryParse);
    }

    /** Return a readable sound name, or null to keep the original ID. */
    public static String name(String id) {
        var sound = parse(id);
        if (sound == null) return null;
        return SoundLabels.resolve(sound.getNamespace(), sound.getPath(), false,
                manager -> manager.getSoundEvent(sound));
    }
}
