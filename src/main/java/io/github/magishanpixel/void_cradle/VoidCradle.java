package io.github.magishanpixel.void_cradle;

import io.github.magishanpixel.void_cradle.config.VoidItemValuesConfig;
import io.github.magishanpixel.void_cradle.init.*;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;

import io.github.magishanpixel.void_cradle.worldgen.ModFeatures;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;

import java.nio.file.Path;

@Mod(MGNConstants.MOD_ID)
public class VoidCradle {
    public VoidCradle(IEventBus bus, ModContainer modContainer) {
        ModItems.init(bus);
        ModAttachmentTypes.init(bus);
        ModDataComponents.init(bus);
        ModMobEffects.init(bus);
        ModEntities.init(bus);
        ModParticles.init(bus);
        ModSoundEvents.init(bus);
        ModBlocks.init(bus);
        ModBlockEntities.init(bus);
        ModCustomRecipes.init(bus);
        ModFeatures.init(bus);

        VoidItemValuesConfig.init();

        modContainer.registerConfig(ModConfig.Type.SERVER, VoidItemValuesConfig.SPEC, "void_cradle-item_values.toml");


    }
}
