package io.github.magishanpixel.void_cradle.datagen.gens;

import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.function.BiConsumer;

public class ModLootableProvider implements LootTableSubProvider {
    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
        consumer.accept(MGNConstants.LootTables.VOID_CRADLE,
                LootTable.lootTable()
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.POLYLUTE))
                                .add(LootItem.lootTableItem(ModItems.ENCRUSTED_KEY))
                                .add(LootItem.lootTableItem(ModItems.NEEDLETICK))
                                .add(LootItem.lootTableItem(ModItems.SAFER_SPACES))
                                .add(LootItem.lootTableItem(ModItems.WEEPING_FUNGUS))
                                .add(LootItem.lootTableItem(ModItems.VOIDSENT_FLAME))
                        )
        );
    }
}
