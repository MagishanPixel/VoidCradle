package io.github.magishanpixel.hallowedcrafted.mobeffect;

import io.github.magishanpixel.hallowedcrafted.client.particle.particletype.TargetedParticleType;
import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import io.github.magishanpixel.hallowedcrafted.init.ModParticles;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class SoulBrandMobEffect extends MobEffect {
    public SoulBrandMobEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (livingEntity.isAlive() && !livingEntity.isRemoved()) {
            if (livingEntity.level() instanceof ServerLevel level) {
                Vec3 pos = livingEntity.position();

                level.sendParticles(new TargetedParticleType(ModParticles.SOUL_BRAND.get(), livingEntity.getId()), pos.x(), pos.y(), pos.z(), 1, 0, 0, 0, 0);

                double dist = 10;
                AABB box = new AABB(
                        pos.subtract(dist, dist ,dist),
                        pos.add(dist, dist ,dist)
                );

                HashSet<Integer> forcedList = livingEntity.getData(ModAttachmentTypes.FORCE_TARGET_LIST);

                int selfId = livingEntity.getId();

                List<Mob> mobList = level.getEntitiesOfClass(Mob.class, box, v -> v.getId() != selfId && v.getAttribute(Attributes.ATTACK_DAMAGE) != null && (forcedList.isEmpty() || !forcedList.contains(v.getId())));

                if (!mobList.isEmpty()) {
                    if (!forcedList.isEmpty()) {
                        Iterator<Integer> iterator = forcedList.iterator();

                        while (iterator.hasNext()) {
                            Integer id = iterator.next();

                            boolean survive = false;
                            Entity targEntity = level.getEntity(id);

                            if (targEntity != null) {
                                if (targEntity.isAlive() && !targEntity.isRemoved()) {
                                    if (targEntity instanceof Mob mob) {
                                        survive = pos.distanceTo(mob.position()) <= dist;
                                        if (!survive) {
                                            mob.removeData(ModAttachmentTypes.FORCED_TARGET);
                                            mob.setTarget(null);
                                        }
                                    }
                                }
                            }

                            if (!survive) {
                                iterator.remove();
                            }
                        }
                    }

                    mobList.forEach(targentity -> {
                        if (!targentity.hasData(ModAttachmentTypes.FORCED_TARGET)) {
                            if (pos.distanceTo(targentity.position()) <= dist) {
                                targentity.setData(ModAttachmentTypes.FORCED_TARGET, selfId);
                                forcedList.add(targentity.getId());
                                targentity.setTarget(null);
                            }
                        }
                    });

                    if (!forcedList.isEmpty()) {
                        if (!livingEntity.hasData(ModAttachmentTypes.FORCE_TARGET_LIST)) {
                            livingEntity.setData(ModAttachmentTypes.FORCE_TARGET_LIST, forcedList);
                        }
                    }
                }
            }
        }

        return super.applyEffectTick(livingEntity, amplifier);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 10 == 0;
    }

}
