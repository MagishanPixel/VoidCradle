package io.github.magishanpixel.void_cradle.item;

import io.github.magishanpixel.void_cradle.attachmenttype.VoidValues;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class VoidItem extends Item implements ICurioItem {
    private final VoidAbilities.Conditions condition;
    private final VoidAbilities.Ability ability;

    public VoidItem(Properties properties, VoidAbilities.Conditions condition, VoidAbilities.Ability ability) {
        super(properties);
        this.condition = condition;
        this.ability = ability;
    }

    public VoidAbilities.Conditions getHallowedCondition() {
        return this.condition;
    }

    public VoidAbilities.Ability getAbility() {
        return this.ability;
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        ICurioItem.super.onEquip(slotContext, prevStack, stack);

        LivingEntity entity = slotContext.entity();

        VoidValues values = entity.getData(ModAttachmentTypes.ABILITY_VALUES);

        values.insertStack(stack);

        if (!entity.hasData(ModAttachmentTypes.ABILITY_VALUES)) {
            entity.setData(ModAttachmentTypes.ABILITY_VALUES, values);
        }
    }


    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        ICurioItem.super.onUnequip(slotContext, newStack, stack);

        LivingEntity entity = slotContext.entity();

        if (entity.hasData(ModAttachmentTypes.ABILITY_VALUES)) {
            VoidValues values = entity.getData(ModAttachmentTypes.ABILITY_VALUES);

            values.removeStack(stack);

            if (values.isEmpty()) {
                entity.removeData(ModAttachmentTypes.ABILITY_VALUES);
            }
        }
    }
}
