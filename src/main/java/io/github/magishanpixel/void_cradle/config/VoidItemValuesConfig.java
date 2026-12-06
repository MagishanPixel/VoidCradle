package io.github.magishanpixel.void_cradle.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class VoidItemValuesConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ALLOW_STACK = BUILDER
            .comment("Allow void items to be stacked")
            .define("allowStack", true);

    public static final ModConfigSpec.BooleanValue ALLOW_STACK_INFINITELY = BUILDER
            .comment("Allow void items to be stacked without limit (not recommended for Polylute btw)")
            .define("allowNoLimit", false);

    public static final ModConfigSpec.IntValue PLASMA_SHRIMP_ADDS = BUILDER
            .comment("Plasma Shrimp damage percentage adds per stack")
            .defineInRange("plasmaShrimpAdds", 5, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue POLYLUTE_ADDS = BUILDER
            .comment("Polylute void strike adds per stack")
            .defineInRange("polyluteStrikes", 2, 1, 10);

    public static final ModConfigSpec.IntValue NEEDLETICK_ADDS = BUILDER
            .comment("Needletick chance percentage adds per stack")
            .defineInRange("needletickAdds", 5, 1, 100);

    public static final ModConfigSpec.DoubleValue WEEPING_FUNGUS_ADDS = BUILDER
            .comment("How many hearts adds per stack from Weeping Fungus")
            .defineInRange("weepingFungusAdds", 0.2d, 0.1d, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue PLASMA_SHRIMP_BASE_DAMAGE = BUILDER
            .comment("Plasma Shrimp base damage")
            .defineInRange("plasmaShrimpBaseDmg", 40, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue POLYLUTE_BASE_DAMAGE = BUILDER
            .comment("Polylute damage percentage")
            .defineInRange("polyluteDmg", 20, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue POLYLUTE_BASE_CHANCE = BUILDER
            .comment("Polylute chance to strike")
            .defineInRange("polyluteChance", 25, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue POLYLUTE_BASE_STRIKE = BUILDER
            .comment("Polylute base void strikes")
            .defineInRange("polyluteBaseStrikes", 3, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue SAFER_SPACES_BASE_COOLDOWN = BUILDER
            .comment("Polylute base void strikes")
            .defineInRange("saferSpacesBaseCooldown", 20, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue NEEDLETICK_BASE_CHANCE = BUILDER
            .comment("Needletick base chance")
            .defineInRange("needletickBaseChance", 10, 1,100);

    public static final ModConfigSpec.DoubleValue WEEPING_FUNGUS_BASE_HEARTS = BUILDER
            .comment("Weeping Fungus base healing")
            .defineInRange("weepingFungusBaseHearts", 0.2d, 0.2d, 10d);

    public static final ModConfigSpec.IntValue PLASMA_SHRIMP_MAX_STACK = BUILDER
            .comment("Plasma Shrimp max stack")
            .defineInRange("plasmaShrimpMaxStack", 8, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue POLYLUTE_MAX_STACK = BUILDER
            .comment("Polylute max stack")
            .defineInRange("polyluteMaxStack", 5, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue SAFER_SPACES_MAX_STACK = BUILDER
            .comment("Safer Spaces max stack")
            .defineInRange("saferSpacesMaxStack", 20, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue WEEPING_FUNGUS_MAX_STACK = BUILDER
            .comment("Weeping Fungus max stack")
            .defineInRange("weepingFungusMaxStack", 5, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue NEEDLETICK_MAX_STACK = BUILDER
            .comment("Needletick max stack")
            .defineInRange("needletickMaxStack", 8, 1, Integer.MAX_VALUE);

    public static void init() {

    }

    public static final ModConfigSpec SPEC = BUILDER.build();
}
