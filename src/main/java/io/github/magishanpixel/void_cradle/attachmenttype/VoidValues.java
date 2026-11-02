package io.github.magishanpixel.void_cradle.attachmenttype;

import io.github.magishanpixel.void_cradle.item.VoidItem;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.world.item.ItemStack;

import java.util.*;

// The name was "HallowedValues" but now it's RiskValues... I dunno man, Ever since I changed mod name Hallowed Crated -> Risk Of Things feels weird now.
public class VoidValues {
    private final HashMap<VoidAbilities.Conditions, List<ItemStack>> mapValues = new HashMap<>();

    public void insertStack(ItemStack stack) {
        if (stack.getItem() instanceof VoidItem item) {
            mapValues.computeIfAbsent(item.getHallowedCondition(), v -> new ArrayList<>()).add(stack);
        }
    }

    public void removeStack(ItemStack stack) {
        if (stack.getItem() instanceof VoidItem item) {
            VoidAbilities.Conditions condition = item.getHallowedCondition();

            if (mapValues.containsKey(condition)) {
                List<ItemStack> l = mapValues.get(condition);

                l.removeIf(v -> ItemStack.matches(v, stack));

                if (l.isEmpty()) {
                    mapValues.remove(condition);
                }
            }
        }
    }

    public boolean isEmpty(VoidAbilities.Conditions conditions) {
        return !mapValues.containsKey(conditions);
    }

    public boolean isEmpty() {
        return mapValues.isEmpty();
    }

    public interface AbilityIteration {
        void v(ItemStack selfStack, VoidAbilities.Ability ability);
    }

    public void iterate(VoidAbilities.Conditions condition, AbilityIteration abilityConsumer) {
        if (mapValues.containsKey(condition)) {

            Iterator<ItemStack> iterator = mapValues.get(condition).iterator();

            // Worried about memory usage though
            HashSet<VoidAbilities.Ability> set = null;

            while (iterator.hasNext()) {
                ItemStack stack = iterator.next();
                MGNConstants.LOGGER.info(stack.toString());

                if (stack.getItem() instanceof VoidItem item) {
                    VoidAbilities.Ability ability = item.getAbility();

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

    public List<ItemStack> fetchStacks(VoidAbilities.Conditions condition) {
        return mapValues.get(condition);
    }

    public boolean hasCondition(VoidAbilities.Conditions conditions) {
        return mapValues.containsKey(conditions);
    }

}
