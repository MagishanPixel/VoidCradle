package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.init.ModBlocks;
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

        addBlock(ModBlocks.VOID_CRADLE, "Void Cradle");
        addBlock(ModBlocks.VOID_STALK_BALLOON, "Void Stalk Balloon");
        addBlock(ModBlocks.VOID_STALK_STEM, "Void Stalk Stem");

        add("itemGroup.void_cradle", "Void Cradle");
        add("config.jade.plugin_void_cradle.void_cradle_id", "Void Cradle");

        add("item.void_cradle.voiditems.perstack", "per stack");
        add("item.void_cradle.polylute.tooltip1", "25% chance to void strike for 20% damage");
        add("item.void_cradle.polylute.tooltip2", "up to");
        add("item.void_cradle.polylute.tooltip3", "times.");

        add("item.void_cradle.needletick.tooltip1", "chance to collapse an mob");
        add("item.void_cradle.needletick.tooltip2", "for 50% damage.");
        add("item.void_cradle.needletick.tooltip3", "Collapse effect can stack");

        add("item.void_cradle.safer_spaces.tooltip1", "Blocks incoming damage once.");
        add("item.void_cradle.safer_spaces.tooltip2", "Recharges after");
        add("item.void_cradle.safer_spaces.seconds", "seconds.");

        add("item.void_cradle.plasma_shrimp.tooltip1", "While full health, Hitting an mob");
        add("item.void_cradle.plasma_shrimp.tooltip2", "fire void missle that deals");
        add("item.void_cradle.plasma_shrimp.tooltip3", "damage.");

        add("item.void_cradle.weeping_fungus.tooltip1", "Heals");
        add("item.void_cradle.weeping_fungus.tooltip2", "heart every second");
        add("item.void_cradle.weeping_fungus.tooltip3", "while sprinting.");

        add("sound.void_cradle.stalk_ballon_pop", "Void Ballon Popped");
        add("sound.void_cradle.bubble_shield", "Bubble Shield Breaks");

    }
}
