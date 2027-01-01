package io.github.hiveko.vanillafinest.translations.mixin.esm;

import io.github.hiveko.vanillafinest.translations.SoundLabels;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Extreme Sound Muffler 4.06's list rows show their text as it was given. In the Blocks list that is the block
 * name ESM saved the first time (English on a new instance), so the list stayed English in another language.
 * After a row is made, a block's English name is replaced by its name in the game's language ({@link EsmBlockNames});
 * sound ids ("minecraft:…") get a readable name ({@link EsmSoundNames}) with the id in the tooltip. Only the shown text changes: ESM still keeps and
 * saves its own names, so muffled blocks stay muffled. Extreme Sound Muffler module (any ESM version; see
 * {@link io.github.hiveko.vanillafinest.translations.MixinPlugin}); targeted by name, in the optional mixin list, and it
 * leaves the rows alone when ESM's row class is missing or is no widget (made with 4.06; 4.04, 4.05 and 4.07 build their rows the same way).
 */
@Pseudo
@Mixin(targets = "com.leobeliik.extremesoundmuffler.gui.buttons.soundSlider.ESMSlider", remap = false)
public abstract class EsmSliderMixin {
    @Inject(method = "<init>", at = @At("RETURN"), remap = false, require = 0)
    private void vanillaFinest$blockNameInGameLanguage(CallbackInfo ci) {
        SoundLabels.translateWidget(this);
    }
}
