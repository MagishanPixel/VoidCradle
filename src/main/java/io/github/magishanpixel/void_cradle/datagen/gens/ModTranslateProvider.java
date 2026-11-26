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
        addItem(ModItems.ENCRUSTED_KEY, "Encrusted Key");

        add("itemGroup.void_cradle", "Void Cradle");

        add("item.void_cradle.voiditems.perstack", "per stack");
        add("item.void_cradle.polylute.tooltip1", "25% chance to void strike for 20% damage");
        add("item.void_cradle.polylute.tooltip2", "up to");
        add("item.void_cradle.polylute.tooltip3", "times");
    }
}
