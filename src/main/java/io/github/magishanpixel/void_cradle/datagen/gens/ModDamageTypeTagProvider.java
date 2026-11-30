package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageTypes;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModDamageTypeTagProvider extends DamageTypeTagsProvider {
    public ModDamageTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MGNConstants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(DamageTypeTags.NO_KNOCKBACK)
                .addOptional(MGNConstants.DamageTypes.VOID_STRIKE.location())
                .addOptional(MGNConstants.DamageTypes.COLLAPSE.location())
                .addOptional(MGNConstants.DamageTypes.PLASMA_BULLET.location())
        ;

        tag(DamageTypeTags.IS_PROJECTILE)
                .addOptional(MGNConstants.DamageTypes.COLLAPSE.location())
                .addOptional(MGNConstants.DamageTypes.PLASMA_BULLET.location())
        ;

        tag(DamageTypeTags.BYPASSES_COOLDOWN)
                .addOptional(MGNConstants.DamageTypes.VOID_STRIKE.location())
                .addOptional(MGNConstants.DamageTypes.COLLAPSE.location())
                .addOptional(MGNConstants.DamageTypes.PLASMA_BULLET.location())
        ;

        tag(ModTags.IS_MELEE_ATTACK)
                .add(DamageTypes.MOB_ATTACK)
                .add(DamageTypes.MOB_ATTACK_NO_AGGRO)
                .add(DamageTypes.PLAYER_ATTACK)
        ;
    }
}
