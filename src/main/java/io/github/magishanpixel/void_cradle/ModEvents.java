package io.github.magishanpixel.void_cradle;

import io.github.magishanpixel.void_cradle.attachmenttype.VoidValues;
import io.github.magishanpixel.void_cradle.config.VoidItemValues;
import io.github.magishanpixel.void_cradle.init.*;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import io.github.magishanpixel.void_cradle.misc.ModTags;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.*;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.concurrent.atomic.AtomicBoolean;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class ModEvents {
    private static void livingHurtFunc(LivingEntity targEntity, DamageSource source, float baseDmg, VoidAbilities.Conditions cond) {
        if (targEntity.level() instanceof ServerLevel level) {
            if (targEntity.isAlive() && !targEntity.isRemoved()) {
                if (source.isDirect() && source.is(ModTags.IS_MELEE_ATTACK)) {
                    if (source.getEntity() instanceof LivingEntity attacker) {
                        if (attacker.hasData(ModAttachmentTypes.VOID_VALUES)) {
                            VoidValues values = attacker.getData(ModAttachmentTypes.VOID_VALUES);

                            if (values.hasCondition(cond)) {
                                values.iterate(cond, (selfStack, ability) -> {
                                    if (ability instanceof VoidAbilities.OnHit v) {
                                        v.trigAbility(attacker, targEntity, baseDmg, VoidItemValues.isAllowStack() ? selfStack.get(ModDataComponents.STACKING) : 0);
                                    }
                                });
                            }
                        }
                    }

                }
            }

        }



    }

    @SubscribeEvent
    public static void onLivingHurtPost(LivingDamageEvent.Post event) {
        LivingEntity targEntity = event.getEntity();
        DamageSource source = event.getSource();
        float baseDmg = event.getOriginalDamage();

        livingHurtFunc(targEntity, source, baseDmg, VoidAbilities.Conditions.ON_HIT);

    }

    @SubscribeEvent
    public static void onLivingHurtPre(LivingDamageEvent.Pre event) {
        LivingEntity targEntity = event.getEntity();
        DamageSource source = event.getSource();
        float baseDmg = event.getOriginalDamage();

        if (targEntity.level() instanceof ServerLevel level) {
            if (targEntity.hasData(ModAttachmentTypes.VOID_VALUES)) {
                VoidValues vals = targEntity.getData(ModAttachmentTypes.VOID_VALUES);

                if (vals.hasCondition(VoidAbilities.Conditions.ON_HURT)) {
                    // first time ever I saw this class? IntelliJ recommend me so-
                    AtomicBoolean allowHurt = new AtomicBoolean(true);

                    vals.iterate(VoidAbilities.Conditions.ON_HURT, (selfStack, ability) -> {
                        VoidAbilities.OnHurt v = (VoidAbilities.OnHurt) ability;
                        if (v.trigAbility(targEntity, VoidItemValues.isAllowStack() ? selfStack.get(ModDataComponents.STACKING) : 0)) {
                            allowHurt.set(false);
                        }
                    });

                    if (!allowHurt.get()) {
                        baseDmg = 0f;
                        event.setNewDamage(0f);
                        level.playSound(null, targEntity, ModSoundEvents.BUBBLE_SHIELD.get(), SoundSource.NEUTRAL, 1f, 1f);
                    }
                }
            }
        }


    }

    @SubscribeEvent
    public static void OnPlayerTick(PlayerTickEvent.Post event) {
        Player plr = event.getEntity();

        if (plr.level() instanceof ServerLevel level) {
            if (plr.isSprinting()) {
                if (plr.hasData(ModAttachmentTypes.VOID_VALUES)) {
                    VoidValues vals = plr.getData(ModAttachmentTypes.VOID_VALUES);

                    if (vals.hasCondition(VoidAbilities.Conditions.ON_RUNNING)) {
                        vals.iterate(VoidAbilities.Conditions.ON_RUNNING, (selfStack, ability) -> ((VoidAbilities.OnRunning) ability).trigAbility(plr, VoidItemValues.isAllowStack() ? selfStack.get(ModDataComponents.STACKING) : 0));
                    }
                }
            }
        }


    }




}
