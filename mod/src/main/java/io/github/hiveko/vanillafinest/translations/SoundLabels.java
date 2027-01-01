package io.github.hiveko.vanillafinest.translations;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.locale.Language;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;

/** Version-independent labels for Extreme Sound Muffler. The platform supplies sound IDs and event counts. */
public final class SoundLabels {
    private static final String P = "modpack-translations.esm.";
    private final Function<String, String> lookup;

    SoundLabels(Function<String, String> lookup) {
        this.lookup = lookup;
    }

    /** ESM lists path:namespace for dotted paths. Also accept standard namespace:path IDs. */
    static <T> T parse(String id, BiFunction<String, String, T> build, Function<String, T> parseId) {
        int colon = id.indexOf(':');
        if (colon < 0) return null;
        String left = id.substring(0, colon);
        String right = id.substring(colon + 1);
        return left.contains(".") && !right.contains(".") ? build.apply(right, left) : parseId.apply(id);
    }

    private static boolean failed = false;
    private static boolean warned = false;

    public static void translateWidget(Object row) {
        if (failed || !(row instanceof AbstractWidget widget)) return;
        try {
            translateRow(widget, widget.getMessage());
        } catch (RuntimeException e) {
            if (!warned) {
                warned = true;
                VanillaFinestTranslations.LOGGER.warn("Could not translate an Extreme Sound Muffler row: {}", e.toString());
            }
        } catch (LinkageError e) {
            failed = true;
            VanillaFinestTranslations.LOGGER.warn("Incompatible Extreme Sound Muffler row: {}", e.toString());
        }
    }

    static void translateRow(AbstractWidget self, Component message) {
        if (message == null) return;
        String text = message.getString();
        String shown = EsmBlockNames.shown(text);
        // keep the colour ESM gave the row (green when muffled)
        if (!shown.equals(text)) {
            self.setMessage(Component.literal(shown).withStyle(message.getStyle()));
            return;
        }
        // sound rows: a readable name in the game's language, the id in the tooltip
        String name = EsmSoundNames.name(text);
        if (name != null && !name.equals(text)) {
            self.setMessage(Component.literal(name).withStyle(message.getStyle()));
            self.setTooltip(Tooltip.create(Component.literal(text)));
        }
    }

    String subtitle(String ns, String path, Component subtitle, boolean useFallback, ToIntFunction<String> uses) {
        if (subtitle == null || subtitle.getString().isBlank()) return useFallback ? lookup.apply(P + "unnamed." + ns + "." + path) : null;
        String text = subtitle.getString();
        if (subtitle.getContents() instanceof TranslatableContents t && uses.applyAsInt(t.getKey()) > 1) {
            String detail = part(ns, path, t.getKey());
            if (detail != null) return fill(value(P + "with", "%s – %s"), text, detail);
        }
        return text;
    }

    private String value(String key, String fallback) {
        String result = lookup.apply(key);
        return result == null ? fallback : result;
    }

    String built(String ns, String path) {
        String direct = lookup.apply(P + "sound." + ns + "." + path);
        if (direct != null) return direct;
        if (path.startsWith("music_disc.")) {
            // the song's name: its jukebox song text, else the disc item's text (also for other mods' discs)
            String song = path.substring("music_disc.".length());
            for (String key : new String[] {"jukebox_song." + ns + "." + song, "item." + ns + ".music_disc_" + song + ".desc"}) {
                String title = lookup.apply(key);
                if (title != null) return fmt("music_disc", title);
            }
        }
        if (ns.equals("minecraft")) return minecraftName(path);
        if (ns.equals("ambientsounds")) {
            return ambientSound(path);
        }
        return null;
    }

    private String minecraftName(String path) {
        String[] parts = path.split("\\.");
        if (parts.length == 3 && parts[0].equals("music") && (parts[1].equals("overworld") || parts[1].equals("nether"))) {
            String biome = "biome.minecraft." + parts[2];
            String title = lookup.apply(biome);
            if (title != null) return fmt("music", title);
        }
        if (parts.length == 3 && parts[0].equals("ambient") && lookup.apply("biome.minecraft." + parts[1]) != null) {
            String kind = value(P + "ambient." + parts[2], parts[2]);
            return fmt("ambient", value("biome.minecraft." + parts[1], parts[1])) + " (" + kind + ")";
        }
        return null;
    }

    private String fmt(String what, String value) {
        return fill(value(P + what, "%s"), value);
    }

    /** Puts the values into the pattern's "%s" places in turn (no format parsing, so a "%" in a name is harmless). */
    static String fill(String pattern, String... values) {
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
    String part(String ns, String path, String subtitleKey) {
        String[] id = path.split("\\.");
        String[] sub = (subtitleKey.startsWith("subtitles.") ? subtitleKey.substring(10) : subtitleKey).split("\\.");
        int i = 0;
        while (i < id.length && (id[i].equals("pf_presence") || (i < sub.length && id[i].equals(sub[i])))) i++;
        if (i >= id.length) return null;
        String word = id[i];
        if (word.equals("sound") && i + 1 < id.length) word = word + "." + id[i + 1];
        String ownKey = P + "part." + word;
        String own = lookup.apply(ownKey);
        if (own != null) return own;
        String home = ns.startsWith("presencefootsteps") ? "minecraft" : ns;
        for (String type : new String[] {"block.", "item.", "entity."}) {
            for (String w : new String[] {word, word + "_block"}) {
                String key = type + home + "." + w;
                String translated = lookup.apply(key);
                if (translated != null) return translated;
            }
        }
        return word.replace('_', ' ');
    }

    /** Resolve the unnumbered AmbientSounds key and preserve any trailing variant number. */
    private String ambientSound(String path) {
        int end = path.length();
        while (end > 0 && path.charAt(end - 1) >= '0' && path.charAt(end - 1) <= '9') end--;
        String base = path.substring(0, end);
        if (base.endsWith("-") || base.endsWith("_")) base = base.substring(0, base.length() - 1);
        String label = lookup.apply("modpack-translations.esm.sound.ambientsounds." + base);
        if (label == null || end == path.length()) return label;
        return label + " " + path.substring(end);
    }

    private static Map<String, Integer> subtitleUses;
    private static SoundManager countedFor;

    static String resolve(String ns, String path, boolean useFallback, Function<SoundManager, WeighedSoundEvents> event) {
        Language lang = Language.getInstance();
        SoundLabels labels = new SoundLabels(key -> lang.has(key) ? lang.getOrDefault(key, key) : null);
        String built = labels.built(ns, path);
        if (built != null) return built;
        return labels.fromEvent(ns, path, useFallback, Minecraft.getInstance().getSoundManager(), event);
    }

    String fromEvent(String ns, String path, boolean useFallback, SoundManager manager,
                     Function<SoundManager, WeighedSoundEvents> event) {
        WeighedSoundEvents sound = event.apply(manager);
        Component subtitle = sound == null ? null : sound.getSubtitle();
        return subtitle(ns, path, subtitle, useFallback, key -> uses(manager, key));
    }

    /** How many sounds use this subtitle key (counted once per sound reload). */
    private static synchronized int uses(SoundManager manager, String key) {
        if (subtitleUses == null || countedFor != manager) {
            Map<String, Integer> counts = new HashMap<>();
            for (var sound : manager.getAvailableSounds()) {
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
