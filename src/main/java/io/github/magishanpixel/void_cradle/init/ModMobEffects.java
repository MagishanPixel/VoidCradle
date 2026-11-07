package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.mobeffect.EmptyMobEffect;
import io.github.magishanpixel.void_cradle.mobeffect.WeepingFungusMobEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, MGNConstants.MOD_ID);

    public static final Holder<MobEffect> WEEPING_FUNGUS = MOB_EFFECTS.register("weeping_fungus", () -> new WeepingFungusMobEffect(MobEffectCategory.BENEFICIAL, 0xffffff));

    private static Holder<MobEffect> emptyEffect(String name, MobEffectCategory category, int col) {
        return MOB_EFFECTS.register(name, () -> new EmptyMobEffect(category, col));
    }


    public static void init(IEventBus bus) {
        MOB_EFFECTS.register(bus);
    }
}
