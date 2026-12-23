package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            public void buildRecipes() {
                stairBuilder(ModBlocks.DACITE_STAIRS.get(), Ingredient.of(ModBlocks.DACITE.get()))
                        .unlockedBy("dacite_stairs", has(ModBlocks.DACITE.get()))
                        .group("dacite")
                        .save(output);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DACITE_SLAB.get(), ModBlocks.DACITE.get());
            }
        };
    }

    @Override
    public String getName() {
        return "Ragnarok Recipes";
    }
}
