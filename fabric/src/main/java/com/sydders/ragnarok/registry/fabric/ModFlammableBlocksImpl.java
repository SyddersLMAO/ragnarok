package com.sydders.ragnarok.registry.fabric;

import com.sydders.ragnarok.registry.ModFlammableBlocks;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModFlammableBlocksImpl {
    private ModFlammableBlocksImpl() {}

    public static void registerFlammable(Block block, int encouragement, int flammability) {
        FlammableBlockRegistry.getDefaultInstance().add(block, encouragement, flammability);
    }

    public static Block createLog(
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        return new RotatedPillarBlock(properties);
    }

    public static Block createBlock(
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        return new Block(properties);
    }

    public static Block createLeaves(
            float leafParticleChance,
            ParticleOptions leafParticle,
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        return new UntintedParticleLeavesBlock(leafParticleChance, leafParticle, properties);
    }

    public static void apply() {
        ModFlammableBlocks.getAll().forEach((block, values) ->
                registerFlammable(block.get(), values.encouragement(), values.flammability()));
    }
}
