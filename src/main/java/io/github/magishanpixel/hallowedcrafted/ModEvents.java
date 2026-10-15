package io.github.magishanpixel.hallowedcrafted;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.HallowedValues;
import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import io.github.magishanpixel.hallowedcrafted.init.ModMobEffects;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.github.magishanpixel.hallowedcrafted.misc.MGNUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.living.*;
import org.spongepowered.asm.mixin.injection.Inject;
import top.theillusivec4.curios.api.event.CurioChangeEvent;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onHit(LivingDamageEvent.Post event) {
        LivingEntity targEntity = event.getEntity();
        DamageSource source = event.getSource();

        if (source.getEntity() != null) {
            if (source.getEntity() instanceof LivingEntity attacker) {
                if (attacker.hasData(ModAttachmentTypes.HALLOWED_VALUES)) {
                    HallowedValues values = attacker.getData(ModAttachmentTypes.HALLOWED_VALUES);

                    values.iterate(HallowedAbilities.Conditions.ON_HIT, (selfStack, ability) -> {
                        if (ability instanceof HallowedAbilities.OnHit v) {
                            v.trigAbility(attacker, targEntity);
                        }
                    });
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


}
