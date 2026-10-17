package io.github.magishanpixel.hallowedcrafted.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Item;

public class HallowedTags {
    public static final TagKey<Item> HALLOWED_ITEMS = itemOf("hallowed_items");

    // CREDIT: One of Artifacts mod's tags
    public static final TagKey<DamageType> IS_MELEE_ATTACK = dmgOf("is_melee_attack");

    public static TagKey<Item> itemOf(String name) {
        return TagKey.create(Registries.ITEM, MGNConstants.newId(name));
    }

    public static TagKey<DamageType> dmgOf(String name) {
        return TagKey.create(Registries.DAMAGE_TYPE, MGNConstants.newId(name));
    }
}
