package io.github.magishanpixel.riskofthings.attachmenttype;

import io.github.magishanpixel.riskofthings.item.RiskThingItem;
import io.github.magishanpixel.riskofthings.misc.RiskAbilities;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.minecraft.world.item.ItemStack;

import java.util.*;

// The name was "HallowedValues" but now it's RiskValues... I dunno man, Ever since I changed mod name Hallowed Crated -> Risk Of Things feels weird now.
public class RiskValues {
    private final HashMap<RiskAbilities.Conditions, List<ItemStack>> mapValues = new HashMap<>();

    public void insertStack(ItemStack stack) {
        if (stack.getItem() instanceof RiskThingItem item) {
            mapValues.computeIfAbsent(item.getHallowedCondition(), v -> new ArrayList<>()).add(stack);
        }
    }

    public void removeStack(ItemStack stack) {
        if (stack.getItem() instanceof RiskThingItem item) {
            RiskAbilities.Conditions condition = item.getHallowedCondition();

            if (mapValues.containsKey(condition)) {
                List<ItemStack> l = mapValues.get(condition);

                l.removeIf(v -> ItemStack.matches(v, stack));

                if (l.isEmpty()) {
                    mapValues.remove(condition);
                }
            }
        }
    }

    public boolean isEmpty(RiskAbilities.Conditions conditions) {
        return !mapValues.containsKey(conditions);
    }

    public boolean isEmpty() {
        return mapValues.isEmpty();
    }

    public interface AbilityIteration {
        void v(ItemStack selfStack, RiskAbilities.Ability ability);
    }

    public void iterate(RiskAbilities.Conditions condition, AbilityIteration abilityConsumer) {
        if (mapValues.containsKey(condition)) {

            Iterator<ItemStack> iterator = mapValues.get(condition).iterator();

            // Worried about memory usage though
            HashSet<RiskAbilities.Ability> set = null;

            while (iterator.hasNext()) {
                ItemStack stack = iterator.next();
                MGNConstants.LOGGER.info(stack.toString());

                if (stack.getItem() instanceof RiskThingItem item) {
                    RiskAbilities.Ability ability = item.getAbility();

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

    public List<ItemStack> fetchStacks(RiskAbilities.Conditions condition) {
        return mapValues.get(condition);
    }

    public boolean hasCondition(RiskAbilities.Conditions conditions) {
        return mapValues.containsKey(conditions);
    }

}
