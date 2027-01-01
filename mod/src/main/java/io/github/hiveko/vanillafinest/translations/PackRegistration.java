package io.github.hiveko.vanillafinest.translations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;

/**
 * The resource packs built into the jar and listed under Resource Packs like any other pack, so the
 * translations always match the code that makes the texts translatable:
 * <ul>
 *   <li>{@code modpack-translations:hungarian}: Hungarian Translations, the main pack. On by default;
 *       it can be moved or switched off in the list.</li>
 *   <li>{@code …:hungarian_axiom_editor} and {@code …:hungarian_flashback_editor}: its editor add-ons, off by
 *       default.</li>
 *   <li>{@code …:hungarian_colourful_containers}: Colourful Containers Fixes, off by default (the Vanilla Finest
 *       packs' resource pack profiles switch it on). Coloured ON/OFF values in English and Hungarian, and
 *       Colourful Containers' own texts in Hungarian.</li>
 * </ul>
 * The three Hungarian-only packs exist only while Hungarian is one of the chosen languages (the game's language
 * or one of Language Reload's further languages): otherwise they are left out of the pack list
 * ({@link #removeHiddenPacks}), so neither the Resource Packs screen nor Packed Packs shows them, and profiles
 * that name them skip them. When Hungarian is added or removed later, the list is refreshed
 * ({@link #languagesReloaded}); on adding, Hungarian Translations is switched on again right below Colourful
 * Containers Fixes (where the Vanilla Finest profiles have it). Colourful Containers Fixes is always listed.
 * <p>
 * The packs are folders under {@code resourcepacks/} in the jar. Needs Fabric API (its resource loader);
 * without it the modules still work and the packs are just not there.
 */
public abstract class PackRegistration implements ClientModInitializer {
    public static final String MAIN = "hungarian";
    public static final String COLOURFUL_CONTAINERS = "hungarian_colourful_containers";
    public static final String AXIOM_EDITOR = "hungarian_axiom_editor";
    public static final String FLASHBACK_EDITOR = "hungarian_flashback_editor";

    static final String HUNGARIAN = "hu_hu";
    /** The packs that are only listed while Hungarian is chosen. */
    private static final Set<String> HUNGARIAN_ONLY = Set.of(packId(MAIN), packId(AXIOM_EDITOR), packId(FLASHBACK_EDITOR));

    /** Whether Hungarian was chosen at the last language load; empty before the first one. */
    private static Optional<Boolean> lastChosen = Optional.empty();

    private static boolean registered = false;

    static boolean mainRegistered() {
        return registered;
    }

    abstract boolean register(ModContainer mod, String path, String name, boolean enabled);

    /** The Fabric API module that registers built-in packs. Minecraft 1.21.1 only has the older one. */
    String resourceLoaderModule() {
        return "fabric-resource-loader-v1";
    }

    @Override
    public final void onInitializeClient() {
        registerPacks(FabricLoader.getInstance());
    }

    final void registerPacks(FabricLoader loader) {
        if (!loader.isModLoaded(resourceLoaderModule())) {
            VanillaFinestTranslations.LOGGER.warn("Fabric API is not installed: the built-in Hungarian resource packs are not available");
            return;
        }
        ModContainer mod = loader.getModContainer(VanillaFinestTranslations.MOD_ID).orElseThrow();
        install((id, label, enabled) -> register(mod, id, label, enabled));
    }

    @FunctionalInterface
    interface Registrar {
        boolean add(String path, String name, boolean enabled);
    }

    /** Attempt every pack, even after a failure. Only the main pack controls language changes. */
    static boolean install(Registrar packs) {
        registered = packs.add(MAIN, "Hungarian Translations", true);
        boolean containers = packs.add(COLOURFUL_CONTAINERS, "Colourful Containers Fixes", false);
        boolean axiom = packs.add(AXIOM_EDITOR, "Hungarian Translations - Axiom Editor", false);
        boolean flashback = packs.add(FLASHBACK_EDITOR, "Hungarian Translations - Flashback Editor", false);
        if (registered && containers && axiom && flashback) {
            VanillaFinestTranslations.LOGGER.info("Built-in resource packs registered (Hungarian Translations, two Hungarian add-ons, Colourful Containers Fixes)");
        }
        return registered;
    }

    // Pack registration can run before the client finishes constructing its language manager.
    static void addLanguage(List<String> codes, LanguageManager manager, Options options) {
        if (manager != null) codes.add(manager.getSelected());
        else if (options != null) codes.add(options.languageCode);
    }

    /** The pack id as the pack list knows it ({@code modpack-translations:<path>}). */
    static String packId(String path) {
        return VanillaFinestTranslations.MOD_ID + ":" + path;
    }

    /**
     * The chosen languages: the game's language, then Language Reload's further languages (read from its
     * settings, which are there before the game's language manager exists).
     */
    static List<String> chosenLanguages() {
        List<String> out = new ArrayList<>();
        Minecraft mc = Minecraft.getInstance();
        if (mc != null) {
            addLanguage(out, mc.getLanguageManager(), mc.options);
        }
        if (FabricLoader.getInstance().isModLoaded("languagereload")) {
            try {
                Class<?> config = Class.forName("jerozgen.languagereload.config.Config");
                Object settings = config.getMethod("getInstance").invoke(null);
                if (settings != null && config.getField("fallbacks").get(settings) instanceof Collection<?> more) {
                    for (Object code : more) out.add(String.valueOf(code));
                }
            } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
                VanillaFinestTranslations.LOGGER.debug("Could not read Language Reload's languages", e);
            }
        }
        return out;
    }

    static boolean hungarianChosen(List<String> codes) {
        for (String code : codes) if (HUNGARIAN.equalsIgnoreCase(code)) return true;
        return false;
    }

    /**
     * Takes the Hungarian-only packs out of a pack list that is being built, unless Hungarian is chosen. Works on
     * the list itself, before the game copies it, so Packed Packs (which keeps its own reference to the same list)
     * doesn't see them either. Data pack lists never contain these packs and are left alone.
     */
    public static void removeHiddenPacks(Map<String, Pack> found) {
        filterPacks(found, PackRegistration::chosenLanguages);
    }

    static void filterPacks(Map<String, Pack> found, java.util.function.Supplier<List<String>> languages) {
        boolean has = false;
        for (String id : HUNGARIAN_ONLY) has |= found.containsKey(id);
        if (!has || hungarianChosen(languages.get())) return;
        found.keySet().removeAll(HUNGARIAN_ONLY);
    }

    /**
     * After every language load: when Hungarian was added or removed, the pack list is brought up to date. At the
     * first language load of a session the list is only checked against the languages (in case Language Reload's
     * settings could not be read yet when the list was first built).
     */
    public static void languagesReloaded() {
        if (!mainRegistered()) return;
        boolean chosen = hungarianChosen(chosenLanguages());
        Optional<Boolean> before = lastChosen;
        lastChosen = Optional.of(chosen);
        Minecraft mc = Minecraft.getInstance();
        boolean listed = mc.getResourcePackRepository().isAvailable(packId(MAIN));
        if (!needsRefresh(before, chosen, listed)) return;
        mc.execute(() -> updatePackList(mc, chosen));
    }

    static boolean needsRefresh(Optional<Boolean> previous, boolean chosen, boolean listed) {
        return previous.orElse(listed) != chosen;
    }

    static void refreshSelection(PackRepository repo, boolean chosen) {
        String main = packId(MAIN);
        boolean wasSelected = repo.getSelectedIds().contains(main);
        repo.reload(); // lists or leaves out the Hungarian-only packs; left-out packs drop out of the selection
        if (chosen && !wasSelected && repo.isAvailable(main)) {
            List<String> ids = new ArrayList<>(repo.getSelectedIds()); // lowest priority first
            ids.remove(main);
            int fixes = ids.indexOf(packId(COLOURFUL_CONTAINERS));
            if (fixes >= 0) ids.add(fixes, main); else ids.add(main);
            repo.setSelected(ids);
        }
    }

    private static void updatePackList(Minecraft mc, boolean chosen) {
        PackRepository repo = mc.getResourcePackRepository();
        refreshSelection(repo, chosen);
        VanillaFinestTranslations.LOGGER.info(chosen
                ? "Hungarian was added to the languages: the Hungarian resource packs are listed again"
                : "Hungarian is no longer one of the languages: the Hungarian resource packs are hidden");
        mc.options.updateResourcePacks(repo); // saves options.txt and reloads the resources when the list changed
    }
}
