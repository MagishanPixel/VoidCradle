package io.github.magishanpixel.void_cradle.datagen;

import io.github.magishanpixel.void_cradle.datagen.gens.*;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.worldgen.ModWorldgenBootstraps;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class VoidCradleDataGen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        generator.addProvider(event.includeClient(), new ModTranslateProvider(output));
        generator.addProvider(event.includeServer(), new ModBlockTagProvider(output, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), new ModItemTagProvider(output, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeClient(), new ModParticleDescProvider(output, existingFileHelper));
        generator.addProvider(event.includeServer(), new ModCurioProvider(output, existingFileHelper, lookupProvider));
        generator.addProvider(event.includeClient(), new ModSoundsProvider(output, existingFileHelper));
        generator.addProvider(event.includeServer(), new LootTableProvider(
                output,
                Set.of(),
                List.of(
                        new LootTableProvider.SubProviderEntry(v -> new ModLootableProvider(), LootContextParamSets.EMPTY),
                        new LootTableProvider.SubProviderEntry(ModBlockLootable::new, LootContextParamSets.BLOCK)
                ),
                lookupProvider
                )
        );


        if (event.includeServer()) {
            damageType(event);
        }

        generator.addProvider(event.includeServer(), new ModDamageTypeTagProvider(output, lookupProvider, existingFileHelper));
    }

    private static void damageType(GatherDataEvent event) {
        event.getGenerator().addProvider(
                true,
                new DatapackBuiltinEntriesProvider(event.getGenerator().getPackOutput(), event.getLookupProvider(),  new RegistrySetBuilder().add(Registries.DAMAGE_TYPE, context -> {
                    context.register(MGNConstants.DamageTypes.VOID_STRIKE, new DamageType(
                            MGNConstants.DamageTypes.VOID_STRIKE.location().getNamespace(),
                            0f,
                            DamageEffects.HURT
                    ));

                    context.register(MGNConstants.DamageTypes.COLLAPSE, new DamageType(
                            MGNConstants.DamageTypes.COLLAPSE.location().getNamespace(),
                            0.1f,
                            DamageEffects.HURT
                    ));

                            context.register(MGNConstants.DamageTypes.PLASMA_BULLET, new DamageType(
                                    MGNConstants.DamageTypes.PLASMA_BULLET.location().getNamespace(),
                                    0.1f,
                                    DamageEffects.HURT
                            ));
                })
                        .add(Registries.CONFIGURED_FEATURE, ModWorldgenBootstraps::bootstrapConfig)
                        .add(Registries.PLACED_FEATURE, ModWorldgenBootstraps::bootstrapPlaced)
                        .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModWorldgenBootstraps::bootstrapBiome)
                        , Set.of(MGNConstants.MOD_ID))
        );
    }
}
