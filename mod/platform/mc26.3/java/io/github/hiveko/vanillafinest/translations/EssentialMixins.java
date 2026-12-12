package io.github.hiveko.vanillafinest.translations;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.Mixins;

/**
 * Brings Essential's classes into the hard-coded texts module. Essential's loader puts the mod ("essential") and
 * its jar into the game in its own preLaunch entrypoint, after Mixin has read every mixin config, so a config that
 * names Essential's classes from the start never finds them. This entrypoint runs after Essential's (the loader
 * calls the preLaunch entrypoints in mod order, and Essential's loader comes first) and adds
 * vanilla-finest-translations.essential.mixins.json then. Mixin only reads late configs on its own while no class
 * has been changed yet, so, like Essential's loader does for its own configs, the new config is read at once by
 * calling the mixin processor's {@code select}. Essential's classes are loaded later (menus, settings), so they
 * all pass through it.
 */
public class EssentialMixins implements PreLaunchEntrypoint {
    private static final Logger LOG = LoggerFactory.getLogger("Vanilla Finest Translations");
    static final String CONFIG = "vanilla-finest-translations.essential.mixins.json";

    @Override
    public void onPreLaunch() {
        FabricLoader loader = FabricLoader.getInstance();
        if (!loader.isModLoaded("essential-container")) return;
        if (!loader.isModLoaded("essential")) {
            LOG.warn("Essential texts: Essential was not set up yet when this ran, so its menus stay English");
            return;
        }
        try {
            Mixins.addConfiguration(CONFIG);
            Object transformer = MixinEnvironment.getDefaultEnvironment().getActiveTransformer();
            Field processorField = transformer.getClass().getDeclaredField("processor");
            processorField.setAccessible(true);
            Object processor = processorField.get(transformer);
            Method select = processor.getClass().getDeclaredMethod("select", MixinEnvironment.class);
            select.setAccessible(true);
            select.invoke(processor, MixinEnvironment.getDefaultEnvironment());
            LOG.info("Essential texts: Essential's classes added to the hard-coded texts module");
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOG.warn("Essential texts: could not add Essential's classes ({}); its menus stay English", e.toString());
        }
    }
}
