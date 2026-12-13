package io.github.hiveko.vanillafinest.translations.mixin.esm;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.hiveko.vanillafinest.translations.EsmSearch;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Extreme Sound Muffler's search field also finds the names its lists show in the game's language ({@link EsmSearch}).
 * ESM 4.04 to 4.07 have one {@code String.contains} call in {@code MufflerScreen.addSoundListButtons}: the entry
 * against the search text, both in lower case. When that finds nothing, the shown name is compared too. Extreme
 * Sound Muffler module (26.3, 26.4; see {@link io.github.hiveko.vanillafinest.translations.MixinPlugin}); targeted
 * by name, {@code require = 0}: with an ESM version built differently the search stays as ESM made it.
 */
@Pseudo
@Mixin(targets = "com.leobeliik.extremesoundmuffler.gui.MufflerScreen", remap = false)
public abstract class EsmSearchMixin {
    @WrapOperation(method = "addSoundListButtons",
            at = @At(value = "INVOKE", target = "Ljava/lang/String;contains(Ljava/lang/CharSequence;)Z"),
            remap = false, require = 0)
    private boolean vanillaFinest$searchShownName(String entry, CharSequence search, Operation<Boolean> original) {
        return original.call(entry, search) || EsmSearch.matches(entry, search.toString());
    }
}
