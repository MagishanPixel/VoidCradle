package io.github.magishanpixel.void_cradle.worldgen;

import io.github.magishanpixel.void_cradle.init.ModBlocks;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.*;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;

import java.util.List;

public class ModWorldgenBootstraps {

    // PLACED FEATURE
    public static void bootstrapPlaced(BootstrapContext<PlacedFeature> context) {
        context.register(MGNConstants.VoidCradleFeature.PLACED_FEATURE, new PlacedFeature(
                context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(MGNConstants.VoidCradleFeature.CONFIGURED_FEATURE),
                    List.of(RarityFilter.onAverageOnceEvery(600), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome(),
                            BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                                    BlockPredicate.anyOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.replaceable()),
                                    BlockPredicate.wouldSurvive(ModBlocks.VOID_CRADLE.get().defaultBlockState(), BlockPos.ZERO)
                            )), InSquarePlacement.spread())
                )
        );
        context.register(MGNConstants.VoidCradleFeature.SINGLE_PLACED_FEATURE, new PlacedFeature(
                        context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(MGNConstants.VoidCradleFeature.SINGLE_CONFIGURED_FEATURE),
                        List.of(RarityFilter.onAverageOnceEvery(550), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome(),
                                BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                                        BlockPredicate.anyOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.replaceable()),
                                        BlockPredicate.wouldSurvive(ModBlocks.VOID_CRADLE.get().defaultBlockState(), BlockPos.ZERO)
                                )), InSquarePlacement.spread())
                )
        );
    }

    // CONFIGURED FEATURE
    public static void bootstrapConfig(BootstrapContext<ConfiguredFeature<?,?>> context) {
        context.register(MGNConstants.VoidCradleFeature.CONFIGURED_FEATURE, new ConfiguredFeature<>(ModFeatures.VOID_CRADLE.get(),new NoneFeatureConfiguration()));
        context.register(MGNConstants.VoidCradleFeature.SINGLE_CONFIGURED_FEATURE, new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.VOID_CRADLE.get()))));
    }

    public static void bootstrapBiome(BootstrapContext<BiomeModifier> context) {
        var biomes = context.lookup(Registries.BIOME);
        var placeds = context.lookup(Registries.PLACED_FEATURE);

        context.register(MGNConstants.VoidCradleFeature.BIOME_MODIFIER_OVERWORLD,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                        HolderSet.direct(
                                placeds.getOrThrow(MGNConstants.VoidCradleFeature.PLACED_FEATURE),
                                placeds.getOrThrow(MGNConstants.VoidCradleFeature.SINGLE_PLACED_FEATURE)
                        ),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );

        context.register(MGNConstants.VoidCradleFeature.BIOME_MODIFIER_END,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        biomes.getOrThrow(BiomeTags.IS_END),
                        HolderSet.direct(
                                placeds.getOrThrow(MGNConstants.VoidCradleFeature.PLACED_FEATURE),
                                placeds.getOrThrow(MGNConstants.VoidCradleFeature.SINGLE_PLACED_FEATURE)
                        ),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );
    }
}
