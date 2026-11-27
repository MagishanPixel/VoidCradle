package io.github.magishanpixel.void_cradle.worldgen;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, MGNConstants.MOD_ID);

    public static final Supplier<Feature<NoneFeatureConfiguration>> VOID_CRADLE = FEATURES.register("void_cradle", v -> new VoidCradleFeature(NoneFeatureConfiguration.CODEC));

    public static void init(IEventBus bus) {
        FEATURES.register(bus);
    }
}
