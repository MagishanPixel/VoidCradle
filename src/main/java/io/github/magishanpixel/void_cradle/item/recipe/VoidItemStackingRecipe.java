package io.github.magishanpixel.void_cradle.item.recipe;

import io.github.magishanpixel.void_cradle.init.ModCustomRecipes;
import io.github.magishanpixel.void_cradle.init.ModDataComponents;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.ModTags;
import net.minecraft.core.HolderLookup;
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
        MGNConstants.LOGGER.info("WEE");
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

        return !frstStack.isEmpty() && !scndStack.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider provider) {
        MGNConstants.LOGGER.info("WE");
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

        ItemStack resStack = frstStack.copy();
        resStack.set(ModDataComponents.STACKING, frstStack.get(ModDataComponents.STACKING) + scndStack.get(ModDataComponents.STACKING) + 1);

        return resStack;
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
