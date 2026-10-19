package io.github.magishanpixel.hallowedcrafted.networking.C2S;

import io.github.magishanpixel.hallowedcrafted.entity.StainedScimitarEntity;
import io.github.magishanpixel.hallowedcrafted.init.ModMobEffects;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record StainedScimitarPacket() implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<StainedScimitarPacket> TYPE = new CustomPacketPayload.Type<>(MGNConstants.newId("stained_scimitar_packet"));

    public static final StreamCodec<ByteBuf, StainedScimitarPacket> STREAM_CODEC = StreamCodec.unit(new StainedScimitarPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(final StainedScimitarPacket data, final IPayloadContext context) {
        Player plr = context.player();

        if (plr.hasEffect(ModMobEffects.STAINED_SCIMITAR_STACK)) {
            MobEffectInstance effInst = plr.getEffect(ModMobEffects.STAINED_SCIMITAR_STACK);
            int amount = effInst.getAmplifier() + 1;

            Level level = plr.level();

            StainedScimitarEntity scimitarEntity = new StainedScimitarEntity(level, plr);
            scimitarEntity.setAmount(amount);
            scimitarEntity.setPos(plr.getBoundingBox().getCenter());
            level.addFreshEntity(scimitarEntity);

            plr.removeEffect(ModMobEffects.STAINED_SCIMITAR_STACK);
        }
    }

}
