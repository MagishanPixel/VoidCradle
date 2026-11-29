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
        spriteSet(ModParticles.PLASMA_BULLET_TRAIL.get(), MGNConstants.newId("plasma_bullet_trail"), 4, false);
        spriteSet(ModParticles.VOID_CRADLE_EXPLOSION.get(), MGNConstants.newId("void_cradle_explode"), 7, false);
        spriteSet(ModParticles.VOID_CRADLE_DUST.get(), MGNConstants.newId("void_cradle_dust"), 5, false);
        spriteSet(ModParticles.VOID_STRIKE.get(), MGNConstants.newId("void_strike"), 6, false);
        spriteSet(ModParticles.PLASMA_BULLET_HIT.get(), MGNConstants.newId("plasma_bullet_hit"), 4, false);
        spriteSet(ModParticles.COLLAPSE.get(), MGNConstants.newId("collapse"));
        spriteSet(ModParticles.COLLAPSE_SCATTERING.get(), MGNConstants.newId("collapse_scattering"), 3, false);
        spriteSet(ModParticles.STALK_BALLON_POPPED.get(), MGNConstants.newId("stalk_ballon_popped"), 5, false);
    }
}
