package io.github.magishanpixel.void_cradle.datagen.gens;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.ModTags;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends IntrinsicHolderTagsProvider<Item> {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, Registries.ITEM, lookupProvider, (v) -> v.builtInRegistryHolder().key(), MGNConstants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.VOID_ITEMS)
                .add(ModItems.POLYLUTE.asItem())
                .add(ModItems.PLASMA_SHRIMP.asItem())
                .add(ModItems.NEEDLETICK.asItem())
                .add(ModItems.WEEPING_FUNGUS.asItem())
                .add(ModItems.SAFER_SPACES.asItem())

        ;
    }
}
