package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModBlocks;
import com.sydders.ragnarok.registry.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.DACITE.get())
                .add(ModBlocks.DACITE_SLAB.get())
                .add(ModBlocks.DACITE_STAIRS.get())
                .add(ModBlocks.DACITE_WALL.get())
                .add(ModBlocks.COBBLED_DACITE.get())
                .add(ModBlocks.COBBLED_DACITE_SLAB.get())
                .add(ModBlocks.COBBLED_DACITE_STAIRS.get())
                .add(ModBlocks.COBBLED_DACITE_WALL.get())
                .add(ModBlocks.VANADRITE_ORE.get());

        valueLookupBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.VANADRITE_ORE.get());

        valueLookupBuilder(BlockTags.STAIRS)
                .add(ModBlocks.DACITE_STAIRS.get())
                .add(ModBlocks.COBBLED_DACITE_STAIRS.get());

        valueLookupBuilder(BlockTags.SLABS)
                .add(ModBlocks.DACITE_SLAB.get())
                .add(ModBlocks.COBBLED_DACITE_SLAB.get());

        valueLookupBuilder(BlockTags.WALLS)
                .add(ModBlocks.DACITE_WALL.get())
                .add(ModBlocks.COBBLED_DACITE_WALL.get());

        valueLookupBuilder(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .add(ModBlocks.DACITE.get());

        valueLookupBuilder(ModTags.Blocks.BASE_STONE_VANAHEIM)
                .add(ModBlocks.DACITE.get());

        valueLookupBuilder(ModTags.Blocks.VIRID_LOGS)
                .add(ModBlocks.VIRID_LOG.get())
                .add(ModBlocks.STRIPPED_VIRID_LOG.get())
                .add(ModBlocks.VIRID_WOOD.get())
                .add(ModBlocks.STRIPPED_VIRID_WOOD.get());

        valueLookupBuilder(BlockTags.LOGS)
                .addTag(ModTags.Blocks.VIRID_LOGS);

        valueLookupBuilder(BlockTags.PLANKS)
                .add(ModBlocks.VIRID_PLANKS.get());
    }
}
