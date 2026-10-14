package io.github.magishanpixel.hallowedcrafted.mixin;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.HallowedValues;
import io.github.magishanpixel.hallowedcrafted.init.ModAttachmentTypes;
import io.github.magishanpixel.hallowedcrafted.item.HallowedItem;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.ItemCooldownsModified;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ServerItemCooldowns;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Mixin(ServerItemCooldowns.class)
public class ItemCooldownMixin {


    @Inject(method = "onCooldownStarted", at = @At("TAIL"))
    private void onCooldownsAdded(Item item, int ticks, CallbackInfo ci) {
        ServerPlayer plr = ((ItemCooldownAccessor) this).fetchPlr();
        if (plr.hasData(ModAttachmentTypes.HALLOWED_VALUES)) {
            HallowedValues values = plr.getData(ModAttachmentTypes.HALLOWED_VALUES);

            if (values.hasCondition(HallowedAbilities.Conditions.ON_COOLDOWN)) {
                List<ItemStack> list = values.fetchStacks(HallowedAbilities.Conditions.ON_COOLDOWN);

                if (!list.isEmpty()) {
                    Iterator<ItemStack> iterator = list.iterator();
                    while (iterator.hasNext()) {
                        ItemStack selfStack = iterator.next();

                        if (selfStack.getItem() instanceof HallowedItem hallowedItem) {
                            if (hallowedItem.getAbility() instanceof HallowedAbilities.OnCooldown ability) {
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
