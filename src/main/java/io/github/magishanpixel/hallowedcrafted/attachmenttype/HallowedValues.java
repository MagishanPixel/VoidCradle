package io.github.magishanpixel.hallowedcrafted.attachmenttype;

import io.github.magishanpixel.hallowedcrafted.item.HallowedItem;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedTags;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.world.item.ItemStack;

import java.util.*;
import java.util.function.Consumer;

public class HallowedValues {
    private final HashMap<HallowedAbilities.Conditions, List<ItemStack>> mapValues = new HashMap<>();

    public void insertStack(ItemStack stack) {
        if (stack.getItem() instanceof HallowedItem item) {
            mapValues.computeIfAbsent(item.getHallowedCondition(), v -> new ArrayList<>()).add(stack);
        }
    }

    public void removeStack(ItemStack stack) {
        if (stack.getItem() instanceof HallowedItem item) {
            HallowedAbilities.Conditions condition = item.getHallowedCondition();

            if (mapValues.containsKey(condition)) {
                List<ItemStack> l = mapValues.get(condition);

                l.removeIf(v -> ItemStack.matches(v, stack));

                if (l.isEmpty()) {
                    mapValues.remove(condition);
                }
            }
        }
    }

    public boolean isEmpty(HallowedAbilities.Conditions conditions) {
        return !mapValues.containsKey(conditions);
    }

    public boolean isEmpty() {
        return mapValues.isEmpty();
    }

    public interface AbilityIteration {
        void v(ItemStack selfStack, HallowedAbilities.Ability ability);
    }

    public void iterate(HallowedAbilities.Conditions condition, AbilityIteration abilityConsumer) {
        if (mapValues.containsKey(condition)) {

            Iterator<ItemStack> iterator = mapValues.get(condition).iterator();

            // Worried about memory usage though
            HashSet<HallowedAbilities.Ability> set = null;

            while (iterator.hasNext()) {
                ItemStack stack = iterator.next();
                MGNConstants.LOGGER.info(stack.toString());

                if (stack.getItem() instanceof HallowedItem item) {
                    HallowedAbilities.Ability ability = item.getAbility();

                    boolean allowTrig = set == null;

                    if (!allowTrig) {
                        MGNConstants.LOGGER.info("we");
                        allowTrig = !set.contains(ability);
                    }

                    if (allowTrig) {
                        MGNConstants.LOGGER.info("trig");
                        abilityConsumer.v(stack, ability);
                        if (set == null) {
                            set = new HashSet<>();
                        }
                        set.add(ability);
                    }

                }

            }


        }
    }

    public List<ItemStack> fetchStacks(HallowedAbilities.Conditions condition) {
        return mapValues.get(condition);
    }

    public boolean hasCondition(HallowedAbilities.Conditions conditions) {
        return mapValues.containsKey(conditions);
    }

}
