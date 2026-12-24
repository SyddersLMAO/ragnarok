package com.sydders.ragnarok.registry;

import com.sydders.ragnarok.Ragnarok;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(Ragnarok.MODID, Registries.BLOCK);

    public static final RegistrySupplier<Block> DACITE = registerBlock("dacite",
            properties -> new Block(properties.strength(1.5f, 6.0f)
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> DACITE_STAIRS = registerBlock("dacite_stairs",
            properties -> new StairBlock(ModBlocks.DACITE.get().defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> DACITE_SLAB = registerBlock("dacite_slab",
            properties -> new SlabBlock(properties.strength(3f).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> DACITE_WALL = registerBlock("dacite_wall",
            properties -> new WallBlock(properties.strength(3f).requiresCorrectToolForDrops()));


    public static final RegistrySupplier<Block> COBBLED_DACITE = registerBlock("cobbled_dacite",
            properties -> new Block(properties.strength(1.5f, 6.0f)
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> COBBLED_DACITE_STAIRS = registerBlock("cobbled_dacite_stairs",
            properties -> new StairBlock(ModBlocks.DACITE.get().defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> COBBLED_DACITE_SLAB = registerBlock("cobbled_dacite_slab",
            properties -> new SlabBlock(properties.strength(3f).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> COBBLED_DACITE_WALL = registerBlock("cobbled_dacite_wall",
            properties -> new WallBlock(properties.strength(3f).requiresCorrectToolForDrops()));


    public static final RegistrySupplier<Block> VANADRITE_ORE = registerBlock("vanadrite_ore",
            properties -> new Block(properties.strength(1.5f, 6.0f).requiresCorrectToolForDrops()));


    public static final RegistrySupplier<Block> VIRID_LOG = registerBlock("virid_log",
            properties -> ModFlammableBlocks.createLog(properties.strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava(), 5, 5));
    public static final RegistrySupplier<Block> VIRID_WOOD = registerBlock("virid_wood",
            properties -> ModFlammableBlocks.createLog(properties.strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava(), 5, 5));
    public static final RegistrySupplier<Block> STRIPPED_VIRID_LOG = registerBlock("stripped_virid_log",
            properties -> ModFlammableBlocks.createLog(properties.strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava(), 5, 5));
    public static final RegistrySupplier<Block> STRIPPED_VIRID_WOOD = registerBlock("stripped_virid_wood",
            properties -> ModFlammableBlocks.createLog(properties.strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava(), 5, 5));
    public static final RegistrySupplier<Block> VIRID_PLANKS = registerBlock("virid_planks",
            properties -> ModFlammableBlocks.createBlock(properties.strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava(), 5, 20));
    public static final RegistrySupplier<Block> VIRID_LEAVES = registerBlock("virid_leaves",
            properties -> ModFlammableBlocks.createLeaves(0.01f, ParticleTypes.CHERRY_LEAVES,
                    properties.strength(0.2F).randomTicks().sound(SoundType.CHERRY_LEAVES).noOcclusion()
                            .isSuffocating((state, level, pos) -> false)
                            .isViewBlocking((state, level, pos) -> false)
                            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor((state, level, pos) -> false),
                    30, 60));

    public static RegistrySupplier<Block> registerBlock(
            String name,
            Function<BlockBehaviour.Properties, Block> factory
    ) {
        ResourceKey<Block> key = ResourceKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(Ragnarok.MODID, name)
        );

        RegistrySupplier<Block> block = BLOCKS.register(name, () ->
                factory.apply(
                        BlockBehaviour.Properties.of().setId(key)
                )
        );

        ModItems.blockItem(name, block);

        return block;
    }

    public static RegistrySupplier<Block> registerBlock(
            String name,
            boolean hasItem,
            Function<BlockBehaviour.Properties, Block> factory
    ) {
        ResourceKey<Block> key = ResourceKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(Ragnarok.MODID, name)
        );

        RegistrySupplier<Block> block = BLOCKS.register(name, () ->
                factory.apply(
                        BlockBehaviour.Properties.of().setId(key)
                )
        );

        if (hasItem) {
            ModItems.blockItem(name, block);
        }

        return block;
    }

    public static void init() {
        BLOCKS.register();
        ModFlammableBlocks.register(VIRID_LOG, 5, 5);
        ModFlammableBlocks.register(VIRID_WOOD, 5, 5);
        ModFlammableBlocks.register(STRIPPED_VIRID_LOG, 5, 5);
        ModFlammableBlocks.register(STRIPPED_VIRID_WOOD, 5, 5);
        ModFlammableBlocks.register(VIRID_PLANKS, 5, 20);
        ModFlammableBlocks.register(VIRID_LEAVES, 30, 60);
        ModFlammableBlocks.apply();

        ModStrippableLogs.register(VIRID_LOG, STRIPPED_VIRID_LOG);
        ModStrippableLogs.register(VIRID_WOOD, STRIPPED_VIRID_WOOD);
        ModStrippableLogs.apply();
    }
}
