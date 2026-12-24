package com.sydders.ragnarok.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class RockFeature extends Feature<RockFeature.Config> {
    public RockFeature() {
        super(Config.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<Config> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        Config config = context.config();

        int radius = between(random, config.minRadius(), config.maxRadius());
        int blobCount = between(random, config.minBlobs(), config.maxBlobs());

        List<Blob> blobs = new ArrayList<>();

        for (int i = 0; i < blobCount; i++) {
            int horizontalRadius = between(random, Math.max(1, radius / 2), radius);

            int radiusX = Math.max(1, horizontalRadius + between(random, -1, 1));
            int radiusZ = Math.max(1, horizontalRadius + between(random, -1, 1));
            int height = between(random, 1, Math.max(1, radius / 2 + 1));

            int offsetX = between(random, -radius / 2, radius / 2);
            int offsetZ = between(random, -radius / 2, radius / 2);
            int offsetY = between(random, 0, Math.max(0, height / 2));

            blobs.add(new Blob(
                    offsetX,
                    offsetY,
                    offsetZ,
                    radiusX,
                    height,
                    radiusZ
            ));
        }

        Set<BlockPos> placedPositions = new HashSet<>();

        for (int y = -1; y <= radius; y++) {
            for (int x = -radius * 2; x <= radius * 2; x++) {
                for (int z = -radius * 2; z <= radius * 2; z++) {
                    if (!insideAnyBlob(x, y, z, blobs, config.roughness(), random)) {
                        continue;
                    }

                    BlockPos pos = origin.offset(x, y, z);
                    BlockPos belowPos = pos.below();

                    BlockState current = level.getBlockState(pos);
                    BlockState below = level.getBlockState(belowPos);

                    boolean replaceable = current.isAir()
                            || current.is(Blocks.GRASS_BLOCK)
                            || current.is(Blocks.DIRT)
                            || current.is(Blocks.COARSE_DIRT)
                            || current.is(Blocks.ROOTED_DIRT);

                    boolean supported = below.isFaceSturdy(level, belowPos, Direction.UP)
                            || placedPositions.contains(belowPos);

                    if (!replaceable || !supported) {
                        continue;
                    }

                    BlockState state = random.nextFloat() < config.secondaryChance()
                            ? config.secondaryState()
                            : config.primaryState();

                    setBlock(level, pos, state);
                    placedPositions.add(pos.immutable());
                }
            }
        }

        if (placedPositions.size() < 2) {
            return !placedPositions.isEmpty();
        }

        List<BlockPos> positions = new ArrayList<>(placedPositions);

        boolean hasPrimary = positions.stream()
                .anyMatch(pos -> level.getBlockState(pos).equals(config.primaryState()));

        boolean hasSecondary = positions.stream()
                .anyMatch(pos -> level.getBlockState(pos).equals(config.secondaryState()));

        int firstIndex = random.nextInt(positions.size());

        if (!hasPrimary) {
            setBlock(level, positions.get(firstIndex), config.primaryState());
        }

        if (!hasSecondary) {
            int secondIndex = random.nextInt(positions.size() - 1);

            if (secondIndex >= firstIndex) {
                secondIndex++;
            }

            setBlock(level, positions.get(secondIndex), config.secondaryState());
        }

        return !placedPositions.isEmpty();
    }

    private static boolean insideAnyBlob(
            int x,
            int y,
            int z,
            List<Blob> blobs,
            float roughness,
            RandomSource random
    ) {
        for (Blob blob : blobs) {
            double nx = (double) (x - blob.x()) / blob.radiusX();
            double ny = (double) (y - blob.y()) / blob.height();
            double nz = (double) (z - blob.z()) / blob.radiusZ();

            double distance = nx * nx + ny * ny + nz * nz;
            double variation = random.nextDouble() * roughness;

            if (distance <= 1.0 + variation) {
                return true;
            }
        }

        return false;
    }

    private static int between(RandomSource random, int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    private record Blob(
            int x,
            int y,
            int z,
            int radiusX,
            int height,
            int radiusZ
    ) {}

    public record Config(
            BlockState primaryState,
            BlockState secondaryState,
            int minRadius,
            int maxRadius,
            int minBlobs,
            int maxBlobs,
            float secondaryChance,
            float roughness
    ) implements FeatureConfiguration {

        public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        BlockState.CODEC.fieldOf("primary_state")
                                .forGetter(Config::primaryState),
                        BlockState.CODEC.fieldOf("secondary_state")
                                .forGetter(Config::secondaryState),
                        Codec.intRange(2, 8).fieldOf("min_radius")
                                .forGetter(Config::minRadius),
                        Codec.intRange(2, 8).fieldOf("max_radius")
                                .forGetter(Config::maxRadius),
                        Codec.intRange(1, 8).fieldOf("min_blobs")
                                .forGetter(Config::minBlobs),
                        Codec.intRange(1, 8).fieldOf("max_blobs")
                                .forGetter(Config::maxBlobs),
                        Codec.floatRange(0.0F, 1.0F).fieldOf("secondary_chance")
                                .forGetter(Config::secondaryChance),
                        Codec.floatRange(0.0F, 1.0F).fieldOf("roughness")
                                .forGetter(Config::roughness)
                ).apply(instance, Config::new)
        );
    }
}
