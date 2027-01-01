package io.github.hiveko.vanillafinest.translations;

import io.github.hiveko.vanillafinest.translations.texts.Texts;
import java.util.Map;

/** Headless checks against each Minecraft classpath, with assertions enabled. */
public final class TranslationTest {
    private TranslationTest() {}

    public static void main(String[] args) {
        assert "1.21.11".equals(ModuleCheck.numberPart("1.21.11-rc1"));
        assert "26".equals(ModuleCheck.numberPart("26.beta"));
        assert "dev".equals(ModuleCheck.numberPart("dev"));
        String longVersion = "1" + ".23".repeat(20000);
        assert longVersion.equals(ModuleCheck.numberPart(longVersion + "-test"));

        Map<String, String> labels = Map.of("modpack-translations.esm.sound.ambientsounds.wind", "Szél");
        assert "Szél".equals(Texts.ambientSound("wind", labels::get));
        assert "Szél 23".equals(Texts.ambientSound("wind23", labels::get));
        assert "Szél 03".equals(Texts.ambientSound("wind-03", labels::get));
        assert "Szél 4".equals(Texts.ambientSound("wind_4", labels::get));
        assert Texts.ambientSound("wind2other", labels::get) == null;
        assert Texts.ambientSound("1".repeat(100000), labels::get) == null;
        assert "original".equals(Texts.concat("original", "original", "test.missing.translation"));
    }
}
