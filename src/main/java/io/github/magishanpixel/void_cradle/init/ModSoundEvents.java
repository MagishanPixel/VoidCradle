package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, MGNConstants.MOD_ID);

    public static final Supplier<SoundEvent> BUBBLE_SHIELD = of("bubble_shield");
    public static final Supplier<SoundEvent> STALK_BALLON_POP = of("stalk_ballon_pop");

    private static Supplier<SoundEvent> of(String name) {
        return SOUNDS.register(name, SoundEvent::createVariableRangeEvent);
    }

    public static void init(IEventBus bus) {
        SOUNDS.register(bus);
    }
}
