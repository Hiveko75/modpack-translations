package io.github.hiveko.vanillafinest.translations;

import net.minecraft.locale.Language;
import org.slf4j.LoggerFactory;

import java.text.Normalizer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Extreme Sound Muffler's search field for the names its lists show in the game's language
 * ({@link io.github.hiveko.vanillafinest.translations.mixin.esm.EsmSearchMixin}). ESM compares the search text with
 * the sound's id ("minecraft:entity.cow.ambient") or with the block's English name, which is what it keeps, while
 * the rows show the name in the game's language ({@link EsmSoundNames}, {@link EsmBlockNames}). So a Hungarian
 * word found nothing. ESM's own comparison still runs first, so searching by id or by English name still works.
 *
 * <p>Letters are also compared without their accents, so "szel" finds "szél". The shown names are worked out once
 * per entry and kept until the game's language changes.
 */
public final class EsmSearch {
    private static final Pattern MARKS = Pattern.compile("\\p{M}+");
    private static final Map<String, String> names = new HashMap<>();
    private static Language namesFor = null;
    private static String lastSearch = "";
    private static String lastPlainSearch = "";
    private static boolean warned = false;

    private EsmSearch() {
    }

    /**
     * True when the name ESM's list shows for this entry contains the search text. Both come in lower case, as
     * ESM made them for its own comparison.
     */
    public static synchronized boolean matches(String entry, String search) {
        if (entry == null || search == null || search.isEmpty()) return false;
        try {
            String name = name(entry);
            if (name.isEmpty()) return false;
            if (name.contains(search)) return true;
            if (!search.equals(lastSearch)) {
                lastSearch = search;
                lastPlainSearch = plain(search);
            }
            return !lastPlainSearch.isEmpty() && plain(name).contains(lastPlainSearch);
        } catch (RuntimeException e) {
            // the entry is then only found the way ESM finds it
            if (!warned) {
                warned = true;
                LoggerFactory.getLogger("Modpack Translations")
                        .warn("Extreme Sound Muffler module: search by shown name failed for an entry: {}", e.toString());
            }
            return false;
        }
    }

    /** The shown name in lower case, or "" when the row shows the entry as it is. */
    private static synchronized String name(String entry) {
        Language lang = Language.getInstance();
        if (lang != namesFor) {
            names.clear();
            namesFor = lang;
        }
        String name = names.get(entry);
        if (name == null) {
            String shown = EsmBlockNames.shownForLowerCase(entry);
            if (shown == null) shown = EsmSoundNames.name(entry);
            name = shown == null ? "" : shown.toLowerCase(Locale.ROOT);
            names.put(entry, name);
        }
        return name;
    }

    private static String plain(String text) {
        return MARKS.matcher(Normalizer.normalize(text, Normalizer.Form.NFD)).replaceAll("");
    }
}
