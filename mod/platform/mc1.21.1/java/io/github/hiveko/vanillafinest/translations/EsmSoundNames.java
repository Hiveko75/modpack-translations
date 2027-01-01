package io.github.hiveko.vanillafinest.translations;

import net.minecraft.resources.ResourceLocation;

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
 *   <li>for a sound without a subtitle in this game version, {@code modpack-translations.esm.unnamed.<namespace>.<path>}:
 *       the name the newer versions show for it (there the game has a subtitle, so the key is not used).</li>
 * </ol>
 * Anything else keeps its id. Only the shown text changes: ESM keeps the ids, so muffled sounds stay muffled.
 */
public final class EsmSoundNames {
    private EsmSoundNames() {
    }

    /**
     * A readable name for a sound id, as ESM shows it ("entity.enderman.scream:minecraft") or the usual way round
     * ("minecraft:entity.enderman.scream"), or null to keep the id.
     */
    static ResourceLocation parse(String id) {
        int colon = id.indexOf(':');
        if (colon < 0) return null;
        // ESM 4.06 shows sounds as "path:namespace" ("block.piston.contract:minecraft"); accept both orders
        String left = id.substring(0, colon), right = id.substring(colon + 1);
        return left.contains(".") && !right.contains(".")
                ? ResourceLocation.tryBuild(right, left) : ResourceLocation.tryParse(id);
    }

    public static String name(String id) {
        var sound = parse(id);
        if (sound == null) return null;
        return SoundLabels.resolve(sound.getNamespace(), sound.getPath(), true,
                manager -> manager.getSoundEvent(sound));
    }
}
