package io.github.hiveko.vanillafinest.translations;

import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.Options;
import net.minecraft.client.resources.language.LanguageManager;

/** Shared registration order and startup language handling for the modern pack-list hooks. */
public abstract class PackRegistration implements ClientModInitializer {
    public static final String MAIN = "hungarian";
    public static final String COLOURFUL_CONTAINERS = "hungarian_colourful_containers";
    public static final String AXIOM_EDITOR = "hungarian_axiom_editor";
    public static final String FLASHBACK_EDITOR = "hungarian_flashback_editor";

    private static boolean registered = false;

    static boolean mainRegistered() {
        return registered;
    }

    abstract boolean register(ModContainer mod, String path, String name, boolean enabled);

    /** The Fabric API module that registers built-in packs. Minecraft 1.21.1 only has the older one. */
    String resourceLoaderModule() {
        return "fabric-resource-loader-v1";
    }

    @Override
    public final void onInitializeClient() {
        FabricLoader loader = FabricLoader.getInstance();
        if (!loader.isModLoaded(resourceLoaderModule())) {
            VanillaFinestTranslations.LOGGER.warn("Fabric API is not installed: the built-in Hungarian resource packs are not available");
            return;
        }
        ModContainer mod = loader.getModContainer(VanillaFinestTranslations.MOD_ID).orElseThrow();
        install((id, label, enabled) -> register(mod, id, label, enabled));
    }

    @FunctionalInterface
    interface Registrar {
        boolean add(String path, String name, boolean enabled);
    }

    /** Attempt every pack, even after a failure. Only the main pack controls language changes. */
    static boolean install(Registrar packs) {
        registered = packs.add(MAIN, "Hungarian Translations", true);
        boolean containers = packs.add(COLOURFUL_CONTAINERS, "Colourful Containers Fixes", false);
        boolean axiom = packs.add(AXIOM_EDITOR, "Hungarian Translations - Axiom Editor", false);
        boolean flashback = packs.add(FLASHBACK_EDITOR, "Hungarian Translations - Flashback Editor", false);
        if (registered && containers && axiom && flashback) {
            VanillaFinestTranslations.LOGGER.info("Built-in resource packs registered (Hungarian Translations, two Hungarian add-ons, Colourful Containers Fixes)");
        }
        return registered;
    }

    // Pack registration can run before the client finishes constructing its language manager.
    static void addLanguage(List<String> codes, LanguageManager manager, Options options) {
        if (manager != null) codes.add(manager.getSelected());
        else if (options != null) codes.add(options.languageCode);
    }
}
