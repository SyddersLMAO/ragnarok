package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModArmorMaterials;
import com.sydders.ragnarok.registry.ModBlocks;
import com.sydders.ragnarok.registry.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public final class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.family(ModBlocks.DACITE.get())
                .stairs(ModBlocks.DACITE_STAIRS.get())
                .slab(ModBlocks.DACITE_SLAB.get())
                .wall(ModBlocks.DACITE_WALL.get());

        generator.family(ModBlocks.COBBLED_DACITE.get())
                .stairs(ModBlocks.COBBLED_DACITE_STAIRS.get())
                .slab(ModBlocks.COBBLED_DACITE_SLAB.get())
                .wall(ModBlocks.COBBLED_DACITE_WALL.get());

        generator.createTrivialCube(ModBlocks.VANADRITE_ORE.get());

        generator.woodProvider(ModBlocks.VIRID_LOG.get()).log(ModBlocks.VIRID_LOG.get()).wood(ModBlocks.VIRID_WOOD.get());
        generator.woodProvider(ModBlocks.STRIPPED_VIRID_LOG.get()).log(ModBlocks.STRIPPED_VIRID_LOG.get()).wood(ModBlocks.STRIPPED_VIRID_WOOD.get());

        generator.createTrivialCube(ModBlocks.VIRID_PLANKS.get());
        generator.createTrivialBlock(ModBlocks.VIRID_LEAVES.get(), TexturedModel.LEAVES);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(ModItems.RAW_VANADRITE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.VANADRITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.VANADRITE_UPGRADE_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.VANADRITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.VANADRITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.VANADRITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.VANADRITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.VANADRITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        generator.generateTrimmableItem(ModItems.VANADRITE_HELMET.get(), ModArmorMaterials.VANADRITE_ARMOR_KEY,
                ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        generator.generateTrimmableItem(ModItems.VANADRITE_CHESTPLATE.get(), ModArmorMaterials.VANADRITE_ARMOR_KEY,
                ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        generator.generateTrimmableItem(ModItems.VANADRITE_LEGGINGS.get(), ModArmorMaterials.VANADRITE_ARMOR_KEY,
                ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        generator.generateTrimmableItem(ModItems.VANADRITE_BOOTS.get(), ModArmorMaterials.VANADRITE_ARMOR_KEY,
                ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
    }
}