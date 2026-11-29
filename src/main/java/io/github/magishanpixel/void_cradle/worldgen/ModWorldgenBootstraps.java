package io.github.magishanpixel.void_cradle.worldgen;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;

import java.util.List;

public class ModWorldgenBootstraps {

    // PLACED FEATURE
    public static void bootstrapPlaced(BootstrapContext<PlacedFeature> context) {
        context.register(MGNConstants.VoidCradleFeature.PLACED_FEATURE, new PlacedFeature(
                context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(MGNConstants.VoidCradleFeature.CONFIGURED_FEATURE),
                    List.of(RarityFilter.onAverageOnceEvery(650), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome(), InSquarePlacement.spread())
                )
        );
    }

    // CONFIGURED FEATURE
    public static void bootstrapConfig(BootstrapContext<ConfiguredFeature<?,?>> context) {
        context.register(MGNConstants.VoidCradleFeature.CONFIGURED_FEATURE, new ConfiguredFeature<>(ModFeatures.VOID_CRADLE.get(),new NoneFeatureConfiguration()));
    }

    public static void bootstrapBiome(BootstrapContext<BiomeModifier> context) {
        var biomes = context.lookup(Registries.BIOME);

        context.register(MGNConstants.VoidCradleFeature.BIOME_MODIFIER_OVERWORLD,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                        HolderSet.direct(context.lookup(Registries.PLACED_FEATURE).getOrThrow(MGNConstants.VoidCradleFeature.PLACED_FEATURE)),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );

        context.register(MGNConstants.VoidCradleFeature.BIOME_MODIFIER_END,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        biomes.getOrThrow(BiomeTags.IS_END),
                        HolderSet.direct(context.lookup(Registries.PLACED_FEATURE).getOrThrow(MGNConstants.VoidCradleFeature.PLACED_FEATURE)),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );
    }
}
