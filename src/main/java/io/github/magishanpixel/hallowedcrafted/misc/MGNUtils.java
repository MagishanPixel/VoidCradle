package io.github.magishanpixel.hallowedcrafted.misc;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

public class MGNUtils {
    public static MobEffectInstance emptyEffect(Holder<MobEffect> targEff, int dur, int amp) {
        return new MobEffectInstance(targEff, dur, amp, false, false, true);
    }
}
