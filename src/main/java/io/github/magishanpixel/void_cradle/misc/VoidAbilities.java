package io.github.magishanpixel.void_cradle.misc;

import io.github.magishanpixel.void_cradle.attachmenttype.PolyluteStrikesValue;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import net.minecraft.world.entity.LivingEntity;


public class VoidAbilities {

    public enum Conditions {
        ON_HIT,
    }

    public interface OnHitAbility {
        void v(LivingEntity self, LivingEntity targEntity, float damage);
    }


    // Just so I could put all of these easily in VoidItem.class ig instead of "OnHitVoidItem"
    public interface Ability {}

    public enum OnHit implements Ability {
        POLYLUTE((self, targEntity, damage) -> {
            if (!targEntity.hasData(ModAttachmentTypes.POLYLUTE_STRIKES)) {
                targEntity.setData(ModAttachmentTypes.POLYLUTE_STRIKES, new PolyluteStrikesValue(
                        3,
                        1,
                        damage * 0.2f,
                        self.getUUID()
                ));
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

}
