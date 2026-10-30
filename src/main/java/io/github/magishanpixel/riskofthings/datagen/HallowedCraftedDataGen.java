package io.github.magishanpixel.riskofthings.datagen;

import io.github.magishanpixel.riskofthings.datagen.gens.*;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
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

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class HallowedCraftedDataGen {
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
                List.of(new LootTableProvider.SubProviderEntry(v -> new ModLootableProvider(), LootContextParamSets.EMPTY)),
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
                    context.register(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED, new DamageType(
                            MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED.location().getNamespace(),
                            0.1f,
                            DamageEffects.HURT
                    ));
                    context.register(MGNConstants.DamageTypes.STAINED_SCIMITAR, new DamageType(
                            MGNConstants.DamageTypes.STAINED_SCIMITAR.location().getNamespace(),
                            0.5f,
                            DamageEffects.HURT
                    ));
                    context.register(MGNConstants.DamageTypes.BLIGHT, new DamageType(
                            MGNConstants.DamageTypes.BLIGHT.location().getNamespace(),
                            0.1f,
                            DamageEffects.HURT
                    ));
                    context.register(MGNConstants.DamageTypes.NIGHTMARE_DEMON_EXPLODE, new DamageType(
                            MGNConstants.DamageTypes.NIGHTMARE_DEMON_EXPLODE.location().getNamespace(),
                            1f,
                            DamageEffects.HURT
                    ));
                }), Set.of(MGNConstants.MOD_ID))
        );
    }
}
