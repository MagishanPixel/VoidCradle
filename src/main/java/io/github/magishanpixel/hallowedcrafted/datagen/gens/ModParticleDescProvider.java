package io.github.magishanpixel.hallowedcrafted.datagen.gens;

import io.github.magishanpixel.hallowedcrafted.init.ModParticles;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.ParticleDescriptionProvider;

public class ModParticleDescProvider extends ParticleDescriptionProvider {
    public ModParticleDescProvider(PackOutput output, ExistingFileHelper fileHelper) {
        super(output, fileHelper);
    }

    @Override
    protected void addDescriptions() {
        spriteSet(ModParticles.BLIGHT_SPORE.get(), MGNConstants.newId("blight_spore"), 4, false);
        sprite(ModParticles.SOUL_BRAND.get(), MGNConstants.newId("soul_brand"));
        spriteSet(ModParticles.NIGHTMARE_DEMON_EXPLODE.get(), MGNConstants.newId("nightmare_demon_explode"), 5, false);
    }
}
