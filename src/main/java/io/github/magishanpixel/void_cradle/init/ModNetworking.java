package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.networking.C2S.VoidCradleOpenPacket;
import io.github.magishanpixel.void_cradle.networking.S2C.BubbleShieldBreakPacket;
import io.github.magishanpixel.void_cradle.networking.S2C.VoidCradleMenuPacket;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class ModNetworking {

    @SubscribeEvent
    public static void regNetwork(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playToClient(VoidCradleMenuPacket.TYPE, VoidCradleMenuPacket.STREAM_CODEC, VoidCradleMenuPacket::handle);
        registrar.playToServer(VoidCradleOpenPacket.TYPE, VoidCradleOpenPacket.STREAM_CODEC, VoidCradleOpenPacket::handle);
        registrar.playToClient(BubbleShieldBreakPacket.TYPE, BubbleShieldBreakPacket.STREAM_CODEC, BubbleShieldBreakPacket::handle);
    }
}
