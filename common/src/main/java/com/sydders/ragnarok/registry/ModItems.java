package com.sydders.ragnarok.registry;

import com.sydders.ragnarok.Ragnarok;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Ragnarok.MODID, Registries.ITEM);

    private ModItems() {
    }

    private static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(Ragnarok.MODID, name)
        );
    }

    public static RegistrySupplier<Item> blockItem(
            String name,
            RegistrySupplier<? extends Block> block
    ) {
        return ITEMS.register(name, () ->
                new BlockItem(
                        block.get(),
                        new Item.Properties()
                                .setId(itemKey(name))
                                .arch$tab(ModCreativeTabs.RAGNAROK_TAB)
                )
        );
    }

    public static void init() {
        ITEMS.register();
    }
}