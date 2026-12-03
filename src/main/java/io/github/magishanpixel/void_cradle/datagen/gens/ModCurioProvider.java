package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import top.theillusivec4.curios.api.CuriosDataProvider;

import java.util.concurrent.CompletableFuture;

public class ModCurioProvider extends CuriosDataProvider {
    public ModCurioProvider(PackOutput output, ExistingFileHelper fileHelper, CompletableFuture<HolderLookup.Provider> registries) {
        super(MGNConstants.MOD_ID, output, fileHelper, registries);
    }

    @Override
    public void generate(HolderLookup.Provider registries, ExistingFileHelper fileHelper) {
        createSlot("body").addCosmetic(true).size(1);
        createSlot("belt").addCosmetic(true).size(1);
        createSlot("head").addCosmetic(true).size(1);
        createSlot("necklace").addCosmetic(true).size(1);
        createSlot("charm").addCosmetic(true).size(1);
        createEntities("adding_slot")
                .addEntities(EntityType.PLAYER)
        .addSlots("body","belt","head","necklace","charm");
    }
}
