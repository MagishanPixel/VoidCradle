package io.github.magishanpixel.hallowedcrafted.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MGNConstants {
    public static final String MOD_ID = "hallowedcrafted";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static ResourceLocation newId(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }

    public static class DamageTypes {
        public static final ResourceKey<DamageType> SANGUINE_CHALICE_BLEED = dmgOf("sanguine_chalice_bleed");
        public static final ResourceKey<DamageType> NIGHTMARE_DEMON_EXPLODE = dmgOf("nightmare_demon_explode");
        public static final ResourceKey<DamageType> STAINED_SCIMITAR = dmgOf("stained_scimitar");
        public static final ResourceKey<DamageType> BLIGHT = dmgOf("blight");

        private static ResourceKey<DamageType> dmgOf(String name) {
            return ResourceKey.create(Registries.DAMAGE_TYPE, newId(name));
        }
    }
}
