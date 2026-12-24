package com.sydders.ragnarok;

import com.sydders.ragnarok.registry.ModBlocks;
import com.sydders.ragnarok.registry.ModCreativeTabs;
import com.sydders.ragnarok.registry.ModFeatures;
import com.sydders.ragnarok.registry.ModItems;

import java.util.logging.Logger;

public final class Ragnarok {
    public static final String MODID = "ragnarok";
    public static final Logger LOGGER = Logger.getLogger("Ragnarok");

    private Ragnarok() {}

    public static void init() {
        ModBlocks.init();
        ModItems.init();
        ModCreativeTabs.init();
        ModFeatures.init();

        LOGGER.info("Ragnarok has been initialized");
    }
}
