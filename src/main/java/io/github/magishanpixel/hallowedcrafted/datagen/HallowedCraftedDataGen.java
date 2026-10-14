package io.github.magishanpixel.hallowedcrafted.datagen;

import io.github.magishanpixel.hallowedcrafted.datagen.gens.*;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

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
    }
}
