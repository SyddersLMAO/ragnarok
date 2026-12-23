package com.sydders.ragnarok.fabric;

import com.sydders.ragnarok.Ragnarok;
import net.fabricmc.api.ModInitializer;

public final class RagnarokFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Ragnarok.init();
    }
}