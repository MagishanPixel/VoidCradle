package io.github.magishanpixel.void_cradle;

import io.github.magishanpixel.void_cradle.attachmenttype.VoidValues;
import io.github.magishanpixel.void_cradle.init.*;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import io.github.magishanpixel.void_cradle.misc.ModTags;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.*;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onLivingHurt(LivingDamageEvent.Post event) {
        LivingEntity targEntity = event.getEntity();
        DamageSource source = event.getSource();

        if (targEntity.level() instanceof ServerLevel level) {
            if (source.isDirect() && source.is(ModTags.IS_MELEE_ATTACK)) {
                if (source.getEntity() instanceof LivingEntity attacker) {
                    if (attacker.hasData(ModAttachmentTypes.ABILITY_VALUES)) {
                        VoidValues values = attacker.getData(ModAttachmentTypes.ABILITY_VALUES);

                        values.iterate(VoidAbilities.Conditions.ON_HIT, (selfStack, ability) -> {
                            if (ability instanceof VoidAbilities.OnHit v) {
                                v.trigAbility(attacker, targEntity, event.getOriginalDamage());
                            }
                        });
                    }
                }

            }
        }

    }

    @SubscribeEvent
    public static void onEffectEnds(MobEffectEvent.Remove event) {
        MobEffectInstance effInst = event.getEffectInstance();
    }



}
