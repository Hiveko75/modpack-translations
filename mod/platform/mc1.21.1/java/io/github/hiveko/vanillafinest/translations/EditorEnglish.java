package io.github.hiveko.vanillafinest.translations;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import java.util.List;
import java.util.Map;

/** Resolve editor language resources with this Minecraft version's identifier API. */
public final class EditorEnglish {
    private EditorEnglish() {}

    public static <T extends Map<String, String>> T onLoad(ResourceManager manager, List<String> languages, T translations) {
        EditorTranslations.reload(languages, translations, ModuleCheck::matches, namespace ->
                manager.getResourceStack(ResourceLocation.fromNamespaceAndPath(namespace, "lang/en_us.json")));
        return translations;
    }

    public static String english(String key) {
        return EditorTranslations.english(key);
    }
}
