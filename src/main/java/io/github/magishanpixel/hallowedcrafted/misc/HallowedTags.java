package io.github.magishanpixel.hallowedcrafted.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class HallowedTags {
    public static final TagKey<Item> HALLOWED_ITEMS = of("hallowed_items");

    public static TagKey<Item> of(String name) {
        return TagKey.create(Registries.ITEM, MGNConstants.newId(name));
    }
}
