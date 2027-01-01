package io.github.hiveko.vanillafinest.translations;

import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class HungarianPacks extends PackRegistration {
    @Override
    boolean register(ModContainer mod, String path, String name, boolean enabled) {
        PackActivationType activation = enabled ? PackActivationType.DEFAULT_ENABLED : PackActivationType.NORMAL;
        Identifier id = Identifier.fromNamespaceAndPath(VanillaFinestTranslations.MOD_ID, path);
        boolean ok = ResourceLoader.registerBuiltinPack(id, mod, Component.literal(name), activation);
        if (!ok) VanillaFinestTranslations.LOGGER.warn("Could not register the built-in resource pack {}", id);
        return ok;
    }
}
