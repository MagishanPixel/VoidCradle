package io.github.magishanpixel.hallowedcrafted.datagen.gens;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.SanguineChaliceValue;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedTags;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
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
                .addOptional(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED.location())
                .addOptional(MGNConstants.DamageTypes.NIGHTMARE_DEMON_EXPLODE.location())
                .addOptional(MGNConstants.DamageTypes.BLIGHT.location())
                .addOptional(MGNConstants.DamageTypes.STAINED_SCIMITAR.location())
        ;

        tag(DamageTypeTags.BYPASSES_SHIELD)
                .addOptional(MGNConstants.DamageTypes.BLIGHT.location())
                .addOptional(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED.location());
        tag(DamageTypeTags.BYPASSES_ARMOR)
                .addOptional(MGNConstants.DamageTypes.BLIGHT.location())
                .addOptional(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED.location());

        tag(DamageTypeTags.BYPASSES_COOLDOWN)
                .addOptional(MGNConstants.DamageTypes.NIGHTMARE_DEMON_EXPLODE.location())
                .addOptional(MGNConstants.DamageTypes.SANGUINE_CHALICE_BLEED.location())
                .addOptional(MGNConstants.DamageTypes.STAINED_SCIMITAR.location())
        ;

        tag(HallowedTags.IS_MELEE_ATTACK)
                .add(DamageTypes.MOB_ATTACK)
                .add(DamageTypes.MOB_ATTACK_NO_AGGRO)
                .add(DamageTypes.PLAYER_ATTACK)
        ;
    }
}
