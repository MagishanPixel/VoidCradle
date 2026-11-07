package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.item.EncrustedKeyItem;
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

    public static final DeferredItem<Item> POLYLUTE = regVoid("polylute", VoidAbilities.Conditions.ON_POST_HIT, VoidAbilities.OnHit.POLYLUTE);
    public static final DeferredItem<Item> NEEDLETICK = regVoid("needletick", VoidAbilities.Conditions.ON_POST_HIT, VoidAbilities.OnHit.NEEDLETICK);
    public static final DeferredItem<Item> PLASMA_SHRIMP = regVoid("plasma_shrimp", VoidAbilities.Conditions.ON_POST_HIT, VoidAbilities.OnHit.PLASMA_SHRIMP);
    public static final DeferredItem<Item> VOIDSENT_FLAME = regVoid("voidsent_flame", VoidAbilities.Conditions.ON_PRE_HIT, VoidAbilities.OnHit.VOIDSENT_FLAME);

    public static final DeferredItem<Item> SAFER_SPACES = regVoid("safer_spaces", VoidAbilities.Conditions.ON_HURT, VoidAbilities.OnHurt.SAFER_SPACES);
    public static final DeferredItem<Item> WEEPING_FUNGUS = regVoid("weeping_fungus", VoidAbilities.Conditions.ON_RUNNING, VoidAbilities.OnRunning.WEEPING_FUNGUS);
    public static final DeferredItem<Item> ENCRUSTED_KEY = ITEMS.registerItem("encrusted_key", EncrustedKeyItem::new, prop());

    private static DeferredItem<Item> regVoid(String name, VoidAbilities.Conditions condition, VoidAbilities.Ability ability) {
        return ITEMS.registerItem(name, p -> new VoidItem(p, condition, ability, name), prop());
    }

    public static final Supplier<CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("void_cradle", () -> CreativeModeTab.builder()
            .icon(POLYLUTE::toStack)
            .title(Component.translatable("itemGroup.void_cradle"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(POLYLUTE);
                output.accept(NEEDLETICK);
                output.accept(PLASMA_SHRIMP);
                output.accept(SAFER_SPACES);
                output.accept(WEEPING_FUNGUS);
                output.accept(VOIDSENT_FLAME);
                output.accept(ENCRUSTED_KEY);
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
