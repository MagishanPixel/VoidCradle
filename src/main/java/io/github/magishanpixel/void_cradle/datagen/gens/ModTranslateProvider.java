package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.init.ModBlocks;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.init.ModMobEffects;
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

        addBlock(ModBlocks.VOID_CRADLE, "Void Cradle");
        addBlock(ModBlocks.VOID_STALK_BALLOON, "Void Stalk Balloon");
        addBlock(ModBlocks.VOID_STALK_STEM, "Void Stalk Stem");

        add("effect.void_cradle.weeping_fungus", "Weeping Fungus");
        add("itemGroup.void_cradle", "Void Cradle");
        add("config.jade.plugin_void_cradle.void_cradle_id", "Void Cradle");
        add("item.void_cradle.safer_spaces.bubble_recharged","Bubble shield recharged!");

        add("item.void_cradle.voiditems.perstack", "per stack");
        add("item.void_cradle.polylute.tooltip1", "%1$s chance to void strike for %2$s damage");
        add("item.void_cradle.polylute.tooltip2", "up to %1$s times.");

        add("item.void_cradle.needletick.tooltip1", "%1$s chance to collapse an mob for %2$s damage.");
        add("item.void_cradle.needletick.tooltip2", "Collapse damage can stack.");

        add("item.void_cradle.safer_spaces.tooltip1", "Blocks incoming damage once.");
        add("item.void_cradle.safer_spaces.tooltip2", "Recharges after %d seconds.");

        add("item.void_cradle.plasma_shrimp.tooltip1", "While full health, Hitting an mob");
        add("item.void_cradle.plasma_shrimp.tooltip2", "fire void missile that deals %d damage.");

        add("item.void_cradle.encrusted_key.tooltip1", "Can be used on Void Cradle containing a choice between 3 Void Items");

        add("item.void_cradle.weeping_fungus.tooltip1", "Heals %d heart every second while sprinting.");
        add("sound.void_cradle.stalk_ballon_pop", "Void Ballon Popped");
        add("sound.void_cradle.bubble_shield", "Bubble Shield Breaks");

    }
}
