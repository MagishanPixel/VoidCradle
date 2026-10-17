package io.github.magishanpixel.hallowedcrafted.mixin;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.SanguineChaliceValue;
import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;

        if (self.hasData(ModAttachmentTypes.SANGUINE_CHALICE_BLEED)) {
            if (self.level() instanceof ServerLevel level) {
                SanguineChaliceValue val = self.getData(ModAttachmentTypes.SANGUINE_CHALICE_BLEED);

                if (val.getDuration() % 10 == 0) {
                    DamageSource dmgSource;

                    Entity entity = val.getAttacker() != null ? level.getEntity(val.getAttacker()) : null;

                    if (entity != null) {
                        dmgSource = entity.damageSources().source(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED, entity);
                    } else {
                        dmgSource = new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED));
                    }

                    self.hurt(dmgSource, 0.5f * val.getAmplifier());
                }

                val.tick();

                if (val.getDuration() <= 0) {
                    self.removeData(ModAttachmentTypes.SANGUINE_CHALICE_BLEED);
                }
            }
        }
    }
}
