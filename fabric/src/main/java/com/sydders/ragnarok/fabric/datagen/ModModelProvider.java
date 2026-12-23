package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModBlocks;
import com.sydders.ragnarok.registry.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;

public final class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.family(ModBlocks.DACITE.get())
                .stairs(ModBlocks.DACITE_STAIRS.get())
                .slab(ModBlocks.DACITE_SLAB.get());
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
    }
}