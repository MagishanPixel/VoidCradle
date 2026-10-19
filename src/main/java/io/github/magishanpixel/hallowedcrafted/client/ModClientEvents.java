package io.github.magishanpixel.hallowedcrafted.client;

import io.github.magishanpixel.hallowedcrafted.entity.StainedScimitarEntity;
import io.github.magishanpixel.hallowedcrafted.init.ModMobEffects;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.github.magishanpixel.hallowedcrafted.networking.C2S.StainedScimitarPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = MGNConstants.MOD_ID, value = Dist.CLIENT)
public class ModClientEvents {
    private static void emptySwing(Player plr) {
        if (plr.hasEffect(ModMobEffects.STAINED_SCIMITAR_STACK)) {
            PacketDistributor.sendToServer(new StainedScimitarPacket());
        }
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
