package io.github.magishanpixel.hallowedcrafted.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ServerItemCooldowns;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerItemCooldowns.class)
public interface ItemCooldownAccessor {
    @Accessor("player")
    ServerPlayer fetchPlr();
}
