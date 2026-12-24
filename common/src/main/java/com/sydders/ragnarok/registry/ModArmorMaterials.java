package com.sydders.ragnarok.registry;

import java.util.Map;

import com.sydders.ragnarok.Ragnarok;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class ModArmorMaterials {
    public static final int BASE_DURABILITY = 37;

    public static final ResourceKey<EquipmentAsset> VANADRITE_ARMOR_KEY =
            ResourceKey.create(
                    EquipmentAssets.ROOT_ID,
                    Identifier.fromNamespaceAndPath(Ragnarok.MODID, "vanadrite")
            );

    public static final ArmorMaterial VANADRITE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 8,
                    ArmorType.LEGGINGS, 6,
                    ArmorType.BOOTS, 3
            ),
            15,
            SoundEvents.ARMOR_EQUIP_IRON,
            2.5F,
            0.1F,
            ModTags.Items.REPAIRS_VANADRITE_ARMOR,
            VANADRITE_ARMOR_KEY
    );
}