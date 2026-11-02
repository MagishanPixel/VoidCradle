package io.github.magishanpixel.void_cradle.client;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = MGNConstants.MOD_ID, value = Dist.CLIENT)
public class ModClientEvents {
    private static void emptySwing(Player plr) {

    }

    @SubscribeEvent
    public static void onEmptySwing(PlayerInteractEvent.LeftClickEmpty event) {
        Player plr = event.getEntity();
        emptySwing(plr);
    }

    @SubscribeEvent
    public static void onHitSwing(AttackEntityEvent event) {
        Player plr = event.getEntity();

        if (plr.level().isClientSide()) {
            emptySwing(plr);
        }


    }
}
