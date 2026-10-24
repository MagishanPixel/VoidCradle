package io.github.magishanpixel.riskofthings.init;

import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import io.github.magishanpixel.riskofthings.networking.C2S.StainedScimitarPacket;
import io.github.magishanpixel.riskofthings.networking.S2C.BlightSporeParticlePacket;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class ModNetworking {

    @SubscribeEvent
    public static void regNetwork(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(StainedScimitarPacket.TYPE, StainedScimitarPacket.STREAM_CODEC, StainedScimitarPacket::handle);
        registrar.playToClient(BlightSporeParticlePacket.TYPE, BlightSporeParticlePacket.STREAM_CODEC, BlightSporeParticlePacket::handle);
    }
}
