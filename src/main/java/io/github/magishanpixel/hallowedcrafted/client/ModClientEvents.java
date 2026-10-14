package io.github.magishanpixel.hallowedcrafted.client;

import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = MGNConstants.MOD_ID, value = Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    public static void OnClick(PlayerInteractEvent.LeftClickEmpty event) {

    }
}
