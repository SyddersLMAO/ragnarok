
package com.sydders.ragnarok.fabric.datagen;

import com.sydders.ragnarok.registry.ModBlocks;
import com.sydders.ragnarok.registry.ModItems;
import com.sydders.ragnarok.registry.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                stairBuilder(ModBlocks.DACITE_STAIRS.get(), Ingredient.of(ModBlocks.DACITE.get()))
                        .unlockedBy("dacite_stairs", has(ModBlocks.DACITE.get()))
                        .group("dacite")
                        .save(output);

                stairBuilder(ModBlocks.COBBLED_DACITE_STAIRS.get(), Ingredient.of(ModBlocks.COBBLED_DACITE.get()))
                        .unlockedBy("cobbled_dacite_stairs", has(ModBlocks.COBBLED_DACITE.get()))
                        .group("cobbled_dacite")
                        .save(output);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DACITE_SLAB.get(), ModBlocks.DACITE.get());
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DACITE_SLAB.get(), ModBlocks.COBBLED_DACITE.get());

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DACITE_WALL.get(), Ingredient.of(ModBlocks.DACITE.get()))
                        .unlockedBy("dacite_walls", has(ModBlocks.DACITE.get())).group("dacite").save(output);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DACITE_WALL.get(), Ingredient.of(ModBlocks.COBBLED_DACITE.get()))
                        .unlockedBy("cobbled_dacite_walls", has(ModBlocks.COBBLED_DACITE.get())).group("cobbled_dacite").save(output);

                oreSmelting(List.of(ModItems.RAW_VANADRITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC,
                        ModItems.VANADRITE_INGOT.get(), 0.7f, 200, "vanadrite");
                oreBlasting(List.of(ModItems.RAW_VANADRITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC,
                        ModItems.VANADRITE_INGOT.get(), 0.7f, 100, "vanadrite");

                smithingUpgrade(Items.DIAMOND_SWORD, ModItems.VANADRITE_SWORD.get(), RecipeCategory.COMBAT, "vanadrite_sword_smithing");
                smithingUpgrade(Items.DIAMOND_PICKAXE, ModItems.VANADRITE_PICKAXE.get(), RecipeCategory.TOOLS, "vanadrite_pickaxe_smithing");
                smithingUpgrade(Items.DIAMOND_AXE, ModItems.VANADRITE_AXE.get(), RecipeCategory.TOOLS, "vanadrite_axe_smithing");
                smithingUpgrade(Items.DIAMOND_SHOVEL, ModItems.VANADRITE_SHOVEL.get(), RecipeCategory.TOOLS, "vanadrite_shovel_smithing");
                smithingUpgrade(Items.DIAMOND_HOE, ModItems.VANADRITE_HOE.get(), RecipeCategory.TOOLS, "vanadrite_hoe_smithing");

                smithingUpgrade(Items.DIAMOND_HELMET, ModItems.VANADRITE_HELMET.get(), RecipeCategory.COMBAT, "vanadrite_helmet_smithing");
                smithingUpgrade(Items.DIAMOND_CHESTPLATE, ModItems.VANADRITE_CHESTPLATE.get(), RecipeCategory.COMBAT, "vanadrite_chestplate_smithing");
                smithingUpgrade(Items.DIAMOND_LEGGINGS, ModItems.VANADRITE_LEGGINGS.get(), RecipeCategory.COMBAT, "vanadrite_leggings_smithing");
                smithingUpgrade(Items.DIAMOND_BOOTS, ModItems.VANADRITE_BOOTS.get(), RecipeCategory.COMBAT, "vanadrite_boots_smithing");

                woodFromLogs(ModBlocks.VIRID_WOOD.get(), ModBlocks.VIRID_LOG.get());
                woodFromLogs(ModBlocks.STRIPPED_VIRID_WOOD.get(), ModBlocks.STRIPPED_VIRID_LOG.get());
                planksFromLog(ModBlocks.VIRID_PLANKS.get(), ModTags.Items.VIRID_LOGS, 4);
            }

            private void smithingUpgrade(Item base, Item result, RecipeCategory category, String name) {
                SmithingTransformRecipeBuilder.smithing(
                                Ingredient.of(ModItems.VANADRITE_UPGRADE_SMITHING_TEMPLATE.get()),
                                Ingredient.of(base),
                                Ingredient.of(ModItems.VANADRITE_INGOT.get()),
                                category,
                                result
                        )
                        .unlocks("has_vanadrite_template", has(ModItems.VANADRITE_UPGRADE_SMITHING_TEMPLATE.get()))
                        .save(output, name);
            }
        };
    }

    @Override
    public String getName() {
        return "Ragnarok Recipes";
    }
}
