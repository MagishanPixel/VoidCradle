package io.github.magishanpixel.void_cradle.init;

import com.mojang.serialization.MapCodec;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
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

    public static final Supplier<SimpleParticleType> PLASMA_BULLET_TRAIL = simple("plasma_bullet_trial", true);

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
