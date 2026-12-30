package io.github.hiveko.vanillafinest.translations;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/** Built-in packs for clients without the 26.3+ language-list hooks. */
public final class HungarianPacks implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FabricLoader loader = FabricLoader.getInstance();
        if (!loader.isModLoaded("fabric-resource-loader-v1")) return;
        ModContainer mod = loader.getModContainer(VanillaFinestTranslations.MOD_ID).orElseThrow();
        register(mod, "hungarian", "Hungarian Translations", true);
        register(mod, "hungarian_axiom_editor", "Hungarian Translations - Axiom Editor", false);
        register(mod, "hungarian_flashback_editor", "Hungarian Translations - Flashback Editor", false);
        register(mod, "hungarian_colourful_containers", "Colourful Containers Fixes", false);
    }

    private static void register(ModContainer mod, String path, String name, boolean enabled) {
        Identifier id = Identifier.fromNamespaceAndPath(VanillaFinestTranslations.MOD_ID, path);
        if (!ResourceLoader.registerBuiltinPack(id, mod, Component.literal(name),
                enabled ? PackActivationType.DEFAULT_ENABLED : PackActivationType.NORMAL)) {
            VanillaFinestTranslations.LOGGER.warn("Could not register the built-in resource pack {}", id);
        }
    }
}
