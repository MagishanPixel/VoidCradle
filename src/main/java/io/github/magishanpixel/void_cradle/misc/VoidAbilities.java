package io.github.magishanpixel.void_cradle.misc;

import io.github.magishanpixel.void_cradle.attachmenttype.CollapseValue;
import io.github.magishanpixel.void_cradle.attachmenttype.PolyluteStrikesValue;
import io.github.magishanpixel.void_cradle.attachmenttype.TickableValue;
import io.github.magishanpixel.void_cradle.entity.PlasmaBulletEntity;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.init.ModMobEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.Consumer;
import java.util.function.Predicate;


public class VoidAbilities {

    public enum Conditions {
        ON_POST_HIT,
        ON_PRE_HIT,
        ON_RUNNING,
        ON_HURT
    }

    public interface OnHitAbility {
        void v(LivingEntity self, LivingEntity targEntity, float damage, int amountStack);
    }

    public interface OnRunningAbility {
        void v(LivingEntity self, int amountStack);
    }

    public interface OnHurtAbility {
        boolean v(LivingEntity self, int amountStack);
    }

    // Just so I could put all of these easily in VoidItem.class ig instead of "OnHitVoidItem"
    public interface Ability {}

    public enum OnRunning implements Ability {
        WEEPING_FUNGUS((self, amountStack) -> {
            if (!self.hasEffect(ModMobEffects.WEEPING_FUNGUS)) {
                self.addEffect(MGNUtils.emptyEffect(ModMobEffects.WEEPING_FUNGUS, 100, amountStack + 1));
            }
        })
        ;
        private final OnRunningAbility ability;
        OnRunning(OnRunningAbility a) {
            this.ability = a;
        }

        public void trigAbility(LivingEntity self, int amountStack) {
            ability.v(self, amountStack);
        }
    }

    public enum OnHurt implements Ability {
        SAFER_SPACES((self, amountStack) -> {
            if (!self.hasData(ModAttachmentTypes.BUBBLE_SHIELD)) {
                double calcSec = MGNUtils.calcSaferSpaces(amountStack);
                int totalTick = (int) Math.floor(20d * calcSec);

                self.setData(ModAttachmentTypes.BUBBLE_SHIELD, new TickableValue(totalTick));

                return true;
            }

            return false;
        })
        ;

        private final OnHurtAbility ability;
        OnHurt(OnHurtAbility a) {
            this.ability = a;
        }

        public boolean trigAbility(LivingEntity self, int amountStack) {
           return ability.v(self, amountStack);
        }
    }
    public enum OnHit implements Ability {
        POLYLUTE((self, targEntity, damage, amountStack) -> {
            if (!targEntity.hasData(ModAttachmentTypes.POLYLUTE_STRIKES)) {
                if (self.getRandom().nextFloat() <= 0.4f) {
                    targEntity.setData(ModAttachmentTypes.POLYLUTE_STRIKES, new PolyluteStrikesValue(
                            3 + (2 * amountStack),
                            1,
                            damage * 0.2f,
                            self.getUUID()
                    ));
                }
            }
        }),
        NEEDLETICK((self, targEntity, damage, amountStack) -> {
            if (self.getRandom().nextFloat() <= 0.1f + (0.05f * amountStack)) {
                if (!targEntity.hasData(ModAttachmentTypes.COLLAPSE)) {
                    targEntity.setData(ModAttachmentTypes.COLLAPSE, new CollapseValue(60, damage/2f, 1, self.getUUID()));
                } else {
                    CollapseValue vals = targEntity.getData(ModAttachmentTypes.COLLAPSE);
                    vals.increase();
                }
            }
        }),
        PLASMA_SHRIMP((self, targEntity, damage, amountStack) -> {
            if (self.getHealth() < self.getMaxHealth()) return;
            ServerLevel level = (ServerLevel) self.level();

            PlasmaBulletEntity bullet = new PlasmaBulletEntity(level, self, targEntity, damage * (0.4f + (0.05f * amountStack)) );
            bullet.setPos(self.getBoundingBox().getCenter());
            level.addFreshEntity(bullet);

        })
        ;
        private final OnHitAbility ability;
        OnHit(OnHitAbility a) {
            this.ability = a;
        }

        public void trigAbility(LivingEntity self, LivingEntity targEntity, float damage, int amountStack) {
            ability.v(self, targEntity, damage, amountStack);
        }
    }

}
