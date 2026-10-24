package io.github.magishanpixel.riskofthings.init;

import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import io.github.magishanpixel.riskofthings.mobeffect.BlightMobEffect;
import io.github.magishanpixel.riskofthings.mobeffect.EmptyMobEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, MGNConstants.MOD_ID);

    public static final Holder<MobEffect> STAINED_SCIMITAR_STACK = emptyEffect("stained_scimitar_stack", MobEffectCategory.BENEFICIAL, 0xfffff);
    public static final Holder<MobEffect> BLIGHT = MOB_EFFECTS.register("blight", () -> new BlightMobEffect(MobEffectCategory.HARMFUL, 0xfffff));

    private static Holder<MobEffect> emptyEffect(String name, MobEffectCategory category, int col) {
        return MOB_EFFECTS.register(name, () -> new EmptyMobEffect(category, col));
    }


    public static void init(IEventBus bus) {
        MOB_EFFECTS.register(bus);
    }
}
