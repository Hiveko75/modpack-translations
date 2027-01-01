package io.github.hiveko.vanillafinest.translations;

import java.util.List;
import net.minecraft.client.Options;
import net.minecraft.client.resources.language.LanguageManager;

/** Shared registration order and startup language handling for the modern pack-list hooks. */
final class PackRegistration {
    static final String MAIN = "hungarian";
    static final String COLOURFUL_CONTAINERS = "hungarian_colourful_containers";
    static final String AXIOM_EDITOR = "hungarian_axiom_editor";
    static final String FLASHBACK_EDITOR = "hungarian_flashback_editor";

    private PackRegistration() {}

    @FunctionalInterface
    interface Registrar {
        boolean add(String path, String name, boolean enabled);
    }

    /** Attempt every pack, even after a failure. Only the main pack controls language changes. */
    static boolean install(Registrar packs) {
        boolean main = packs.add(MAIN, "Hungarian Translations", true);
        boolean containers = packs.add(COLOURFUL_CONTAINERS, "Colourful Containers Fixes", false);
        boolean axiom = packs.add(AXIOM_EDITOR, "Hungarian Translations - Axiom Editor", false);
        boolean flashback = packs.add(FLASHBACK_EDITOR, "Hungarian Translations - Flashback Editor", false);
        if (main && containers && axiom && flashback) {
            VanillaFinestTranslations.LOGGER.info("Built-in resource packs registered (Hungarian Translations, two Hungarian add-ons, Colourful Containers Fixes)");
        }
        return main;
    }

    // Pack registration can run before the client finishes constructing its language manager.
    static void addLanguage(List<String> codes, LanguageManager manager, Options options) {
        if (manager != null) codes.add(manager.getSelected());
        else if (options != null) codes.add(options.languageCode);
    }
}
