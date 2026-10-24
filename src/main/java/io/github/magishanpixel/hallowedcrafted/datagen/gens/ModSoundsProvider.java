package io.github.magishanpixel.hallowedcrafted.datagen.gens;

import io.github.magishanpixel.hallowedcrafted.init.ModSoundEvents;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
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
        add(ModSoundEvents.SOUL_BRANDED.get(), SoundDefinition.definition()
                .with(
                        sound(MGNConstants.newId("soul_branded"))
                ).subtitle(createSub("soul_branded"))
        );
        add(ModSoundEvents.NIGHTMARE_DEMON_EXPLODE.get(), SoundDefinition.definition()
                .with(
                        sound(MGNConstants.newId("nightmare_demon_explode_0")),
                        sound(MGNConstants.newId("nightmare_demon_explode_1"))
                ).subtitle(createSub("nightmare_demon_explode"))
        );
    }

    private static String createSub(String str) {
        return "sound." + MGNConstants.MOD_ID + "." + str;
    }
}
