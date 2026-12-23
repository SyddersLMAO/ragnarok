package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModBlocks;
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
                .add(ModBlocks.DACITE_STAIRS.get());

        valueLookupBuilder(BlockTags.STAIRS)
                .add(ModBlocks.DACITE_STAIRS.get());

        valueLookupBuilder(BlockTags.SLABS)
                .add(ModBlocks.DACITE_SLAB.get());
    }
}
