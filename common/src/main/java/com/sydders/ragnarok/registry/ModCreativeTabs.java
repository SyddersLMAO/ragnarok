package com.sydders.ragnarok.registry;

import com.sydders.ragnarok.Ragnarok;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Ragnarok.MODID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> RAGNAROK_TAB =
            TABS.register("ragnarok", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("itemGroup.ragnarok"),
                            () -> new ItemStack(Items.AMETHYST_SHARD)
                    )
            );

    private ModCreativeTabs() {
    }

    public static void init() {
        TABS.register();
    }
}