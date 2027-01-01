package io.github.hiveko.vanillafinest.translations.mixin.packs;

import java.util.HashMap;
import net.minecraft.server.packs.repository.Pack;

/** Verify the modify-argument callback preserves the map reference used by Packed Packs. */
public final class PackHookChecks {
    private PackHookChecks() {}

    public static void check() {
        var hook = new PackRepositoryMixin() {};
        var found = new HashMap<String, Pack>();
        found.put("vanilla", null);
        assert hook.vanillaFinest$hideHungarianPacks(found) == found;
        assert found.containsKey("vanilla");
    }
}
