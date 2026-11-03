package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.item.VoidItem;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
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

    public static final DeferredItem<Item> POLYLUTE = regVoid("polylute", VoidAbilities.Conditions.ON_HIT, VoidAbilities.OnHit.POLYLUTE);
    public static final DeferredItem<Item> NEEDLETICK = regVoid("needletick", VoidAbilities.Conditions.ON_HIT, VoidAbilities.OnHit.NEEDLETICK);

    private static DeferredItem<Item> regVoid(String name, VoidAbilities.Conditions condition, VoidAbilities.Ability ability) {
        return ITEMS.registerItem(name, p -> new VoidItem(p, condition, ability, name), prop());
    }

    public static final Supplier<CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("risk_of_things", () -> CreativeModeTab.builder()
            .icon(POLYLUTE::toStack)
            .title(Component.translatable("itemGroup.risk_of_things"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(POLYLUTE);
                output.accept(NEEDLETICK);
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
