package com.sydders.ragnarok.registry;

import com.sydders.ragnarok.Ragnarok;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

import static com.sydders.ragnarok.registry.ModCreativeTabs.RAGNAROK_TAB;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Ragnarok.MODID, Registries.ITEM);

    public static final RegistrySupplier<Item> RAW_VANADRITE = registerItem("raw_vanadrite", Item::new);
    public static final RegistrySupplier<Item> VANADRITE_INGOT = registerItem("vanadrite_ingot", Item::new);
    public static final RegistrySupplier<Item> VANADRITE_UPGRADE_SMITHING_TEMPLATE = registerItem("vanadrite_upgrade_smithing_template", Item::new);

    public static final RegistrySupplier<Item> VANADRITE_SWORD = registerItem("vanadrite_sword", properties ->
                    new Item(properties.sword(ModToolMaterials.VANADRITE, 3.0F, -2.4F)));
    public static final RegistrySupplier<Item> VANADRITE_AXE = registerItem("vanadrite_axe", properties ->
                    new AxeItem(ModToolMaterials.VANADRITE, 5.0F, -3.0F, properties));
    public static final RegistrySupplier<Item> VANADRITE_SHOVEL = registerItem("vanadrite_shovel", properties ->
                    new ShovelItem(ModToolMaterials.VANADRITE, 1.5F, -3.0F, properties));
    public static final RegistrySupplier<Item> VANADRITE_HOE = registerItem("vanadrite_hoe", properties ->
                    new HoeItem(ModToolMaterials.VANADRITE, -3.0F, 0.0F, properties));
    public static final RegistrySupplier<Item> VANADRITE_PICKAXE = registerItem("vanadrite_pickaxe", properties ->
            new Item(ModToolMaterials.VANADRITE.applyToolProperties(
                    properties,
                    BlockTags.MINEABLE_WITH_PICKAXE,
                    1.0F,
                    -2.8F,
                    0.0F
            )));

    public static final RegistrySupplier<Item> VANADRITE_HELMET = registerItem("vanadrite_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.VANADRITE, ArmorType.HELMET)
                            .durability(ArmorType.HELMET.getDurability(ModArmorMaterials.BASE_DURABILITY))));
    public static final RegistrySupplier<Item> VANADRITE_CHESTPLATE = registerItem("vanadrite_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.VANADRITE, ArmorType.CHESTPLATE)
                            .durability(ArmorType.CHESTPLATE.getDurability(ModArmorMaterials.BASE_DURABILITY))));
    public static final RegistrySupplier<Item> VANADRITE_LEGGINGS = registerItem("vanadrite_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.VANADRITE, ArmorType.LEGGINGS)
                            .durability(ArmorType.LEGGINGS.getDurability(ModArmorMaterials.BASE_DURABILITY))));
    public static final RegistrySupplier<Item> VANADRITE_BOOTS = registerItem("vanadrite_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.VANADRITE, ArmorType.BOOTS)
                            .durability(ArmorType.BOOTS.getDurability(ModArmorMaterials.BASE_DURABILITY))));

    private static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(Ragnarok.MODID, name)
        );
    }

    public static RegistrySupplier<Item> registerItem(
            String name,
            Function<Item.Properties, Item> factory
    ) {
        return ITEMS.register(name, () ->
                factory.apply(
                        new Item.Properties()
                                .setId(itemKey(name))
                                .arch$tab(RAGNAROK_TAB)
                )
        );
    }

    public static RegistrySupplier<Item> blockItem(
            String name,
            RegistrySupplier<? extends Block> block
    ) {
        return registerItem(name, properties ->
                new net.minecraft.world.item.BlockItem(block.get(), properties)
        );
    }

    public static void init() {
        ITEMS.register();
    }
}