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
        add(MGNConstants.newId("bubble_shield"), SoundDefinition.definition()
                .with(
                        sound(MGNConstants.newId("bubble_shield1")),
                        sound(MGNConstants.newId("bubble_shield2")),
                        sound(MGNConstants.newId("bubble_shield3"))
                )
                .subtitle(createSub("bubble_shield"))

        );

        add(MGNConstants.newId("stalk_ballon_pop"), SoundDefinition.definition()
                .with(
                        sound(MGNConstants.newId("stalk_ballon_pop1")),
                        sound(MGNConstants.newId("stalk_ballon_pop2")),
                        sound(MGNConstants.newId("stalk_ballon_pop3"))
                )
                .subtitle(createSub("stalk_ballon_pop"))

        );

    }

    private static String createSub(String str) {
        return "sound." + MGNConstants.MOD_ID + "." + str;
    }
}
