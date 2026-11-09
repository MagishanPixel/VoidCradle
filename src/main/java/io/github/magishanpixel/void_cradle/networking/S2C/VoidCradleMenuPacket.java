package io.github.magishanpixel.void_cradle.networking.S2C;

import io.github.magishanpixel.void_cradle.client.renderer.EncrustedKeyScreen;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record VoidCradleMenuPacket(BlockPos pos, ItemStack stack1, ItemStack stack2, ItemStack stack3) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<VoidCradleMenuPacket> TYPE = new CustomPacketPayload.Type<>(MGNConstants.newId("void_cradle_menu_packet"));

    public static final StreamCodec<RegistryFriendlyByteBuf, VoidCradleMenuPacket> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, VoidCradleMenuPacket::pos,
            ItemStack.OPTIONAL_STREAM_CODEC, VoidCradleMenuPacket::stack1,
            ItemStack.OPTIONAL_STREAM_CODEC, VoidCradleMenuPacket::stack2,
            ItemStack.OPTIONAL_STREAM_CODEC, VoidCradleMenuPacket::stack3,
            VoidCradleMenuPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(final VoidCradleMenuPacket data, final IPayloadContext context) {
        Minecraft.getInstance().setScreen(new EncrustedKeyScreen(
                data.pos(),
                data.stack1(),
                data.stack2(),
                data.stack3()
        ));
    }
}
