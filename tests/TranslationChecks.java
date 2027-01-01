package io.github.hiveko.vanillafinest.translations;

import io.github.hiveko.vanillafinest.translations.texts.Texts;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import net.minecraft.server.packs.resources.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import static org.mockito.Mockito.*;

/** Headless checks against each Minecraft classpath, with assertions enabled. */
public final class TranslationChecks {
    private TranslationChecks() {}

    public static void main(String[] args) {
        assert "1.21.11".equals(ModuleCheck.numberPart("1.21.11-rc1"));
        assert "26".equals(ModuleCheck.numberPart("26.beta"));
        assert "dev".equals(ModuleCheck.numberPart("dev"));
        String longVersion = "1" + ".23".repeat(20000);
        assert longVersion.equals(ModuleCheck.numberPart(longVersion + "-test"));
        assert "original".equals(Texts.concat("original", "original", "test.missing.translation"));
        checkEditors();
        io.github.hiveko.vanillafinest.translations.mixin.packs.PackHookChecks.check();
        checkRegistration();
        checkSounds();
        checkSubtitles();
        // The sound manager loads built-in sound events during class initialization.
        net.minecraft.SharedConstants.tryDetectVersion();
        net.minecraft.server.Bootstrap.bootStrap();
        checkPackVisibility();
        checkPackOrder();
        checkLoader();
        checkSoundCache();
        checkRows();
    }

    private static void checkPackVisibility() {
        var found = new java.util.HashMap<String, net.minecraft.server.packs.repository.Pack>();
        PackRegistration.removeHiddenPacks(found);
        String fixes = PackRegistration.packId(PackRegistration.COLOURFUL_CONTAINERS);
        found.put(fixes, null);
        found.put(PackRegistration.packId(PackRegistration.MAIN), null);
        found.put(PackRegistration.packId(PackRegistration.AXIOM_EDITOR), null);
        found.put(PackRegistration.packId(PackRegistration.FLASHBACK_EDITOR), null);
        PackRegistration.filterPacks(found, () -> List.of("en_us", "HU_HU"));
        assert found.size() == 4;
        PackRegistration.filterPacks(found, () -> List.of("en_us"));
        assert found.keySet().equals(java.util.Set.of(fixes));
        assert PackRegistration.needsRefresh(Optional.empty(), true, false);
        assert !PackRegistration.needsRefresh(Optional.empty(), false, false);
        assert PackRegistration.needsRefresh(Optional.of(false), true, true);
        assert PackRegistration.needsRefresh(Optional.of(true), false, false);
        assert !PackRegistration.needsRefresh(Optional.of(true), true, false);
    }

    private static void checkPackOrder() {
        var repo = mock(net.minecraft.server.packs.repository.PackRepository.class);
        String main = PackRegistration.packId(PackRegistration.MAIN);
        String fixes = PackRegistration.packId(PackRegistration.COLOURFUL_CONTAINERS);
        when(repo.getSelectedIds()).thenReturn(List.of("other", fixes));
        PackRegistration.refreshSelection(repo, false);
        PackRegistration.refreshSelection(repo, true);
        verify(repo, never()).setSelected(anyCollection());
        when(repo.isAvailable(main)).thenReturn(true);
        PackRegistration.refreshSelection(repo, true);
        verify(repo).setSelected(List.of("other", main, fixes));
        when(repo.getSelectedIds()).thenReturn(List.of("other"));
        PackRegistration.refreshSelection(repo, true);
        verify(repo).setSelected(List.of("other", main));
        when(repo.getSelectedIds()).thenReturn(List.of(main));
        PackRegistration.refreshSelection(repo, true);
        verify(repo, times(5)).reload();
        verify(repo, times(2)).setSelected(anyCollection());
    }

    private static void checkLoader() {
        var loader = mock(net.fabricmc.loader.api.FabricLoader.class);
        var container = mock(net.fabricmc.loader.api.ModContainer.class);
        var mainRegistrations = new ArrayList<net.fabricmc.loader.api.ModContainer>();
        var packs = new PackRegistration() {
            @Override
            boolean register(net.fabricmc.loader.api.ModContainer mod, String path, String name, boolean enabled) {
                if (MAIN.equals(path)) {
                    assert enabled;
                    mainRegistrations.add(mod);
                }
                return mod == container;
            }
        };
        packs.registerPacks(loader);
        assert mainRegistrations.isEmpty();
        verify(loader, never()).getModContainer(anyString());
        when(loader.isModLoaded("fabric-resource-loader-v1")).thenReturn(true);
        when(loader.getModContainer(VanillaFinestTranslations.MOD_ID)).thenReturn(java.util.Optional.of(container));
        packs.registerPacks(loader);
        assert mainRegistrations.size() == 1;
        assert mainRegistrations.get(0) == container;
        assert PackRegistration.mainRegistered();
        var manager = mock(net.minecraft.client.resources.language.LanguageManager.class);
        when(manager.getSelected()).thenReturn("hu_hu");
        var languages = new ArrayList<String>();
        PackRegistration.addLanguage(languages, manager, null);
        assert PackRegistration.hungarianChosen(languages);
    }

    private static void checkRegistration() {
        var expected = List.of("hungarian", "hungarian_colourful_containers",
                "hungarian_axiom_editor", "hungarian_flashback_editor");
        for (String failure : List.of("", expected.get(0), expected.get(1), expected.get(2), expected.get(3))) {
            var attempts = new ArrayList<String>();
            boolean main = PackRegistration.install((id, label, enabled) -> {
                attempts.add(id);
                assert !label.isBlank();
                assert enabled == id.equals("hungarian");
                return !id.equals(failure);
            });
            assert main == !failure.equals("hungarian");
            assert PackRegistration.mainRegistered() == main;
            assert attempts.equals(expected);
        }
        var codes = new ArrayList<String>();
        PackRegistration.addLanguage(codes, null, null);
        assert codes.isEmpty();
    }

    private static void checkSounds() {
        Map<String, String> labels = Map.of(
                "modpack-translations.esm.sound.ambientsounds.wind", "Szél",
                "modpack-translations.esm.sound.demo.one", "One",
                "biome.minecraft.forest", "Forest",
                "jukebox_song.minecraft.cat", "Cat",
                "item.example.music_disc_dog.desc", "Dog");
        SoundLabels sounds = new SoundLabels(labels::get);
        String ambient = "ambientsounds";
        assert "Szél".equals(sounds.built(ambient, "wind"));
        assert "Szél 23".equals(sounds.built(ambient, "wind23"));
        assert "Szél 03".equals(sounds.built(ambient, "wind-03"));
        assert "Szél 4".equals(sounds.built(ambient, "wind_4"));
        assert sounds.built(ambient, "wind2other") == null;
        assert sounds.built(ambient, "1".repeat(100000)) == null;
        assert "One".equals(sounds.built("demo", "one"));
        assert "Cat".equals(sounds.built("minecraft", "music_disc.cat"));
        assert "Dog".equals(sounds.built("example", "music_disc.dog"));
        assert sounds.built("example", "music_disc.missing") == null;
        assert "Forest".equals(sounds.built("minecraft", "music.overworld.forest"));
        assert "Forest".equals(sounds.built("minecraft", "music.nether.forest"));
        assert "Forest (loop)".equals(sounds.built("minecraft", "ambient.forest.loop"));
        assert sounds.built("minecraft", "music.end.forest") == null;
        assert sounds.built("minecraft", "music.nether.missing") == null;
        assert sounds.built("minecraft", "ambient.missing.loop") == null;
        assert sounds.built("minecraft", "other") == null;
    }

    private static void checkSubtitles() {
        Map<String, String> labels = Map.of(
                "modpack-translations.esm.unnamed.demo.test", "Older",
                "modpack-translations.esm.part.wind", "Wind",
                "block.minecraft.grass_block", "Grass",
                "item.demo.stick", "Stick");
        SoundLabels sounds = new SoundLabels(labels::get);
        SoundLabels.translateWidget(new Object());
        SoundLabels.translateRow(null, null);
        assert EsmSoundNames.name("invalid") == null;
        assert EsmSoundNames.name("bad namespace:path") == null;
        assert "Older".equals(sounds.subtitle("demo", "test", null, true, k -> 0));
        assert sounds.subtitle("demo", "test", null, false, k -> 0) == null;
        assert "Older".equals(sounds.subtitle("demo", "test", Component.literal(" "), true, k -> 0));
        assert "Text".equals(sounds.subtitle("demo", "test", Component.literal("Text"), true, k -> 0));
        var title = Component.translatable("subtitles.step");
        assert sounds.subtitle("demo", "step.wind", title, true, k -> 2).endsWith(" – Wind");
        assert title.getString().equals(sounds.subtitle("demo", "step.wind", title, true, k -> 1));
        assert title.getString().equals(sounds.subtitle("demo", "step", title, true, k -> 2));
        assert "Grass".equals(sounds.part("presencefootsteps", "pf_presence.grass", "step"));
        assert "Stick".equals(sounds.part("demo", "step.stick", "step"));
        assert "sound.wind".equals(sounds.part("demo", "sound.wind", "other"));
        assert "other sound".equals(sounds.part("demo", "other_sound", "unknown"));
        assert "100% Wind".equals(SoundLabels.fill("%s", "100%", "Wind"));
    }

    private static boolean editing;

    public static boolean isActive() {
        return editing;
    }

    private static Resource resource(String data) {
        return new Resource(null, () -> new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8)));
    }

    private static void checkEditors() {
        List<String> languages = List.of("en_us", "hu_hu");
        String axiom = "axiom.editorui.mainmenu.file";
        String flashback = "flashback.export_to_video";
        Map<String, String> markers = Map.of(axiom, "File", flashback, "Export");
        EditorEnglish.onLoad(null, List.of("en_us"), markers);
        var callback = new CallbackInfoReturnable<String>("getOrDefault", true);
        EditorTranslations.override(axiom, callback);
        assert !callback.isCancelled();
        assert EditorEnglish.english(axiom) == null;
        List<String> loaded = new ArrayList<>();
        EditorTranslations.reload(languages, markers, module -> module.equals("flashback.editor"), ns -> {
            loaded.add(ns);
            return List.of(resource("{\"flashback.export_to_video\":\"Export\"}"));
        });
        assert loaded.equals(List.of("flashback"));
        assert EditorEnglish.english(flashback) == null; // No Flashback UI in the headless client.
        EditorTranslations.reload(languages, markers, module -> true, ns -> List.of());
        assert EditorEnglish.english(flashback) == null;
        checkEditorLanguage(axiom);
    }

    private static void checkEditorLanguage(String marker) {
        var editor = new EditorTranslations.Editor("axiom.editor", "axiom",
                TranslationChecks.class.getName(), marker, "Axiom");
        var editors = List.of(editor);
        Resource english = resource("{\"axiom.editorui.mainmenu.file\":\"File\",\"axiom.key\":\"Open\"}");
        EditorTranslations.load(editor, Map.of(marker, "Fájl"), ns -> List.of(english));
        assert editor.english == null;
        EditorTranslations.load(editor, Map.of(marker, "File"), ns -> {
            throw new IllegalStateException("resource manager unavailable");
        });
        assert editor.english == null;
        EditorTranslations.load(editor, Map.of(marker, "File"), ns -> List.of(resource("{"), english));
        assert editor.english != null;
        editing = true;
        assert "Open".equals(EditorTranslations.english("axiom.key", editors));
        assert EditorTranslations.english("flashback.key", editors) == null;
        editing = false;
        assert EditorTranslations.english("axiom.key", editors) == null;
    }

    private static void checkSoundCache() {
        var wind = EsmSoundNames.parse("demo:step.wind");
        assert wind.equals(EsmSoundNames.parse("step.wind:demo"));
        assert "demo.mod".equals(EsmSoundNames.parse("demo.mod:step.wind").getNamespace());
        var other = EsmSoundNames.parse("step.other:demo");
        assert "demo".equals(other.getNamespace());
        assert "step.other".equals(other.getPath());
        var missing = EsmSoundNames.parse("demo:missing");
        var manager = mock(SoundManager.class);
        var event = mock(WeighedSoundEvents.class);
        var subtitle = Component.translatable("subtitles.step");
        when(event.getSubtitle()).thenReturn(subtitle);
        doReturn(List.of(wind, other, missing)).when(manager).getAvailableSounds();
        when(manager.getSoundEvent(wind)).thenReturn(event);
        when(manager.getSoundEvent(other)).thenReturn(event);
        SoundLabels sounds = new SoundLabels(key -> null);
        assert sounds.fromEvent("demo", "step.wind", false, manager, m -> m.getSoundEvent(wind)).endsWith(" – wind");
        assert sounds.fromEvent("demo", "step.other", false, manager, m -> m.getSoundEvent(other)).endsWith(" – other");
        verify(manager).getAvailableSounds();
        assert sounds.fromEvent("demo", "missing", false, manager, m -> null) == null;

        var reloaded = mock(SoundManager.class);
        doReturn(List.of(wind)).when(reloaded).getAvailableSounds();
        when(reloaded.getSoundEvent(wind)).thenReturn(event);
        assert subtitle.getString().equals(sounds.fromEvent("demo", "step.wind", false, reloaded, m -> event));
        verify(reloaded).getAvailableSounds();
    }

    private static void checkRows() {
        var row = mock(AbstractWidget.class);
        var message = Component.literal("demo:wind");
        when(row.getMessage()).thenReturn(message);
        try (var blocks = mockStatic(EsmBlockNames.class); var sounds = mockStatic(EsmSoundNames.class)) {
            blocks.when(() -> EsmBlockNames.shown("demo:wind")).thenReturn("demo:wind");
            sounds.when(() -> EsmSoundNames.name("demo:wind")).thenReturn("Szél");
            SoundLabels.translateWidget(row);
            verify(row).setMessage(Component.literal("Szél").withStyle(message.getStyle()));
            verify(row).setTooltip(any());
            blocks.when(() -> EsmBlockNames.shown("demo:wind")).thenReturn("Block");
            SoundLabels.translateWidget(row);
            verify(row).setMessage(Component.literal("Block").withStyle(message.getStyle()));
            verify(row).setTooltip(any());
        }
        var incompatible = mock(AbstractWidget.class);
        when(incompatible.getMessage()).thenThrow(new IllegalStateException("missing row"));
        SoundLabels.translateWidget(incompatible);
        SoundLabels.translateWidget(incompatible);
        verify(incompatible, never()).setMessage(any());
    }
}
