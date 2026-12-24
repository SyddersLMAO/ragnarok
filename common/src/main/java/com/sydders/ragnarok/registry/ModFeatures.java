package com.sydders.ragnarok.registry;

import com.sydders.ragnarok.Ragnarok;
import com.sydders.ragnarok.worldgen.feature.RockFeature;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;

public final class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Ragnarok.MODID, Registries.FEATURE);

    public static final RegistrySupplier<Feature<?>> VIRID_ROCKS =
            FEATURES.register("rock", RockFeature::new);

    private ModFeatures() {}

    public static void init() {
        FEATURES.register();
    }
}
