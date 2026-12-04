package io.github.magishanpixel.void_cradle.networking.S2C;

import io.github.magishanpixel.void_cradle.client.renderer.BubbleShieldOverlay;
import io.github.magishanpixel.void_cradle.client.renderer.EncrustedKeyScreen;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record BubbleShieldBreakPacket() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<BubbleShieldBreakPacket> TYPE = new CustomPacketPayload.Type<>(MGNConstants.newId("bubble_shield_break_packet"));

    public static final StreamCodec<RegistryFriendlyByteBuf, BubbleShieldBreakPacket> STREAM_CODEC = StreamCodec.unit(new BubbleShieldBreakPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(final BubbleShieldBreakPacket data, final IPayloadContext context) {
        BubbleShieldOverlay.trig();
    }
}
