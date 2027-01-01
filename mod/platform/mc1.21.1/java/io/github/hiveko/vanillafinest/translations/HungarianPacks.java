package io.github.hiveko.vanillafinest.translations;

import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class HungarianPacks extends PackRegistration {
    /** Fabric API for 1.21.1 has only the older resource loader module. */
    @Override
    String resourceLoaderModule() {
        return "fabric-resource-loader-v0";
    }

    @Override
    boolean register(ModContainer mod, String path, String name, boolean enabled) {
        ResourcePackActivationType activation = enabled ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL;
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(VanillaFinestTranslations.MOD_ID, path);
        boolean ok = ResourceManagerHelper.registerBuiltinResourcePack(id, mod, Component.literal(name), activation);
        if (!ok) VanillaFinestTranslations.LOGGER.warn("Could not register the built-in resource pack {}", id);
        return ok;
    }
}
