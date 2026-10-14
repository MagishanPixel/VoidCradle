package io.github.magishanpixel.hallowedcrafted;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.HallowedValues;
import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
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
    public static void changeAttackTarget(LivingChangeTargetEvent event) {

    }

}
