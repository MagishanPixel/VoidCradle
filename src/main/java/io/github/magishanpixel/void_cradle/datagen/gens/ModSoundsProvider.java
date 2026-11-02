package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.init.ModSoundEvents;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class ModSoundsProvider extends SoundDefinitionsProvider {
    public ModSoundsProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, MGNConstants.MOD_ID, helper);
    }

    @Override
    public void registerSounds() {

    }

    private static String createSub(String str) {
        return "sound." + MGNConstants.MOD_ID + "." + str;
    }
}
