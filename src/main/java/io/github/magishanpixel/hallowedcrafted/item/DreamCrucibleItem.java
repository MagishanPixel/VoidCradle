package io.github.magishanpixel.hallowedcrafted.item;

import io.github.magishanpixel.hallowedcrafted.init.ModDataComponents;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.ItemCooldownsModified;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;

public class DreamCrucibleItem extends HallowedItem {
    public DreamCrucibleItem(Properties properties) {
        super(properties, HallowedAbilities.Conditions.ON_COOLDOWN, HallowedAbilities.OnCooldown.DREAM_CRUCIBLE);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide()) {
            long v = stack.get(ModDataComponents.LAST_TICKED.get());

            if (v != -1L) {
                if (level.getGameTime() - v >= 200L) {
                    stack.set(ModDataComponents.LAST_TICKED, -1L);
                }
            }
        }

    }
}
