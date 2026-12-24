package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModBlocks;
import com.sydders.ragnarok.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.entries.LootItem;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        add(ModBlocks.DACITE.get(), this.createSilkTouchDispatchTable(ModBlocks.DACITE.get(),
                this.applyExplosionDecay(ModBlocks.DACITE.get(), LootItem.lootTableItem(ModBlocks.COBBLED_DACITE.get()))));
        dropSelf(ModBlocks.DACITE_STAIRS.get());
        dropSelf(ModBlocks.DACITE_WALL.get());
        add(ModBlocks.DACITE_SLAB.get(), this::createSlabItemTable);

        dropSelf(ModBlocks.COBBLED_DACITE.get());
        dropSelf(ModBlocks.COBBLED_DACITE_STAIRS.get());
        dropSelf(ModBlocks.COBBLED_DACITE_WALL.get());
        add(ModBlocks.COBBLED_DACITE_SLAB.get(), this::createSlabItemTable);

        add(ModBlocks.VANADRITE_ORE.get(), this.createSilkTouchDispatchTable(ModBlocks.VANADRITE_ORE.get(),
                this.applyExplosionDecay(ModBlocks.VANADRITE_ORE.get(), LootItem.lootTableItem(ModItems.RAW_VANADRITE.get()))));

        dropSelf(ModBlocks.VIRID_LOG.get());
        dropSelf(ModBlocks.STRIPPED_VIRID_LOG.get());
        dropSelf(ModBlocks.VIRID_WOOD.get());
        dropSelf(ModBlocks.STRIPPED_VIRID_WOOD.get());
        dropSelf(ModBlocks.VIRID_PLANKS.get());
        add(ModBlocks.VIRID_LEAVES.get(), block -> createLeavesDrops(block, ModBlocks.VIRID_LEAVES.get(), NORMAL_LEAVES_SAPLING_CHANCES));
    }
}
