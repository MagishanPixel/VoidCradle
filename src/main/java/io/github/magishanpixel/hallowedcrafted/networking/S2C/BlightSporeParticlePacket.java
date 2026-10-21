package io.github.magishanpixel.hallowedcrafted.networking.S2C;

import io.github.magishanpixel.hallowedcrafted.init.ModParticles;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.github.magishanpixel.hallowedcrafted.misc.MGNUtils;
import io.github.magishanpixel.hallowedcrafted.networking.C2S.StainedScimitarPacket;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record BlightSporeParticlePacket(Vec3 pos, double range) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<BlightSporeParticlePacket> TYPE = new CustomPacketPayload.Type<>(MGNConstants.newId("blight_spore_particle_packet"));

    public static final StreamCodec<ByteBuf, BlightSporeParticlePacket> STREAM_CODEC = StreamCodec.composite(
            MGNUtils.VEC_3_STREAM_CODEC, BlightSporeParticlePacket::pos,
            ByteBufCodecs.DOUBLE, BlightSporeParticlePacket::range,
            BlightSporeParticlePacket::new
    );

    public static void handle(final BlightSporeParticlePacket data, final IPayloadContext context) {
        Player plr = context.player();
        Level level = plr.level();

        Vec3 org = data.pos();
        double range = data.range();

        for (double i = 0; i <= 360; i += 7.5d) {
            Vec3 pos = org.add((Math.sin(Math.toRadians(i)) * range), 0, (Math.cos(Math.toRadians(i)) * range));
            level.addParticle(ModParticles.BLIGHT_SPORE.get(), pos.x(), pos.y(), pos.z(), 0, 0, 0);
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
