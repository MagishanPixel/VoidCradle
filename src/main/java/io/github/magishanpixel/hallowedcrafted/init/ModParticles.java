package io.github.magishanpixel.hallowedcrafted.init;

import com.mojang.serialization.MapCodec;
import io.github.magishanpixel.hallowedcrafted.client.particle.particletype.TargetedParticleType;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, MGNConstants.MOD_ID);

    public static final Supplier<SimpleParticleType> BLIGHT_SPORE = PARTICLE_TYPES.register("blight_spore", () -> new SimpleParticleType(true));
    public static final Supplier<ParticleType<TargetedParticleType>> SOUL_BRAND = register("soul_brand", false, TargetedParticleType::codec, TargetedParticleType::streamCodec);
    public static final Supplier<SimpleParticleType> NIGHTMARE_DEMON_EXPLODE = simple("nightmare_demon_explode", false);

    private static Supplier<SimpleParticleType> simple(String name, boolean limit) {
        return PARTICLE_TYPES.register(name, () -> new SimpleParticleType(limit));
    }

    private static <T extends ParticleOptions> Supplier<ParticleType<T>> register(String name, boolean limit, final Function<ParticleType<T>, MapCodec<T>> codecGetter, final Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodecGetter) {
        return PARTICLE_TYPES.register(name, () -> new ParticleType<T>(limit) {
            @Override
            public MapCodec<T> codec() {
                return codecGetter.apply(this);
            }

            @Override
            public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
                return streamCodecGetter.apply(this);
            }
        });
    }

    public static void init(IEventBus bus) {
        PARTICLE_TYPES.register(bus);
    }
}
