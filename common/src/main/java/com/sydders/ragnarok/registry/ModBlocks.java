package com.sydders.ragnarok.registry;

import com.sydders.ragnarok.Ragnarok;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(Ragnarok.MODID, Registries.BLOCK);

    private ModBlocks() {}

    public static final RegistrySupplier<Block> DACITE = registerBlock("dacite",
            properties -> new Block(properties.strength(1.5f, 6.0f)
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> DACITE_STAIRS = registerBlock("dacite_stairs",
            properties -> new StairBlock(ModBlocks.DACITE.get().defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));

    public static final RegistrySupplier<Block> DACITE_SLAB = registerBlock("dacite_slab",
            properties -> new SlabBlock(properties.strength(3f).requiresCorrectToolForDrops()));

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
    }
}