package io.github.magishanpixel.hallowedcrafted.mixin;

import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "shouldShowName", at = @At("RETURN"), cancellable = true)
    private void shouldShow(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
