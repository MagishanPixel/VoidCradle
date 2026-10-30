package io.github.magishanpixel.riskofthings;

import io.github.magishanpixel.riskofthings.init.*;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(MGNConstants.MOD_ID)
public class RIskOfThings {
    public RIskOfThings(IEventBus bus, ModContainer modContainer) {
        ModItems.init(bus);
        ModAttachmentTypes.init(bus);
        ModDataComponents.init(bus);
        ModMobEffects.init(bus);
        ModEntities.init(bus);
        ModParticles.init(bus);
        ModSoundEvents.init(bus);
        ModBlocks.init(bus);
        ModBlockEntities.init(bus);
    }
}
