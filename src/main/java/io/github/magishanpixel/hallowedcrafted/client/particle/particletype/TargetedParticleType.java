package io.github.magishanpixel.hallowedcrafted.client.particle.particletype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class TargetedParticleType implements ParticleOptions {
    private final int targId;
    private final ParticleType<TargetedParticleType> type;

    public TargetedParticleType(ParticleType<TargetedParticleType> type,int entityid) {
        this.targId = entityid;
        this.type = type;
    }

    public int getTargId() {
        return targId;
    }


    public static MapCodec<TargetedParticleType> codec(ParticleType<TargetedParticleType> type) {
        return RecordCodecBuilder.mapCodec(inst -> inst.group(Codec.INT.fieldOf("target_id").forGetter(TargetedParticleType::getTargId)).apply(inst, i -> new TargetedParticleType(type, i)));
    }

    public static StreamCodec<ByteBuf, TargetedParticleType> streamCodec(ParticleType<TargetedParticleType> type) {
            return StreamCodec.composite(
                    ByteBufCodecs.INT, TargetedParticleType::getTargId,
                    i -> new TargetedParticleType(type, i)
            );
    }

    @Override
    public ParticleType<?> getType() {
        return this.type;
    }
}
