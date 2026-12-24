package com.sydders.ragnarok.registry.fabric;

import com.sydders.ragnarok.registry.ModStrippableLogs;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;

public final class ModStrippableLogsImpl {
    private ModStrippableLogsImpl() {}

    public static void apply() {
        ModStrippableLogs.getAll().forEach((input, stripped) ->
                StrippableBlockRegistry.register(input.get(), stripped.get()));
    }
}
