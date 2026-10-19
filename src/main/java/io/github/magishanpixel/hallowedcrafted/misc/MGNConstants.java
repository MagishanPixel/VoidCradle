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
        public static final ResourceKey<DamageType> SANGUINE_CHALICE_BLEED = ResourceKey.create(Registries.DAMAGE_TYPE, newId("sanguine_chalice_bleed"));
        public static final ResourceKey<DamageType> NIGHTMARE_DEMON_EXPLODE = ResourceKey.create(Registries.DAMAGE_TYPE, newId("nightmare_demon_explode"));
        public static final ResourceKey<DamageType> STAINED_SCIMITAR = ResourceKey.create(Registries.DAMAGE_TYPE, newId("stained_scimitar"));

        private static ResourceKey<DamageType> dmgOf(String name) {
            return ResourceKey.create(Registries.DAMAGE_TYPE, newId(name));
        }
    }
}
