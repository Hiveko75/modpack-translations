package io.github.hiveko.vanillafinest.translations;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

/**
 * This mod's id was "vanilla-finest-translations" until 24 December 2026, and its built-in resource packs
 * ({@code HungarianPacks}) have the mod's id in theirs. Before the game reads them, the old pack ids are replaced in
 * the files that keep them, so the packs stay on, off and in the place the player gave them:
 * <ul>
 *   <li>options.txt: the packs that are switched on;</li>
 *   <li>data/fabric_default_resource_packs.json: Fabric API's list of the packs it has switched on once. Without
 *       this, Hungarian Translations would come back on for a player who switched it off;</li>
 *   <li>Packed Packs' resource pack profiles, and the modpack's copies of them.</li>
 * </ul>
 * A file without an old id is not written. The old jar itself is left out by Fabric Loader when both are there
 * (fabric.mod.json says that this mod provides the old id).
 */
public class OldPackIds implements PreLaunchEntrypoint {
    private static final String OLD = "vanilla-finest-translations:hungarian";
    private static final String NEW = VanillaFinestTranslations.MOD_ID + ":hungarian";
    private static final String PROFILES = "packed_packs/profiles/resourcepacks";

    @Override
    public void onPreLaunch() {
        Path game = FabricLoader.getInstance().getGameDir();
        Path config = FabricLoader.getInstance().getConfigDir();
        replace(game.resolve("options.txt"));
        replace(game.resolve("data").resolve("fabric_default_resource_packs.json"));
        replaceProfiles(config.resolve(PROFILES));
        replaceProfiles(config.resolve("modpack_defaults/config").resolve(PROFILES));
    }

    private static void replaceProfiles(Path folder) {
        if (!Files.isDirectory(folder)) return;
        try (DirectoryStream<Path> files = Files.newDirectoryStream(folder, "*.json")) {
            for (Path file : files) replace(file);
        } catch (IOException e) {
            VanillaFinestTranslations.LOGGER.warn("Old resource pack ids: could not read {} ({})", folder, e.toString());
        }
    }

    private static void replace(Path file) {
        if (!Files.isRegularFile(file)) return;
        try {
            // Latin 1 keeps every byte as it is, whatever the file's encoding
            String text = Files.readString(file, StandardCharsets.ISO_8859_1);
            if (!text.contains(OLD)) return;
            Path temp = file.resolveSibling(file.getFileName() + ".modpack-translations.tmp");
            Files.writeString(temp, text.replace(OLD, NEW), StandardCharsets.ISO_8859_1);
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
            VanillaFinestTranslations.LOGGER.info("Resource pack ids of the mod's old name replaced in {}", file.getFileName());
        } catch (IOException | SecurityException e) {
            VanillaFinestTranslations.LOGGER.warn("Old resource pack ids: could not change {} ({})", file, e.toString());
        }
    }
}
