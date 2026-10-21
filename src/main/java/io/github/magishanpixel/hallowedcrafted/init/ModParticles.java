package io.github.magishanpixel.hallowedcrafted.init;

import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, MGNConstants.MOD_ID);

    public static final Supplier<SimpleParticleType> BLIGHT_SPORE = PARTICLE_TYPES.register("blight_spore", () -> new SimpleParticleType(true));

    public static void init(IEventBus bus) {
        PARTICLE_TYPES.register(bus);
    }
}
