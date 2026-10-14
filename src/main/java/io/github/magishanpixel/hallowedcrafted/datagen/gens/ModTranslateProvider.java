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

        add("itemGroup.hallowedcrafted", "Hallowed Crafted");
    }
}
