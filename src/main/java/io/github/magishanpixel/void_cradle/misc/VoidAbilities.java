package io.github.magishanpixel.void_cradle.misc;

import net.minecraft.world.entity.LivingEntity;


public class VoidAbilities {

    public enum Conditions {
        ON_HIT,
    }

    public interface OnHitAbility {
        void v(LivingEntity self, LivingEntity targEntity, float damage);
    }


    // Just so I could put all of these easily in VoidItem ig instead of "HealingVoidItem"
    public interface Ability {}

    public enum OnHit implements Ability {
        POLYLUTE((self, targEntity, damage) -> {

        })
        ;
        private final OnHitAbility ability;
        OnHit(OnHitAbility a) {
            this.ability = a;
        }

        public void trigAbility(LivingEntity self, LivingEntity targEntity, float damage) {
            ability.v(self, targEntity, damage);
        }
    }

}
