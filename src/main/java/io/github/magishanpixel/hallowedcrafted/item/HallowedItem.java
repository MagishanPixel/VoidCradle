package io.github.magishanpixel.hallowedcrafted.item;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.HallowedValues;
import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class HallowedItem extends Item implements ICurioItem {
    private final HallowedAbilities.Conditions condition;
    private final HallowedAbilities.Ability ability;

    public HallowedItem(Properties properties, HallowedAbilities.Conditions condition, HallowedAbilities.Ability ability) {
        super(properties);
        this.condition = condition;
        this.ability = ability;
    }

    public HallowedAbilities.Conditions getHallowedCondition() {
        return this.condition;
    }

    public HallowedAbilities.Ability getAbility() {
        return this.ability;
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        ICurioItem.super.onEquip(slotContext, prevStack, stack);

        LivingEntity entity = slotContext.entity();

        HallowedValues values = entity.getData(ModAttachmentTypes.HALLOWED_VALUES);

        values.insertStack(stack);

        if (!entity.hasData(ModAttachmentTypes.HALLOWED_VALUES)) {
            entity.setData(ModAttachmentTypes.HALLOWED_VALUES, values);
        }
    }


    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        ICurioItem.super.onUnequip(slotContext, newStack, stack);

        LivingEntity entity = slotContext.entity();

        if (entity.hasData(ModAttachmentTypes.HALLOWED_VALUES)) {
            HallowedValues values = entity.getData(ModAttachmentTypes.HALLOWED_VALUES);

            values.removeStack(stack);

            if (values.isEmpty()) {
                entity.removeData(ModAttachmentTypes.HALLOWED_VALUES);
            }
        }
    }
}
