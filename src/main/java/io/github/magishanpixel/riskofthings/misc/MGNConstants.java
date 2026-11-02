package io.github.magishanpixel.riskofthings.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.storage.loot.LootTable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.bernie.geckolib.constant.dataticket.DataTicket;

public class MGNConstants {
    public static final String MOD_ID = "risk_of_things";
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

    public static class LootTables {
        public static final ResourceKey<LootTable> VOID_CRADLE = lootOf("void_cradle");

        private static ResourceKey<LootTable> lootOf(String name) {
            return ResourceKey.create(Registries.LOOT_TABLE, newId(name));
        }
    }

    public static class DatTickets {
        public static final DataTicket<Double> LAST_TICKED = new DataTicket<>("last_ticked", Double.class);
        public static final DataTicket<Integer> STAGE_ANIM = new DataTicket<>("stage_anim", Integer.class);
    }
}
