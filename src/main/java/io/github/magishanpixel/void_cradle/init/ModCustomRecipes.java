package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.item.recipe.VoidItemStackingRecipe;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCustomRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPES = DeferredRegister.create(Registries.RECIPE_SERIALIZER, MGNConstants.MOD_ID);

    public static final Supplier<RecipeSerializer<VoidItemStackingRecipe>> VOID_ITEM_STACKING = RECIPES.register(
            "void_item_stacking",
            v -> new SimpleCraftingRecipeSerializer<>(VoidItemStackingRecipe::new)
    );

    public static void init(IEventBus bus) {
        RECIPES.register(bus);
    }
}
