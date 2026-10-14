package io.github.magishanpixel.hallowedcrafted.misc;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface ItemCooldownsModified {
    void setPlayer(Player plr);
    boolean cachedPlayer();
}
