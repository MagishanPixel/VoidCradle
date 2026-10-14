package io.github.magishanpixel.hallowedcrafted.datagen.gens;
import io.github.magishanpixel.hallowedcrafted.init.ModItems;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedTags;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends IntrinsicHolderTagsProvider<Item> {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, Registries.ITEM, lookupProvider, (v) -> v.builtInRegistryHolder().key(), MGNConstants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(HallowedTags.HALLOWED_ITEMS).add(ModItems.INFERNAL_MARK.asItem());

        tag(CuriosTags.CURIO)
                .add(ModItems.INFERNAL_MARK.asItem())
                .add(ModItems.DREAM_CRUCIBLE.asItem())
                .add(ModItems.SANGUINE_CHALICE.asItem())
        ;
    }
}
