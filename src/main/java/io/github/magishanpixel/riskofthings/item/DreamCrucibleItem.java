package io.github.magishanpixel.riskofthings.item;

import io.github.magishanpixel.riskofthings.init.ModDataComponents;
import io.github.magishanpixel.riskofthings.misc.RiskAbilities;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DreamCrucibleItem extends RiskThingItem {
    public DreamCrucibleItem(Properties properties) {
        super(properties, RiskAbilities.Conditions.ON_COOLDOWN, RiskAbilities.OnCooldown.DREAM_CRUCIBLE);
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
