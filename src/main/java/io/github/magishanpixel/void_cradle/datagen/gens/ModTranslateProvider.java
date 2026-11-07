package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModTranslateProvider extends LanguageProvider {
    public ModTranslateProvider(PackOutput output) {
        super(output, MGNConstants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(ModItems.POLYLUTE, "Polylute");
        addItem(ModItems.PLASMA_SHRIMP, "Plasma Shrimp");
        addItem(ModItems.NEEDLETICK, "Needletick");
        addItem(ModItems.SAFER_SPACES, "Safer Spaces");
        addItem(ModItems.WEEPING_FUNGUS, "Weeping Fungus");
        addItem(ModItems.VOIDSENT_FLAME, "Voidsent Flame");
        addItem(ModItems.ENCRUSTED_KEY, "Encrusted Key");


        add("itemGroup.void_cradle", "Void Cradle");
    }
}
