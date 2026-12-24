package com.sydders.ragnarok.registry;

import com.sydders.ragnarok.Ragnarok;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> BASE_STONE_VANAHEIM = createTag("base_stone_vanaheim");
        public static final TagKey<Block> INCORRECT_FOR_VANADRITE_TOOL = createTag("incorrect_for_vanadrite_tool");

        public static final TagKey<Block> VIRID_LOGS = createTag("virid_logs");


        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Ragnarok.MODID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> VANADRITE_TOOLS_MATERIALS = createTag("vanadrite_tool_materials");
        public static final TagKey<Item> REPAIRS_VANADRITE_ARMOR = createTag("repairs_vanadrite_armor");

        public static final TagKey<Item> VIRID_LOGS = createTag("virid_logs");

        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Ragnarok.MODID, name));
        }
    }
}
