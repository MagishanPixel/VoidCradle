package io.github.magishanpixel.riskofthings.datagen.gens;

import io.github.magishanpixel.riskofthings.init.ModItems;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModLootableProvider implements LootTableSubProvider {
    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
        consumer.accept(MGNConstants.LootTables.VOID_CRADLE,
                LootTable.lootTable()
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.CORPSE_LILY))
                                .add(LootItem.lootTableItem(ModItems.NIGHTMARE_DEMON))
                        )
        );
    }
}
