package io.github.magishanpixel.void_cradle.mixin;

import io.github.magishanpixel.void_cradle.attachmenttype.PolyluteStrikesValue;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;

        if (self.level() instanceof ServerLevel level) {
            if (self.hasData(ModAttachmentTypes.POLYLUTE_STRIKES)) {
                PolyluteStrikesValue strikesValue = self.getData(ModAttachmentTypes.POLYLUTE_STRIKES);

                if (strikesValue.getCurrStrike() > 0) {
                    strikesValue.tick();

                    if (strikesValue.getTick() <= 0) {
                        strikesValue.striked();

                        DamageSource source;
                        Entity owner = null;

                        if (strikesValue.getOwner() != null) {
                            owner = level.getEntity(strikesValue.getOwner());
                        }

                        if (owner == null) {
                            source = self.damageSources().source(MGNConstants.DamageTypes.VOID_STRIKE);
                        } else {
                            source = owner.damageSources().source(MGNConstants.DamageTypes.VOID_STRIKE, owner, self);
                        }

                        self.hurt(source, strikesValue.getDmg());

                        if (strikesValue.getCurrStrike() <= 0) {
                            self.removeData(ModAttachmentTypes.POLYLUTE_STRIKES);
                        }
                    }

                } else {
                    self.removeData(ModAttachmentTypes.POLYLUTE_STRIKES);
                }
            }
        }
    }
}
