package io.github.hiveko.vanillafinest.translations;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.client.Minecraft;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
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
    private static final String P = "modpack-translations.esm.";
    private static Map<String, Integer> subtitleUses;
    private static SoundManager countedFor;

    private EsmSoundNames() {
    }

    /**
     * A readable name for a sound id, as ESM shows it ("entity.enderman.scream:minecraft") or the usual way round
     * ("minecraft:entity.enderman.scream"), or null to keep the id.
     */
    public static String name(String id) {
        int colon = id.indexOf(':');
        if (colon < 0) return null;
        // ESM 4.06 shows sounds as "path:namespace" ("block.piston.contract:minecraft"); accept both orders
        String left = id.substring(0, colon), right = id.substring(colon + 1);
        ResourceLocation sound = left.contains(".") && !right.contains(".")
                ? ResourceLocation.tryBuild(right, left) : ResourceLocation.tryParse(id);
        if (sound == null) return null;
        Language lang = Language.getInstance();
        String ns = sound.getNamespace();
        String path = sound.getPath();

        String own = P + "sound." + ns + "." + path;
        if (lang.has(own)) return lang.getOrDefault(own, id);

        String built = built(lang, ns, path);
        if (built != null) return built;

        SoundManager manager = Minecraft.getInstance().getSoundManager();
        WeighedSoundEvents event = manager.getSoundEvent(sound);
        Component subtitle = event == null ? null : event.getSubtitle();
        if (subtitle == null) return unnamed(lang, ns, path);
        String text = subtitle.getString();
        if (text.isBlank()) return unnamed(lang, ns, path);
        String key = subtitle.getContents() instanceof TranslatableContents t ? t.getKey() : null;
        if (key != null && uses(manager, key) > 1) {
            String part = part(lang, ns, path, key);
            if (part != null) return fill(lang.getOrDefault(P + "with", "%s – %s"), text, part);
        }
        return text;
    }

    /** Our name for a sound that has no subtitle in this game version, or null. */
    private static String unnamed(Language lang, String ns, String path) {
        String key = P + "unnamed." + ns + "." + path;
        return lang.has(key) ? lang.getOrDefault(key, key) : null;
    }

    private static String built(Language lang, String ns, String path) {
        if (path.startsWith("music_disc.")) {
            // the song's name: its jukebox song text, else the disc item's text (also for other mods' discs)
            String song = path.substring("music_disc.".length());
            for (String key : new String[] {"jukebox_song." + ns + "." + song, "item." + ns + ".music_disc_" + song + ".desc"}) {
                if (lang.has(key)) return fmt(lang, "music_disc", lang.getOrDefault(key, key));
            }
        }
        if (ns.equals("minecraft")) return minecraftName(lang, path);
        if (ns.equals("ambientsounds")) {
            int end = path.length();
            while (end > 0 && path.charAt(end - 1) >= '0' && path.charAt(end - 1) <= '9') end--;
            String base = path.substring(0, end);
            String number = end == path.length() ? "" : " " + path.substring(end);
            String key = P + "sound.ambientsounds." + (base.endsWith("-") || base.endsWith("_") ? base.substring(0, base.length() - 1) : base);
            if (lang.has(key)) return lang.getOrDefault(key, key) + number;
        }
        return null;
    }

    private static String minecraftName(Language lang, String path) {
        String[] parts = path.split("\\.");
        if (parts.length == 3 && parts[0].equals("music") && (parts[1].equals("overworld") || parts[1].equals("nether"))) {
            String biome = "biome.minecraft." + parts[2];
            if (lang.has(biome)) return fmt(lang, "music", lang.getOrDefault(biome, biome));
        }
        if (parts.length == 3 && parts[0].equals("ambient") && lang.has("biome.minecraft." + parts[1])) {
            String kind = lang.getOrDefault(P + "ambient." + parts[2], parts[2]);
            return fmt(lang, "ambient", lang.getOrDefault("biome.minecraft." + parts[1], parts[1])) + " (" + kind + ")";
        }
        return null;
    }

    private static String fmt(Language lang, String what, String value) {
        return fill(lang.getOrDefault(P + what, "%s"), value);
    }

    /** Puts the values into the pattern's "%s" places in turn (no format parsing, so a "%" in a name is harmless). */
    private static String fill(String pattern, String... values) {
        StringBuilder out = new StringBuilder();
        int from = 0;
        for (String value : values) {
            int at = pattern.indexOf("%s", from);
            if (at < 0) {
                out.append(pattern, from, pattern.length()).append(' ').append(value);
                from = pattern.length();
                continue;
            }
            out.append(pattern, from, at).append(value);
            from = at + 2;
        }
        return out.append(pattern, Math.min(from, pattern.length()), pattern.length()).toString();
    }

    /** The part of the id that differs from the subtitle's key, as a name ("grass" → "Grass"). */
    private static String part(Language lang, String ns, String path, String subtitleKey) {
        String[] id = path.split("\\.");
        String[] sub = (subtitleKey.startsWith("subtitles.") ? subtitleKey.substring(10) : subtitleKey).split("\\.");
        int i = 0;
        while (i < id.length && (id[i].equals("pf_presence") || (i < sub.length && id[i].equals(sub[i])))) i++;
        if (i >= id.length) return null;
        String word = id[i];
        if (word.equals("sound") && i + 1 < id.length) word = word + "." + id[i + 1];
        String ownKey = P + "part." + word;
        if (lang.has(ownKey)) return lang.getOrDefault(ownKey, word);
        String home = ns.startsWith("presencefootsteps") ? "minecraft" : ns;
        for (String type : new String[] {"block.", "item.", "entity."}) {
            for (String w : new String[] {word, word + "_block"}) {
                String key = type + home + "." + w;
                if (lang.has(key)) return lang.getOrDefault(key, w);
            }
        }
        return word.replace('_', ' ');
    }

    /** How many sounds use this subtitle key (counted once per sound reload). */
    private static synchronized int uses(SoundManager manager, String key) {
        if (subtitleUses == null || countedFor != manager) {
            Map<String, Integer> counts = new HashMap<>();
            for (ResourceLocation sound : manager.getAvailableSounds()) {
                WeighedSoundEvents event = manager.getSoundEvent(sound);
                Component subtitle = event == null ? null : event.getSubtitle();
                if (subtitle != null && subtitle.getContents() instanceof TranslatableContents t) {
                    counts.merge(t.getKey(), 1, Integer::sum);
                }
            }
            subtitleUses = counts;
            countedFor = manager;
        }
        return subtitleUses.getOrDefault(key, 0);
    }
}
