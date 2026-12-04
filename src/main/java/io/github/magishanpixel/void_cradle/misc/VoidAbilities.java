package io.github.magishanpixel.void_cradle.misc;

import io.github.magishanpixel.void_cradle.attachmenttype.CollapseValue;
import io.github.magishanpixel.void_cradle.attachmenttype.PolyluteStrikesValue;
import io.github.magishanpixel.void_cradle.attachmenttype.TickableValue;
import io.github.magishanpixel.void_cradle.config.VoidItemValues;
import io.github.magishanpixel.void_cradle.entity.PlasmaBulletEntity;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.init.ModMobEffects;
import io.github.magishanpixel.void_cradle.networking.S2C.BubbleShieldBreakPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.PacketDistributor;


public class VoidAbilities {

    public enum Conditions {
        ON_HIT,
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
                self.addEffect(MGNUtils.emptyEffect(ModMobEffects.WEEPING_FUNGUS, 100, (Math.min(amountStack, VoidItemValues.getWeepingFungusMaxStack() - 1))));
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
                double calcSec = MGNUtils.calcSaferSpaces(Math.min(amountStack, VoidItemValues.getSaferSpacesMaxStack() - 1));
                int totalTick = (int) Math.floor(20d * calcSec);

                self.setData(ModAttachmentTypes.BUBBLE_SHIELD, new TickableValue(totalTick));

                if (self instanceof ServerPlayer plr) {
                    PacketDistributor.sendToPlayer(plr, new BubbleShieldBreakPacket());
                }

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
                if (self.getRandom().nextFloat() <= (((float) VoidItemValues.getPolyluteBaseChance()) * 0.01f)) {
                    targEntity.setData(ModAttachmentTypes.POLYLUTE_STRIKES, new PolyluteStrikesValue(
                            VoidItemValues.getPolyluteBaseStrike() + (VoidItemValues.getPolyluteAdds() * (Math.min(amountStack, VoidItemValues.getPolyluteMaxStack()))),
                            1,
                            damage * (((float) VoidItemValues.getPolyluteBaseDamage()) * 0.01f),
                            self.getUUID()
                    ));
                }
            }
        }),
        NEEDLETICK((self, targEntity, damage, amountStack) -> {
            if (self.getRandom().nextFloat() <= Math.min(
                    (VoidItemValues.getNeedletickBaseChance() * 0.01f) + ((VoidItemValues.getNeedletickAdds() * 0.01f) * (Math.min(amountStack, VoidItemValues.getNeedletickMaxStack()))), 90)
            ) {
                if (!targEntity.hasData(ModAttachmentTypes.COLLAPSE)) {
                    targEntity.setData(ModAttachmentTypes.COLLAPSE, new CollapseValue(60, damage/2f, self.getUUID()));
                } else {
                    CollapseValue vals = targEntity.getData(ModAttachmentTypes.COLLAPSE);
                    vals.increase(damage/2f);
                }
            }
        }),
        PLASMA_SHRIMP((self, targEntity, damage, amountStack) -> {
            if (self.getHealth() < self.getMaxHealth()) return;
            ServerLevel level = (ServerLevel) self.level();

            PlasmaBulletEntity bullet = new PlasmaBulletEntity(level, self, targEntity,
                    damage * ((VoidItemValues.getPlasmaShrimpBaseDamage() * 0.01f) + ((VoidItemValues.getPlasmaShrimpAdds() * 0.01f) * (Math.min(amountStack, VoidItemValues.getPlasmaShrimpMaxStack()))))
            );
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
