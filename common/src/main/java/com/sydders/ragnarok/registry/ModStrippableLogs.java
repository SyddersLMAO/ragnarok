package com.sydders.ragnarok.registry;

import dev.architectury.injectables.annotations.ExpectPlatform;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.level.block.Block;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModStrippableLogs {
    private static final Map<RegistrySupplier<? extends Block>, RegistrySupplier<? extends Block>> BLOCKS =
            new LinkedHashMap<>();

    private ModStrippableLogs() {}

    public static void register(
            RegistrySupplier<? extends Block> input,
            RegistrySupplier<? extends Block> stripped
    ) {
        BLOCKS.put(input, stripped);
    }

    public static Map<RegistrySupplier<? extends Block>, RegistrySupplier<? extends Block>> getAll() {
        return Map.copyOf(BLOCKS);
    }

    @ExpectPlatform
    public static void apply() {
        throw new AssertionError();
    }
}
