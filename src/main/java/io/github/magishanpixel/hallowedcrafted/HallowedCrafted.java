package io.github.magishanpixel.hallowedcrafted;

import io.github.magishanpixel.hallowedcrafted.init.*;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(MGNConstants.MOD_ID)
public class HallowedCrafted {
    public HallowedCrafted(IEventBus bus, ModContainer modContainer) {
        ModItems.init(bus);
        ModAttachmentTypes.init(bus);
        ModDataComponents.init(bus);
        ModMobEffects.init(bus);
        ModEntities.init(bus);
        ModParticles.init(bus);
    }
}
