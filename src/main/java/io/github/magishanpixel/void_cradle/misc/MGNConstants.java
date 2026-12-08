package io.github.magishanpixel.void_cradle.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.bernie.geckolib.constant.dataticket.DataTicket;

public class MGNConstants {
    public static final String MOD_ID = "void_cradle";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static ResourceLocation newId(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }

    public static class DamageTypes {
        public static final ResourceKey<DamageType> VOID_STRIKE = dmgOf("void_strike");
        public static final ResourceKey<DamageType> COLLAPSE = dmgOf("collapse");
        public static final ResourceKey<DamageType> PLASMA_BULLET = dmgOf("plasma_bullet");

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

    public static class VoidCradleFeature {
        public static final ResourceKey<ConfiguredFeature<?,?>> CONFIGURED_FEATURE = ResourceKey.create(Registries.CONFIGURED_FEATURE, newId("void_cradle"));
        public static final ResourceKey<PlacedFeature> PLACED_FEATURE = ResourceKey.create(Registries.PLACED_FEATURE, newId("void_cradle"));
        public static final ResourceKey<ConfiguredFeature<?,?>> SINGLE_CONFIGURED_FEATURE = ResourceKey.create(Registries.CONFIGURED_FEATURE, newId("single_void_cradle"));
        public static final ResourceKey<PlacedFeature> SINGLE_PLACED_FEATURE = ResourceKey.create(Registries.PLACED_FEATURE, newId("single_void_cradle"));
        public static final ResourceKey<BiomeModifier> BIOME_MODIFIER_END = ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, newId("void_cradle_end"));
        public static final ResourceKey<BiomeModifier> BIOME_MODIFIER_OVERWORLD = ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, newId("void_cradle_overworld"));
    }


}
