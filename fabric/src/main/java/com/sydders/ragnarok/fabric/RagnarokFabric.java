package com.sydders.ragnarok.fabric;

import com.sydders.ragnarok.Ragnarok;
import com.sydders.ragnarok.registry.ModFlammableBlocks;
import net.fabricmc.api.ModInitializer;

public final class RagnarokFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Ragnarok.init();
        ModFlammableBlocks.apply();
    }
}