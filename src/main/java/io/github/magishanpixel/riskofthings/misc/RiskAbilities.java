package io.github.magishanpixel.riskofthings.misc;

import io.github.magishanpixel.riskofthings.attachmenttype.NightmareDemonValue;
import io.github.magishanpixel.riskofthings.attachmenttype.SanguineChaliceValue;
import io.github.magishanpixel.riskofthings.init.ModAttachmentTypes;
import io.github.magishanpixel.riskofthings.init.ModDataComponents;
import io.github.magishanpixel.riskofthings.init.ModMobEffects;
import io.github.magishanpixel.riskofthings.init.ModSoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// Yo I dunno what I should name for this class so I just combine it Risk + Abilities. Still feels weird to me though...
public class RiskAbilities {

    public enum Conditions {
        ON_HIT,
        ON_COOLDOWN,
        ON_HEAL,
        ON_STAND_STILL,
    }

    public interface OnHitAbility {
        void v(LivingEntity self, LivingEntity targEntity, float damage);
    }

    public interface OnCooldownAbility {
        boolean v(LivingEntity self,ItemStack selfStack);
    }

    public interface OnHealAbility {
        boolean v(LivingEntity self, float healAmount);
    }

    public interface OnStandStillAbility {
        void v(LivingEntity self);
    }

    // Just so I could put all of these 3 easily in HallowedItem ig instead of "HealingHallowedItem"
    public interface Ability {}

    public enum OnCooldown implements Ability {
        DREAM_CRUCIBLE(( self,selfStack) -> {
            if (selfStack.has(ModDataComponents.LAST_TICKED.get())) {
                long v = selfStack.get(ModDataComponents.LAST_TICKED.get());

                if (v == -1L) {
                    selfStack.set(ModDataComponents.LAST_TICKED, self.level().getGameTime());
                    return true;
                }


            }

            return false;
        })
        ;

        private final OnCooldownAbility ability;

        OnCooldown(OnCooldownAbility a) {
            this.ability = a;
        }

        public boolean trigAbility(LivingEntity selfEntity, ItemStack selfStack ) {
            return ability.v(selfEntity, selfStack);
        }

    }

    public enum OnHeal implements Ability {
        STAINED_SCIMITAR((v, heal) -> {
            if (heal >= 4f) {
                int a = Math.min(v.hasEffect(ModMobEffects.STAINED_SCIMITAR_STACK) ? v.getEffect(ModMobEffects.STAINED_SCIMITAR_STACK).getAmplifier() + 1 : 0, 8);

                v.addEffect(MGNUtils.emptyEffect(ModMobEffects.STAINED_SCIMITAR_STACK, 200, a));

                return true;
            }

            return false;
        })
        ;

        private final OnHealAbility ability;

        OnHeal(OnHealAbility a) {
            this.ability = a;
        }

        public boolean trigAbility(LivingEntity self, float healamount) {
            return ability.v(self, healamount);
        }

    }

    public enum OnHit implements Ability {
        SANGUINE_CHALICE((self, targEntity, damage) -> {
            Level level = targEntity.level();

            if (level.getRandom().nextFloat() <= 0.1f) {
                SanguineChaliceValue val;

                if (!targEntity.hasData(ModAttachmentTypes.SANGUINE_CHALICE_BLEED)) {
                    val = new SanguineChaliceValue(self.getUUID(), 100, 0);
                } else {
                    val = targEntity.getData(ModAttachmentTypes.SANGUINE_CHALICE_BLEED);
                }

                val.increaseAmplifier(100);

                if (!targEntity.hasData(ModAttachmentTypes.SANGUINE_CHALICE_BLEED)) {
                    targEntity.setData(ModAttachmentTypes.SANGUINE_CHALICE_BLEED, val);
                }
            }

        }),
        NIGHTMARE_DEMON((self, targEntity, damage) -> {
            if (!targEntity.hasData(ModAttachmentTypes.NIGHTMARE_DEMON_HEALTH)) {
                Level level = targEntity.level();

                if (level.getRandom().nextFloat() <= 0.25f) {

                    NightmareDemonValue val = new NightmareDemonValue(3, self.getUUID(), damage/2f);

                    targEntity.setData(ModAttachmentTypes.NIGHTMARE_DEMON_HEALTH, val);
                }
            }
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

    public enum OnStandStill implements Ability {
        BUSTLING_FUNGUS(self -> {})
        ;
        private final OnStandStillAbility ability;

        OnStandStill(OnStandStillAbility b) {
            this.ability = b;
        }

        public void trigAbility(LivingEntity self) {
            ability.v(self);
        }
    }
}
