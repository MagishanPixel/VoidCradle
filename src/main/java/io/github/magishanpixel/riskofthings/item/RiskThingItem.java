package io.github.magishanpixel.riskofthings.item;

import io.github.magishanpixel.riskofthings.attachmenttype.RiskValues;
import io.github.magishanpixel.riskofthings.init.ModAttachmentTypes;
import io.github.magishanpixel.riskofthings.misc.RiskAbilities;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

// The name previously was HallowedItem which the name makes sense
// Then I renamed the mod and I had no idea what should I rename it for this class for not feeling weird... "RiskThing"??!
public class RiskThingItem extends Item implements ICurioItem {
    private final RiskAbilities.Conditions condition;
    private final RiskAbilities.Ability ability;

    public RiskThingItem(Properties properties, RiskAbilities.Conditions condition, RiskAbilities.Ability ability) {
        super(properties);
        this.condition = condition;
        this.ability = ability;
    }

    public RiskAbilities.Conditions getHallowedCondition() {
        return this.condition;
    }

    public RiskAbilities.Ability getAbility() {
        return this.ability;
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        ICurioItem.super.onEquip(slotContext, prevStack, stack);

        LivingEntity entity = slotContext.entity();

        RiskValues values = entity.getData(ModAttachmentTypes.ABILITY_VALUES);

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
            RiskValues values = entity.getData(ModAttachmentTypes.ABILITY_VALUES);

            values.removeStack(stack);

            if (values.isEmpty()) {
                entity.removeData(ModAttachmentTypes.ABILITY_VALUES);
            }
        }
    }
}
