package io.github.magishanpixel.hallowedcrafted.init;

import io.github.magishanpixel.hallowedcrafted.item.CorpseLilyItem;
import io.github.magishanpixel.hallowedcrafted.item.DreamCrucibleItem;
import io.github.magishanpixel.hallowedcrafted.item.HallowedItem;
import io.github.magishanpixel.hallowedcrafted.item.TestItem;
import io.github.magishanpixel.hallowedcrafted.misc.HallowedAbilities;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MGNConstants.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MGNConstants.MOD_ID);

    public static final DeferredItem<Item> INFERNAL_MARK = regHallowed("infernal_mark", HallowedAbilities.Conditions.ON_HIT, HallowedAbilities.OnHit.INFERNAL_MARK);
    public static final DeferredItem<Item> SANGUINE_CHALICE = regHallowed("sanguine_chalice", HallowedAbilities.Conditions.ON_HIT, HallowedAbilities.OnHit.SANGUINE_CHALICE);
    public static final DeferredItem<Item> DREAM_CRUCIBLE = ITEMS.registerItem("dream_crucible", p -> new DreamCrucibleItem(p.component(ModDataComponents.LAST_TICKED.get(), -1L)), prop());
    public static final DeferredItem<Item> NIGHTMARE_DEMON = regHallowed("nightmare_demon", HallowedAbilities.Conditions.ON_HIT, HallowedAbilities.OnHit.NIGHTMARE_DEMON);
    public static final DeferredItem<Item> STAINED_SCIMITAR = regHallowed("stained_scimitar", HallowedAbilities.Conditions.ON_HEAL, HallowedAbilities.OnHeal.STAINED_SCIMITAR);
    public static final DeferredItem<Item> TEST_ITEM = ITEMS.registerItem("test_item", TestItem::new, prop());
    public static final DeferredItem<Item> STAINED_SCIMITAR_PROJECTILE = ITEMS.registerSimpleItem("stained_scimitar_projectile", prop());

    public static final DeferredItem<Item> CORPSE_LILY = ITEMS.registerItem("corpse_lily", CorpseLilyItem::new, prop());

    private static DeferredItem<Item> regHallowed(String name, HallowedAbilities.Conditions condition, HallowedAbilities.Ability ability) {
        return ITEMS.registerItem(name, p -> new HallowedItem(p, condition, ability), prop());
    }

    public static final Supplier<CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("hallowedcrafted", () -> CreativeModeTab.builder()
            .icon(INFERNAL_MARK::toStack)
            .title(Component.translatable("itemGroup.hallowedcrafted"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(INFERNAL_MARK);
                output.accept(SANGUINE_CHALICE);
                output.accept(DREAM_CRUCIBLE);
                output.accept(NIGHTMARE_DEMON);
                output.accept(STAINED_SCIMITAR);
                output.accept(CORPSE_LILY);
            })
            .build());

    private static Item.Properties prop() {
        return new Item.Properties().stacksTo(1);
    }

    public static void init(IEventBus bus) {
       ITEMS.register(bus);
       CREATIVE_MODE_TABS.register(bus);
    }
}
