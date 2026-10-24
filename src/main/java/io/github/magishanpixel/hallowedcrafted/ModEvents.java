package io.github.magishanpixel.hallowedcrafted;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.HallowedValues;
import io.github.magishanpixel.hallowedcrafted.attachmenttype.NightmareDemonValue;
import io.github.magishanpixel.hallowedcrafted.attachmenttype.ReserveHealValue;
import io.github.magishanpixel.hallowedcrafted.attachmenttype.SanguineChaliceValue;
import io.github.magishanpixel.hallowedcrafted.entity.StainedScimitarEntity;
import io.github.magishanpixel.hallowedcrafted.init.*;
import io.github.magishanpixel.hallowedcrafted.item.HallowedItem;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedTags;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.github.magishanpixel.hallowedcrafted.misc.MGNUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.*;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.List;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onLivingHurt(LivingDamageEvent.Post event) {
        LivingEntity targEntity = event.getEntity();
        DamageSource source = event.getSource();

        if (targEntity.level() instanceof ServerLevel level) {
            if (source.isDirect() && source.is(HallowedTags.IS_MELEE_ATTACK)) {
                if (source.getEntity() instanceof LivingEntity attacker) {
                    if (attacker.hasData(ModAttachmentTypes.HALLOWED_VALUES)) {
                        HallowedValues values = attacker.getData(ModAttachmentTypes.HALLOWED_VALUES);

                        values.iterate(HallowedAbilities.Conditions.ON_HIT, (selfStack, ability) -> {
                            if (ability instanceof HallowedAbilities.OnHit v) {
                                v.trigAbility(attacker, targEntity, event.getOriginalDamage());
                            }
                        });
                    }
                }

                if (targEntity.hasData(ModAttachmentTypes.NIGHTMARE_DEMON_HEALTH)) {
                    NightmareDemonValue val = targEntity.getData(ModAttachmentTypes.NIGHTMARE_DEMON_HEALTH);

                    val.drain();

                    if (val.getHealth() <= 0) {
                        Entity attacker = val.getAttacker() != null ? level.getEntity(val.getAttacker()) : null;

                        level.playSound(null, targEntity, ModSoundEvents.NIGHTMARE_DEMON_EXPLODE.get(), SoundSource.HOSTILE, 1.0f, 1.0f);

                        Vec3 centerBound = targEntity.getBoundingBox().getCenter();

                        level.sendParticles(ModParticles.NIGHTMARE_DEMON_EXPLODE.get(),
                                centerBound.x(),
                                centerBound.y(),
                                centerBound.z(),
                                1,
                                0,0,0,0
                        );

                        Vec3 pos = targEntity.position();

                        double dist = 3;

                        AABB box = new AABB(
                                pos.subtract(dist,dist,dist),
                                pos.add(dist,dist,dist)
                        );

                        List<LivingEntity> list = level.getEntitiesOfClass(LivingEntity.class, box, v ->
                                v.position().distanceTo(pos) <= dist && (attacker == null || v != attacker)
                        );

                        DamageSource dmgSource;

                        if (attacker == null) {
                            dmgSource = new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(MGNConstants.DamageTypes.NIGHTMARE_DEMON_EXPLODE));
                        } else {
                            dmgSource = attacker.damageSources().source(MGNConstants.DamageTypes.NIGHTMARE_DEMON_EXPLODE);
                        }

                        list.forEach(v -> {
                            v.hurt(dmgSource, val.getDamage());
                        });

                        targEntity.removeData(ModAttachmentTypes.NIGHTMARE_DEMON_HEALTH);
                    }
                }

            }

            if (source.is(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED)) {
                Entity entity = source.getEntity();

                if (entity != null) {
                    if (entity instanceof LivingEntity livingEntity) {
                        livingEntity.heal(0.5f);
                    }
                }
            }
        }

    }

    @SubscribeEvent
    public static void onEffectEnds(MobEffectEvent.Remove event) {
        MobEffectInstance effInst = event.getEffectInstance();

        if (effInst.is(ModMobEffects.SOUL_BRANDED)) {
            LivingEntity entity = event.getEntity();

            if (entity.level() instanceof ServerLevel level) {
                if (entity.hasData(ModAttachmentTypes.FORCE_TARGET_LIST)) {
                    entity.getData(ModAttachmentTypes.FORCE_TARGET_LIST).forEach(id -> {
                        Entity v = level.getEntity(id);

                        if (v != null) {
                            v.removeData(ModAttachmentTypes.FORCED_TARGET);

                            if (v instanceof Mob mobEntity) {
                                mobEntity.setTarget(null);
                            }
                        }
                    });

                    entity.removeData(ModAttachmentTypes.FORCE_TARGET_LIST);
                }

                entity.addEffect(MGNUtils.emptyEffect(ModMobEffects.SOUL_BRAND_COOLDOWN, 200, 0));
            }



        }
    }

    @SubscribeEvent
    public static void onHeal(LivingHealEvent event) {
        LivingEntity entity = event.getEntity();

        if (!entity.level().isClientSide()) {
            if (entity.hasData(ModAttachmentTypes.HALLOWED_VALUES)) {
                HallowedValues values = entity.getData(ModAttachmentTypes.HALLOWED_VALUES);

                if (!values.isEmpty(HallowedAbilities.Conditions.ON_HEAL)) {
                    ReserveHealValue healVal = entity.getData(ModAttachmentTypes.RESERVE_HEAL);
                    healVal.add(event.getAmount());

                    if (!entity.hasData(ModAttachmentTypes.RESERVE_HEAL)) {
                        entity.setData(ModAttachmentTypes.RESERVE_HEAL, healVal);
                    }

                    values.iterate(HallowedAbilities.Conditions.ON_HEAL, (stack, ability) -> {
                        if (stack.getItem() instanceof HallowedItem hallowedItem) {
                            if (hallowedItem.getAbility() instanceof HallowedAbilities.OnHeal v) {
                                if (v.trigAbility(entity, healVal.getHeals())) {
                                    healVal.markDelete();
                                }
                            }
                        }
                    });

                    if (healVal.markedDelete()) {
                        entity.removeData(ModAttachmentTypes.RESERVE_HEAL);
                    }
                }


            }
        }
    }


}
