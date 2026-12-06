package io.github.magishanpixel.void_cradle.item;

import com.google.common.collect.ImmutableList;
import io.github.magishanpixel.void_cradle.attachmenttype.VoidValues;
import io.github.magishanpixel.void_cradle.client.renderer.item.VoidItemRenderer;
import io.github.magishanpixel.void_cradle.config.VoidItemValues;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.init.ModDataComponents;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import io.github.magishanpixel.void_cradle.misc.VoidTooltip;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class VoidItem extends Item implements ICurioItem, GeoItem {
    private final VoidAbilities.Conditions condition;
    private final VoidAbilities.Ability ability;
    private final Supplier<Integer> maxStack;

    private static final int TOOLTIP_COL = 0xe5cb3b;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String modelName;

    public VoidItem(Properties properties, VoidAbilities.Conditions condition, VoidAbilities.Ability ability, String model, Supplier<Integer> maxStack) {
        super(properties);
        this.condition = condition;
        this.ability = ability;
        this.modelName = model;
        this.maxStack = maxStack;
    }

    @Override
    public Component getName(ItemStack stack) {
        int currStack = stack.get(ModDataComponents.STACKING);
        int absoluteStack = currStack + 1;
        return Component.translatable(this.getDescriptionId(stack))
                .append(currStack > 0 ? Component.literal( " (" + absoluteStack + ")").withStyle((absoluteStack >= getMaxStack() && !VoidItemValues.isAllowStackInfinitely()) ? ChatFormatting.YELLOW : ChatFormatting.DARK_GRAY) : Component.empty());
    }

    public String getModelName() {
        return this.modelName;
    }

    public VoidAbilities.Conditions getHallowedCondition() {
        return this.condition;
    }

    public VoidAbilities.Ability getAbility() {
        return this.ability;
    }

    public int getMaxStack() {
        return this.maxStack.get();
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        ICurioItem.super.onEquip(slotContext, prevStack, stack);

        LivingEntity entity = slotContext.entity();

        VoidValues values = entity.getData(ModAttachmentTypes.VOID_VALUES);

        values.insertStack(stack);

        if (!entity.hasData(ModAttachmentTypes.VOID_VALUES)) {
            entity.setData(ModAttachmentTypes.VOID_VALUES, values);
        }
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        ICurioItem.super.onUnequip(slotContext, newStack, stack);

        LivingEntity entity = slotContext.entity();

        if (entity.hasData(ModAttachmentTypes.VOID_VALUES)) {
            VoidValues values = entity.getData(ModAttachmentTypes.VOID_VALUES);

            values.removeStack(stack);

            if (values.isEmpty()) {
                entity.removeData(ModAttachmentTypes.VOID_VALUES);
            }
        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private VoidItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null)
                    this.renderer = new VoidItemRenderer();

                return this.renderer;
            }
        });
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> comps, TooltipFlag tooltipFlag) {
        int currStack = stack.get(ModDataComponents.STACKING);

        if (stack.is(ModItems.WEEPING_FUNGUS.get())) {
            comps.add(Component.translatable("item.void_cradle.weeping_fungus.tooltip1", createStackInfo(
                    VoidItemValues.getWeepingFungusBaseHearts(),
                    VoidItemValues.getWeepingFungusAdds(),
                    currStack,
                    false,
                    true
            )).withStyle(ChatFormatting.GRAY));
        } else if (stack.is(ModItems.NEEDLETICK.get())) {
            comps.add(Component.translatable("item.void_cradle.needletick.tooltip1", createStackInfo(
                    VoidItemValues.getNeedletickBaseChance(),
                    VoidItemValues.getNeedletickAdds(),
                    currStack,
                    true,
                    false
            ), Component.literal("50%").withStyle(v -> v.withColor(TOOLTIP_COL))).withStyle(ChatFormatting.GRAY));
            comps.add(Component.translatable("item.void_cradle.needletick.tooltip2").withStyle(ChatFormatting.GRAY));
        } else if (stack.is(ModItems.PLASMA_SHRIMP.get())) {
            comps.add(Component.translatable("item.void_cradle.plasma_shrimp.tooltip1").withStyle(ChatFormatting.GRAY));
            comps.add(Component.translatable("item.void_cradle.plasma_shrimp.tooltip2", createStackInfo(
                    VoidItemValues.getPlasmaShrimpBaseDamage(),
                    VoidItemValues.getPlasmaShrimpAdds(),
                    currStack,
                    true,
                    false
            )).withStyle(ChatFormatting.GRAY));

            comps.add(Component.translatable("item.void_cradle.plasma_shrimp.tooltip3"));
        } else if (stack.is(ModItems.POLYLUTE.get())) {
            comps.add(Component.translatable("item.void_cradle.polylute.tooltip1",
                    Component.literal("25%").withStyle(v -> v.withColor(TOOLTIP_COL)),
                    Component.literal(VoidItemValues.getPolyluteBaseDamage() + "%").withStyle(v -> v.withColor(TOOLTIP_COL))
                    ).withStyle(ChatFormatting.GRAY));
            comps.add(Component.translatable("item.void_cradle.polylute.tooltip2", createStackInfo(
                    VoidItemValues.getPolyluteBaseStrike(),
                    VoidItemValues.getPolyluteAdds(),
                    currStack,
                    false,
                    false
            )).withStyle(ChatFormatting.GRAY));
        } else if (stack.is(ModItems.SAFER_SPACES.get())) {
            comps.add(Component.translatable("item.void_cradle.safer_spaces.tooltip1").withStyle(ChatFormatting.GRAY));
            comps.add(Component.translatable("item.void_cradle.safer_spaces.tooltip2", Component.literal( "" + ((int) Math.floor(MGNUtils.calcSaferSpaces(currStack))) ).withStyle(v -> v.withColor(0x95cde5))).withStyle(ChatFormatting.GRAY));
        }


    }

    public static Component createStackInfo(double minStack, double addStack, int currStack, boolean isPercentage, boolean asDouble) {
        String strPercent = isPercentage ? "%" : "";

        MutableComponent stackComp;

        String strNum;
        String strAdds;
        String strTotals;

        if (asDouble) {
            strNum = String.valueOf(minStack);
            strAdds = String.valueOf(addStack);
            strTotals = String.valueOf(minStack + (addStack * currStack));
        } else {
            strNum = String.valueOf((int) minStack);
            strAdds = String.valueOf((int) addStack);
            strTotals = String.valueOf((int) (minStack + (addStack * currStack)));
        }

        if (!Screen.hasShiftDown()) {
            stackComp = Component.literal(strNum + strPercent).withStyle(v -> v.withColor(TOOLTIP_COL));
            stackComp.append(Component.literal(" (+" + strAdds + strPercent + " ").withStyle(ChatFormatting.DARK_GRAY));
            stackComp.append(Component.translatable("item.void_cradle.voiditems.perstack").withStyle(ChatFormatting.DARK_GRAY));
            stackComp.append(Component.literal(")").withStyle(ChatFormatting.DARK_GRAY));
        } else {
            stackComp = Component.literal(strTotals + strPercent).withStyle(v -> v.withColor(TOOLTIP_COL));
        }

        return stackComp;
    }
}
