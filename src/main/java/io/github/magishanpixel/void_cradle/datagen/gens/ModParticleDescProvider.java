package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.init.ModParticles;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.ParticleDescriptionProvider;

public class ModParticleDescProvider extends ParticleDescriptionProvider {
    public ModParticleDescProvider(PackOutput output, ExistingFileHelper fileHelper) {
        super(output, fileHelper);
    }

    @Override
    protected void addDescriptions() {
    }
}
