package io.github.magishanpixel.hallowedcrafted.misc;

import io.github.magishanpixel.hallowedcrafted.init.ModDataComponents;
import io.github.magishanpixel.hallowedcrafted.init.ModMobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

public class HallowedAbilities {

    public enum Conditions {
        ON_HIT,
        ON_COOLDOWN,
        ON_HEAL
    }

    public interface OnHitAbility {
        void v(LivingEntity self, LivingEntity targEntity);
    }

    public interface OnCooldownAbility {
        boolean v(LivingEntity self,ItemStack selfStack);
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
        STAINED_SCIMITAR(v -> MGNConstants.LOGGER.info("BRO IS HEALING AHJAHH"))
        ;

        private final Consumer<LivingEntity> ability;

        OnHeal(Consumer<LivingEntity> a) {
            this.ability = a;
        }

        public void trigAbility(LivingEntity self) {
            ability.accept(self);
        }

    }

    public enum OnHit implements Ability {
        SANGUINE_CHALICE((self, targEntity) -> MGNConstants.LOGGER.info("OW, IT HURTS BRO")),
        INFERNAL_MARK((self, targEntity) -> targEntity.addEffect(MGNUtils.emptyEffect(ModMobEffects.SOUL_BRANDED, 200, 0))),
        NIGHTMARE_DEMON((self, targEntity) -> {})
        ;
        private final OnHitAbility ability;
        OnHit(OnHitAbility a) {
            this.ability = a;
        }

        public void trigAbility(LivingEntity self, LivingEntity targEntity) {
            ability.v(self, targEntity);
        }
    }
}
