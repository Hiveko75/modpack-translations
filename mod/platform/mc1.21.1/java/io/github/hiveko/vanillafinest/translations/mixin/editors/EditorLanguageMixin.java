package io.github.hiveko.vanillafinest.translations.mixin.editors;

import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.hiveko.vanillafinest.translations.EditorEnglish;
import io.github.hiveko.vanillafinest.translations.EditorTranslations;
import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/**
 * Editor modules (Axiom, Flashback): see {@link EditorEnglish}. Minecraft 1.21.1 ends {@code loadFrom} with
 * {@code ImmutableMap.copyOf} where the newer versions have {@code Map.copyOf}.
 */
@Mixin(ClientLanguage.class)
public abstract class EditorLanguageMixin {
    @ModifyExpressionValue(method = "loadFrom", at = @At(value = "INVOKE",
            target = "Lcom/google/common/collect/ImmutableMap;copyOf(Ljava/util/Map;)Lcom/google/common/collect/ImmutableMap;"))
    private static ImmutableMap<String, String> vanillaFinest$editorsEnglish(ImmutableMap<String, String> translations,
                                                                   @Local(argsOnly = true) ResourceManager resourceManager,
                                                                   @Local(argsOnly = true) List<String> languages) {
        EditorEnglish.onLoad(resourceManager, languages, translations);
        return translations;
    }

    @Inject(method = "getOrDefault", at = @At("HEAD"), cancellable = true)
    private void vanillaFinest$editorText(String key, String defaultValue, CallbackInfoReturnable<String> cir) {
        EditorTranslations.override(key, cir);
    }
}
