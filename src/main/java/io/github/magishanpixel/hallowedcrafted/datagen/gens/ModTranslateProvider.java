package io.github.magishanpixel.hallowedcrafted.datagen.gens;

import io.github.magishanpixel.hallowedcrafted.init.ModItems;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModTranslateProvider extends LanguageProvider {
    public ModTranslateProvider(PackOutput output) {
        super(output, MGNConstants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(ModItems.INFERNAL_MARK, "Infernal Mark");
        addItem(ModItems.DREAM_CRUCIBLE, "Dream Crucible");
        addItem(ModItems.SANGUINE_CHALICE, "Sanguine Chalice");
        addItem(ModItems.NIGHTMARE_DEMON, "Nightmare Demon");

        add("itemGroup.hallowedcrafted", "Hallowed Crafted");
    }
}
