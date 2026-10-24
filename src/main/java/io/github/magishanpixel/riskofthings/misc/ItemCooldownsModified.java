package io.github.magishanpixel.riskofthings.misc;

import net.minecraft.world.entity.player.Player;

public interface ItemCooldownsModified {
    void setPlayer(Player plr);
    boolean cachedPlayer();
}
