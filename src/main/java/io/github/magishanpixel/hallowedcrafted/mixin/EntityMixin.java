package io.github.magishanpixel.hallowedcrafted.mixin;

import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "setRemoved", at = @At("HEAD"))
    private void onRemoved(Entity.RemovalReason removalReason, CallbackInfo ci) {
        Entity self = (Entity) (Object) this;

        if (self.hasData(ModAttachmentTypes.FORCE_TARGET_LIST)) {
            if (self.level() instanceof ServerLevel level) {
                self.getData(ModAttachmentTypes.FORCE_TARGET_LIST).forEach(id -> {
                    Entity targEntity = level.getEntity(id);

                    if (targEntity != null) {
                        targEntity.removeData(ModAttachmentTypes.FORCED_TARGET);

                        if (targEntity instanceof Mob mobEntity) {
                            mobEntity.removeData(ModAttachmentTypes.FORCED_TARGET);
                            mobEntity.setTarget(null);
                        }
                    }
                });
            }
        }
    }

}
