package io.github.magishanpixel.void_cradle.mobeffect;

import io.github.magishanpixel.void_cradle.config.VoidItemValues;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class WeepingFungusMobEffect extends MobEffect {
    public WeepingFungusMobEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (livingEntity.getHealth() < livingEntity.getMaxHealth() && livingEntity.isSprinting()) {
            livingEntity.heal(((float) VoidItemValues.getWeepingFungusBaseHearts()) + (float) (VoidItemValues.getWeepingFungusAdds() * (amplifier - 1)));
        }

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }
}
