package io.github.magishanpixel.hallowedcrafted.mixin;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.Inject;

@Mixin(Entity.class)
public interface EntityAccessor {
    @Accessor("entityData")
    SynchedEntityData getData();
}
