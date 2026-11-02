package io.github.magishanpixel.void_cradle.item;

import io.github.magishanpixel.void_cradle.attachmenttype.VoidValues;
import io.github.magishanpixel.void_cradle.client.renderer.item.VoidItemRenderer;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class VoidItem extends Item implements ICurioItem, GeoItem {
    private final VoidAbilities.Conditions condition;
    private final VoidAbilities.Ability ability;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private final String modelName;

    public VoidItem(Properties properties, VoidAbilities.Conditions condition, VoidAbilities.Ability ability, String model) {
        super(properties);
        this.condition = condition;
        this.ability = ability;
        this.modelName = model;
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
}
