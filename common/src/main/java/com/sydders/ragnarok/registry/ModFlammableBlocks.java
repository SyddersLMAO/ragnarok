package com.sydders.ragnarok.registry;

import dev.architectury.injectables.annotations.ExpectPlatform;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.particles.ParticleOptions;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModFlammableBlocks {
    private static final Map<RegistrySupplier<? extends Block>, Flammability> BLOCKS =
            new LinkedHashMap<>();

    public static void register(
            RegistrySupplier<? extends Block> block,
            int encouragement,
            int flammability
    ) {
        BLOCKS.put(block, new Flammability(encouragement, flammability));
    }

    public static Map<RegistrySupplier<? extends Block>, Flammability> getAll() {
        return Map.copyOf(BLOCKS);
    }

    @ExpectPlatform
    public static Block createBlock(
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static Block createLeaves(
            float leafParticleChance,
            ParticleOptions leafParticle,
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static void registerFlammable(Block block, int encouragement, int flammability) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static Block createLog(
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static void apply() {
        throw new AssertionError();
    }

    public record Flammability(int encouragement, int flammability) {}
}
