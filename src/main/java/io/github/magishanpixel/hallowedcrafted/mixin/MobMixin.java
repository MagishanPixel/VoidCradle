package io.github.magishanpixel.hallowedcrafted.mixin;

import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mob.class)
public class MobMixin {
    @Shadow
    private LivingEntity target;

    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void changeTarget(LivingEntity target, CallbackInfo ci) {
        Mob self = (Mob) (Object) this;

        if (self.hasData(ModAttachmentTypes.FORCED_TARGET)) {
            int targId = self.getData(ModAttachmentTypes.FORCED_TARGET);

            boolean fail = true;
            boolean changeItBro = target == null;

            if (!changeItBro) {
                changeItBro = target.getId() != targId;
            }

            if (!changeItBro) {
                fail = false;
            }

            if (changeItBro) {
                Level level = self.level();
                Entity entity = level.getEntity(self.getData(ModAttachmentTypes.FORCED_TARGET));

                if (entity != null) {
                    if (entity.isAlive() && !entity.isRemoved()) {
                        if (entity instanceof LivingEntity livingEntity) {
                            this.target = livingEntity;
                            fail = false;
                        }
                    }
                }
            }

            if (fail) {
                self.removeData(ModAttachmentTypes.FORCED_TARGET);
            } else {
                ci.cancel();
            }

        }
    }


}
