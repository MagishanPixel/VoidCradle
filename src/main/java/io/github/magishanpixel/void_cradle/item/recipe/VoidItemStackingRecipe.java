package io.github.magishanpixel.void_cradle.item.recipe;

import io.github.magishanpixel.void_cradle.config.VoidItemValues;
import io.github.magishanpixel.void_cradle.init.ModCustomRecipes;
import io.github.magishanpixel.void_cradle.init.ModDataComponents;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.item.VoidItem;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class VoidItemStackingRecipe extends CustomRecipe {
    public VoidItemStackingRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack frstStack = ItemStack.EMPTY;
        ItemStack scndStack = ItemStack.EMPTY;

        if (!VoidItemValues.isAllowStack()) {
            return false;
        }

        for (int i = 0; i < input.size(); ++i) {
            ItemStack targStack = input.getItem(i);

            if (!targStack.isEmpty()) {
                if (targStack.is(ModTags.VOID_ITEMS)) {
                    if (frstStack.isEmpty()) {
                        frstStack = targStack;
                    } else {
                        if (scndStack.isEmpty()) {
                            if (frstStack.is(targStack.getItem())) {
                                scndStack = targStack;
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }

        }

        Item targItem = frstStack.getItem();

        if (!frstStack.isEmpty() && !scndStack.isEmpty()) {
            if (targItem instanceof VoidItem voidItem) {
                int maxStack = voidItem.getMaxStack();
                return (frstStack.get(ModDataComponents.STACKING) + scndStack.get(ModDataComponents.STACKING) + 2 <= maxStack) || VoidItemValues.isAllowStackInfinitely();
            }
        }

        return false;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider provider) {
        ItemStack frstStack = ItemStack.EMPTY;
        ItemStack scndStack = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); ++i) {
            ItemStack targStack = input.getItem(i);

            if (!targStack.isEmpty()) {
                if (targStack.is(ModTags.VOID_ITEMS)) {
                    if (frstStack.isEmpty()) {
                        frstStack = targStack;
                    } else {
                        if (scndStack.isEmpty()) {
                            if (frstStack.is(targStack.getItem())) {
                                scndStack = targStack;
                            } else {
                                return ItemStack.EMPTY;
                            }
                        } else {
                            return ItemStack.EMPTY;
                        }
                    }
                } else {
                    return ItemStack.EMPTY;
                }
            }

        }

        Item targItem = frstStack.getItem();

        if (!frstStack.isEmpty() && !scndStack.isEmpty()) {
            if (targItem instanceof VoidItem voidItem) {
                int maxStack = voidItem.getMaxStack();

                if ((frstStack.get(ModDataComponents.STACKING) + scndStack.get(ModDataComponents.STACKING) + 2 <= maxStack) || VoidItemValues.isAllowStackInfinitely()) {
                    ItemStack resStack = frstStack.copy();
                    resStack.set(ModDataComponents.STACKING, frstStack.get(ModDataComponents.STACKING) + scndStack.get(ModDataComponents.STACKING) + 1);

                    return resStack;
                }
            }
        }

        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModCustomRecipes.VOID_ITEM_STACKING.get();
    }
}
