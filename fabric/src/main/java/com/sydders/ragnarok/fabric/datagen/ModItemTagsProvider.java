package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModBlocks;
import com.sydders.ragnarok.registry.ModItems;
import com.sydders.ragnarok.registry.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ItemTags.STONE_CRAFTING_MATERIALS).add(ModBlocks.COBBLED_DACITE.get().asItem());
        valueLookupBuilder(ItemTags.STONE_TOOL_MATERIALS).add(ModBlocks.COBBLED_DACITE.get().asItem());

        valueLookupBuilder(ItemTags.SWORDS).add(ModItems.VANADRITE_SWORD.get());
        valueLookupBuilder(ItemTags.AXES).add(ModItems.VANADRITE_AXE.get());
        valueLookupBuilder(ItemTags.PICKAXES).add(ModItems.VANADRITE_PICKAXE.get());
        valueLookupBuilder(ItemTags.SHOVELS).add(ModItems.VANADRITE_SHOVEL.get());
        valueLookupBuilder(ItemTags.HOES).add(ModItems.VANADRITE_HOE.get());

        valueLookupBuilder(ItemTags.HEAD_ARMOR).add(ModItems.VANADRITE_HELMET.get());
        valueLookupBuilder(ItemTags.CHEST_ARMOR).add(ModItems.VANADRITE_CHESTPLATE.get());
        valueLookupBuilder(ItemTags.LEG_ARMOR).add(ModItems.VANADRITE_LEGGINGS.get());
        valueLookupBuilder(ItemTags.FOOT_ARMOR).add(ModItems.VANADRITE_BOOTS.get());

        valueLookupBuilder(ModTags.Items.VIRID_LOGS)
                .add(ModBlocks.VIRID_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_VIRID_LOG.get().asItem())
                .add(ModBlocks.VIRID_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_VIRID_WOOD.get().asItem());

        valueLookupBuilder(ItemTags.LOGS_THAT_BURN)
                .addTag(ModTags.Items.VIRID_LOGS);

        valueLookupBuilder(ItemTags.PLANKS)
                .add(ModBlocks.VIRID_PLANKS.get().asItem());

        valueLookupBuilder(ItemTags.LEAVES)
                .add(ModBlocks.VIRID_LEAVES.get().asItem());
    }
}
