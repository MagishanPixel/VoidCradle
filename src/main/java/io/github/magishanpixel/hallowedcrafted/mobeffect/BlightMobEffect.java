package io.github.magishanpixel.hallowedcrafted.mobeffect;

import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BlightMobEffect extends MobEffect {
    public BlightMobEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        DamageSource source = new DamageSource(livingEntity.damageSources().damageTypes.getHolderOrThrow(MGNConstants.DamageTypes.BLIGHT).getDelegate());
        livingEntity.hurt(source, 1.0f + (0.2f * amplifier));

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }

}
