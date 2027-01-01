package io.github.hiveko.vanillafinest.translations;

import net.minecraft.locale.Language;
import net.minecraft.server.packs.resources.Resource;
import java.util.function.Function;
import java.util.function.Predicate;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Editor modules: Axiom's editor and Flashback's replay editor in English unless their Hungarian
 * add-on (Hungarian Translations - Axiom Editor / - Flashback Editor) is switched on.
 *
 * <p>Both editors take some texts from the same keys as the mod's other screens: Axiom's View options, world
 * properties and key bindings are also in its Alt menu and settings; Flashback's movement, export and advanced
 * options are also in its settings and the replay list. Hungarian Translations has those keys in Hungarian for
 * those screens, so with the add-on off the editor came out half Hungarian. While an editor is open and its
 * add-on is off, every text of that mod ({@code axiom.*} / {@code flashback.*}) is the mod's English; outside
 * the editor nothing changes. Nothing happens in English, or when the add-on is on (a text only the add-on
 * translates differs from the English one). Modules {@code axiom.editor} and {@code flashback.editor} in
 * {@link ModuleCheck}. See {@link io.github.hiveko.vanillafinest.translations.mixin.editors.EditorLanguageMixin}.
 */
public final class EditorTranslations {
    private static final Logger LOGGER = LoggerFactory.getLogger("Modpack Translations");

    static final class Editor {
        final String module, namespace, prefix, uiClass, marker, name;
        volatile Map<String, String> english;
        MethodHandle isActive;
        boolean lookedUp;

        Editor(String module, String namespace, String uiClass, String marker, String name) {
            this.module = module;
            this.namespace = namespace;
            this.prefix = namespace + ".";
            this.uiClass = uiClass;
            this.marker = marker;
            this.name = name;
        }
    }

    private static final List<Editor> EDITORS = List.of(
            new Editor("axiom.editor", "axiom", "com.moulberry.axiom.editor.EditorUI",
                    "axiom.editorui.mainmenu.file", "Axiom editor"),
            new Editor("flashback.editor", "flashback", "com.moulberry.flashback.editor.ui.ReplayUI",
                    "flashback.export_to_video", "Flashback editor"));

    private EditorTranslations() {
    }

    /** Called with the finished texts of a newly loaded language. */
    static void reload(List<String> languages, Map<String, String> translations,
                       Predicate<String> available, Function<String, List<Resource>> resources) {
        for (Editor editor : EDITORS) {
            editor.english = null;
            if (languages.size() >= 2 && available.test(editor.module)) {
                load(editor, translations, resources);
            }
        }
    }

    static void load(Editor editor, Map<String, String> translations, Function<String, List<Resource>> resources) {
        Map<String, String> en = new HashMap<>();
        try {
            for (Resource resource : resources.apply(editor.namespace)) {
                try (InputStream in = resource.open()) {
                    Language.loadFromJson(in, en::put);
                } catch (Exception ex) {
                    LOGGER.warn("Could not read English texts for {}: {}", editor.namespace, ex.toString());
                }
            }
        } catch (RuntimeException ex) {
            return;
        }
        String marker = en.get(editor.marker);
        if (marker == null) return;
        if (marker.equals(translations.get(editor.marker))) {
            editor.english = Map.copyOf(en);
            LOGGER.info("{}: shown in English (its Hungarian add-on is off)", editor.name);
        } else {
            LOGGER.info("{}: its Hungarian add-on is on, the editor follows the game's language", editor.name);
        }
    }

    /** The mod's English text for this key while its editor is open, or null. */
    public static void override(String key, CallbackInfoReturnable<String> callback) {
        String en = english(key);
        if (en != null) callback.setReturnValue(en);
    }

    static String english(String key) {
        return english(key, EDITORS);
    }

    static String english(String key, List<Editor> editors) {
        for (Editor e : editors) {
            Map<String, String> en = e.english;
            if (en == null || !key.startsWith(e.prefix)) continue;
            return open(e) ? en.get(key) : null;
        }
        return null;
    }

    private static boolean open(Editor e) {
        if (!e.lookedUp) {
            e.lookedUp = true;
            try {
                Class<?> ui = Class.forName(e.uiClass);
                e.isActive = MethodHandles.publicLookup().findStatic(ui, "isActive", MethodType.methodType(boolean.class));
            } catch (ReflectiveOperationException | LinkageError ex) {
                LOGGER.warn("{}: {}.isActive not found, the editor keeps the game's language", e.name, e.uiClass);
            }
        }
        if (e.isActive == null) return false;
        try {
            return (boolean) e.isActive.invokeExact();
        } catch (Throwable t) {
            return false;
        }
    }
}
