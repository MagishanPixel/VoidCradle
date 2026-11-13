package io.github.magishanpixel.void_cradle.misc;

import io.github.magishanpixel.void_cradle.attachmenttype.CollapseValue;
import io.github.magishanpixel.void_cradle.attachmenttype.PolyluteStrikesValue;
import io.github.magishanpixel.void_cradle.attachmenttype.TickableValue;
import io.github.magishanpixel.void_cradle.entity.PlasmaBulletEntity;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.init.ModMobEffects;
import io.github.magishanpixel.void_cradle.init.ModParticles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;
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
        void v(LivingEntity self, LivingEntity targEntity, float damage);
    }

    // Just so I could put all of these easily in VoidItem.class ig instead of "OnHitVoidItem"
    public interface Ability {}

    public enum OnRunning implements Ability {
        WEEPING_FUNGUS(self -> {
            if (!self.hasEffect(ModMobEffects.WEEPING_FUNGUS)) {
                self.addEffect(MGNUtils.emptyEffect(ModMobEffects.WEEPING_FUNGUS, 100, 1));
            }
        })
        ;
        private final Consumer<LivingEntity> ability;
        OnRunning(Consumer<LivingEntity> a) {
            this.ability = a;
        }

        public void trigAbility(LivingEntity self) {
            ability.accept(self);
        }
    }

    public enum OnHurt implements Ability {
        SAFER_SPACES(self -> {
            if (!self.hasData(ModAttachmentTypes.BUBBLE_SHIELD)) {
                self.setData(ModAttachmentTypes.BUBBLE_SHIELD, new TickableValue(300));

                return true;
            }

            return false;
        })
        ;

        private final Predicate<LivingEntity> ability;
        OnHurt(Predicate<LivingEntity> a) {
            this.ability = a;
        }

        public boolean trigAbility(LivingEntity self) {
           return ability.test(self);
        }
    }

    public enum OnHit implements Ability {
        POLYLUTE((self, targEntity, damage) -> {
            if (!targEntity.hasData(ModAttachmentTypes.POLYLUTE_STRIKES)) {
                if (self.getRandom().nextFloat() <= 0.4f) {
                    targEntity.setData(ModAttachmentTypes.POLYLUTE_STRIKES, new PolyluteStrikesValue(
                            3,
                            1,
                            damage * 0.2f,
                            self.getUUID()
                    ));
                }
            }
        }),
        NEEDLETICK((self, targEntity, damage) -> {
            if (self.getRandom().nextFloat() <= 0.3f) {
                if (!targEntity.hasData(ModAttachmentTypes.COLLAPSE)) {
                    targEntity.setData(ModAttachmentTypes.COLLAPSE, new CollapseValue(60, damage, 1, self.getUUID()));
                } else {
                    CollapseValue vals = targEntity.getData(ModAttachmentTypes.COLLAPSE);
                    vals.increase();
                }
            }
        }),
        PLASMA_SHRIMP((self, targEntity, damage) -> {
            ServerLevel level = (ServerLevel) self.level();

            PlasmaBulletEntity bullet = new PlasmaBulletEntity(level, self, targEntity, damage * 0.4f);
            bullet.setPos(self.getBoundingBox().getCenter());
            level.addFreshEntity(bullet);

        }),
        VOIDSENT_FLAME((self, targEntity, damage) -> {
            if (targEntity.getHealth() >= targEntity.getMaxHealth()) {
                ServerLevel level = (ServerLevel) self.level();

                double range = 3;

                Vec3 pos = targEntity.position();

                AABB box = new AABB(
                        pos.add(range, range, range),
                        pos.subtract(range, range, range)
                );

                List<LivingEntity> list = level.getEntitiesOfClass(LivingEntity.class, box,
                        v -> v.isAlive() && !v.isRemoved() && !v.is(self) && !v.is(targEntity) && v.position().distanceTo(pos) <= range
                );

                DamageSource source = self.damageSources().source(MGNConstants.DamageTypes.VOIDSENT_FLAME, self, targEntity);
                float totaldmg = damage/2f;

                list.forEach(v -> v.hurt(source, totaldmg));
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
