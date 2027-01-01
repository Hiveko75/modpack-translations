package io.github.hiveko.vanillafinest.translations;

import io.github.hiveko.vanillafinest.translations.texts.Texts;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.network.chat.Component;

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
        checkRegistration();
        checkSounds();
        checkSubtitles();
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
        SoundLabels.translateRow(null, null);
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
}
