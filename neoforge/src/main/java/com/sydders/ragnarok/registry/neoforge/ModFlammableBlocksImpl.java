package com.sydders.ragnarok.registry.neoforge;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;

public final class ModFlammableBlocksImpl {
    private ModFlammableBlocksImpl() {}

    public static void registerFlammable(Block block, int encouragement, int flammability) {
        // Flammability is supplied by the NeoForge block callbacks below.
    }

    public static Block createLog(
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        return new FlammableLog(properties, fireSpreadSpeed, flammability);
    }

    public static Block createBlock(
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        return new FlammableBlock(properties, fireSpreadSpeed, flammability);
    }

    public static Block createLeaves(
            float leafParticleChance,
            ParticleOptions leafParticle,
            BlockBehaviour.Properties properties,
            int fireSpreadSpeed,
            int flammability
    ) {
        return new FlammableLeaves(leafParticleChance, leafParticle, properties, fireSpreadSpeed, flammability);
    }

    public static void apply() {
        // NeoForge flammability comes from each block's callbacks; no suppliers need resolving here.
    }

    private static class FlammableBlock extends Block {
        private final int fireSpreadSpeed;
        private final int flammability;

        private FlammableBlock(BlockBehaviour.Properties properties, int fireSpreadSpeed, int flammability) {
            super(properties);
            this.fireSpreadSpeed = fireSpreadSpeed;
            this.flammability = flammability;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return fireSpreadSpeed;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return flammability;
        }
    }

    private static final class FlammableLog extends RotatedPillarBlock {
        private final int fireSpreadSpeed;
        private final int flammability;

        private FlammableLog(BlockBehaviour.Properties properties, int fireSpreadSpeed, int flammability) {
            super(properties);
            this.fireSpreadSpeed = fireSpreadSpeed;
            this.flammability = flammability;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return fireSpreadSpeed;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return flammability;
        }
    }

    private static final class FlammableLeaves extends UntintedParticleLeavesBlock {
        private final int fireSpreadSpeed;
        private final int flammability;

        private FlammableLeaves(
                float leafParticleChance,
                net.minecraft.core.particles.ParticleOptions leafParticle,
                BlockBehaviour.Properties properties,
                int fireSpreadSpeed,
                int flammability
        ) {
            super(leafParticleChance, leafParticle, properties);
            this.fireSpreadSpeed = fireSpreadSpeed;
            this.flammability = flammability;
        }

        @Override
        public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return fireSpreadSpeed;
        }

        @Override
        public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
            return flammability;
        }
    }
}
