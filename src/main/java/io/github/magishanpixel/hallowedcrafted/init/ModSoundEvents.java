package io.github.magishanpixel.hallowedcrafted.init;

import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, MGNConstants.MOD_ID);

    public static final Supplier<SoundEvent> SOUL_BRANDED = of("soul_branded");
    public static final Supplier<SoundEvent> NIGHTMARE_DEMON_EXPLODE = of("nightmare_demon_explode");

    private static Supplier<SoundEvent> of(String name) {
        return SOUNDS.register(name, SoundEvent::createVariableRangeEvent);
    }

    public static void init(IEventBus bus) {
        SOUNDS.register(bus);
    }
}
