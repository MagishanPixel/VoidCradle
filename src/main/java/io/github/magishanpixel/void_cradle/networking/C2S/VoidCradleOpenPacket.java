package io.github.magishanpixel.void_cradle.networking.C2S;

import io.github.magishanpixel.void_cradle.block.entity.VoidCradleBlockEntity;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.List;

public record VoidCradleOpenPacket(BlockPos pos, int num) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<VoidCradleOpenPacket> TYPE = new CustomPacketPayload.Type<>(MGNConstants.newId("void_cradle_open_packet"));

    public static final StreamCodec<RegistryFriendlyByteBuf, VoidCradleOpenPacket> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, VoidCradleOpenPacket::pos,
            ByteBufCodecs.INT, VoidCradleOpenPacket::num,
            VoidCradleOpenPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(final VoidCradleOpenPacket data, final IPayloadContext context) {
        Player plr = context.player();
        Level level = plr.level();
        BlockEntity blockEntity = level.getBlockEntity(data.pos());

        if (blockEntity != null) {
            if (blockEntity instanceof VoidCradleBlockEntity voidCradle) {
                if (voidCradle.canBePopWithKey()) {
                    ItemStack resStack = ItemStack.EMPTY;

                    if (plr.getItemInHand(InteractionHand.MAIN_HAND).is(ModItems.ENCRUSTED_KEY.get())) {
                        resStack = plr.getItemInHand(InteractionHand.MAIN_HAND);
                    } else if (plr.getItemInHand(InteractionHand.OFF_HAND).is(ModItems.ENCRUSTED_KEY.get())) {
                        resStack = plr.getItemInHand(InteractionHand.OFF_HAND);
                    } else {
                        Inventory inventory = plr.getInventory();
                        for (ItemStack stack : inventory.items) {
                            if (stack.is(ModItems.ENCRUSTED_KEY.get())) {
                                resStack = stack;
                                break;
                            }
                        }
                    }

                    if (!resStack.isEmpty()) {
                        if (!plr.hasInfiniteMaterials()) {
                            resStack.shrink(1);
                        }

                        voidCradle.forceOpen(data.num());
                    }




                }
            }
        }
    }
}
