package io.github.magishanpixel.riskofthings.mixin;

import io.github.magishanpixel.riskofthings.attachmenttype.RiskValues;
import io.github.magishanpixel.riskofthings.init.ModAttachmentTypes;
import io.github.magishanpixel.riskofthings.item.HallowedItem;
import io.github.magishanpixel.riskofthings.misc.RiskAbilities;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ServerItemCooldowns;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Iterator;
import java.util.List;

@Mixin(ServerItemCooldowns.class)
public class ItemCooldownMixin {


    @Inject(method = "onCooldownStarted", at = @At("TAIL"))
    private void onCooldownsAdded(Item item, int ticks, CallbackInfo ci) {
        ServerPlayer plr = ((ItemCooldownAccessor) this).fetchPlr();
        if (plr.hasData(ModAttachmentTypes.HALLOWED_VALUES)) {
            RiskValues values = plr.getData(ModAttachmentTypes.HALLOWED_VALUES);

            if (values.hasCondition(RiskAbilities.Conditions.ON_COOLDOWN)) {
                List<ItemStack> list = values.fetchStacks(RiskAbilities.Conditions.ON_COOLDOWN);

                if (!list.isEmpty()) {
                    Iterator<ItemStack> iterator = list.iterator();
                    while (iterator.hasNext()) {
                        ItemStack selfStack = iterator.next();

                        if (selfStack.getItem() instanceof HallowedItem hallowedItem) {
                            if (hallowedItem.getAbility() instanceof RiskAbilities.OnCooldown ability) {
                                if (ability.trigAbility(plr, selfStack)) {
                                    ItemCooldowns self = (ItemCooldowns) (Object) this;

                                    self.removeCooldown(item);

                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }



}
