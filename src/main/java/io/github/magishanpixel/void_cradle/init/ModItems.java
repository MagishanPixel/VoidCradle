package io.github.magishanpixel.void_cradle.init;

import com.google.common.collect.ImmutableList;
import io.github.magishanpixel.void_cradle.item.EncrustedKeyItem;
import io.github.magishanpixel.void_cradle.item.VoidItem;
import io.github.magishanpixel.void_cradle.misc.VoidAbilities;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.VoidTooltip;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MGNConstants.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MGNConstants.MOD_ID);

    public static final DeferredItem<Item> POLYLUTE = regVoid("polylute", VoidAbilities.Conditions.ON_HIT, VoidAbilities.OnHit.POLYLUTE, 5,
            ImmutableList.of(
                    VoidTooltip.basicTooltip(Component.translatable("item.void_cradle.polylute.tooltip1").withStyle(ChatFormatting.GRAY)),
                    VoidTooltip.builder()
                            .addTooltip(Component.translatable("item.void_cradle.polylute.tooltip2").withStyle(ChatFormatting.GRAY))
                            .setLineAsStack()
                            .setMin(3)
                            .setAdds(2)
                            .addTooltip(Component.translatable("item.void_cradle.polylute.tooltip3").withStyle(ChatFormatting.GRAY))
                            .build()

            )
    );
    public static final DeferredItem<Item> NEEDLETICK = regVoid("needletick", VoidAbilities.Conditions.ON_HIT, VoidAbilities.OnHit.NEEDLETICK, 8,
            ImmutableList.of(
                    VoidTooltip.builder()
                            .setLineAsStack()
                            .setAdds(5)
                            .setMin(10)
                            .setPercentage()
                            .addTooltip(Component.translatable("item.void_cradle.needletick.tooltip1").withStyle(ChatFormatting.GRAY))
                            .build(),
                    VoidTooltip.basicTooltip(Component.translatable("item.void_cradle.needletick.tooltip2").withStyle(ChatFormatting.GRAY)),
                    VoidTooltip.basicTooltip(Component.translatable("item.void_cradle.needletick.tooltip3").withStyle(ChatFormatting.GRAY))
            )
    );
    public static final DeferredItem<Item> PLASMA_SHRIMP = regVoid("plasma_shrimp", VoidAbilities.Conditions.ON_HIT, VoidAbilities.OnHit.PLASMA_SHRIMP, 8,
            ImmutableList.of(
                    VoidTooltip.basicTooltip(Component.translatable("item.void_cradle.plasma_shrimp.tooltip1").withStyle(ChatFormatting.GRAY)),
                    VoidTooltip.builder()
                            .addTooltip(Component.translatable("item.void_cradle.plasma_shrimp.tooltip2").withStyle(ChatFormatting.GRAY))
                            .setLineAsStack()
                            .setPercentage()
                            .setMin(40)
                            .setAdds(5)
                            .addTooltip(Component.translatable("item.void_cradle.plasma_shrimp.tooltip3").withStyle(ChatFormatting.GRAY))
                            .build()
            )
    );
    public static final DeferredItem<Item> SAFER_SPACES = regVoid("safer_spaces", VoidAbilities.Conditions.ON_HURT, VoidAbilities.OnHurt.SAFER_SPACES, 20, ImmutableList.of());;
    public static final DeferredItem<Item> WEEPING_FUNGUS = regVoid("weeping_fungus", VoidAbilities.Conditions.ON_RUNNING, VoidAbilities.OnRunning.WEEPING_FUNGUS, 2,
            ImmutableList.of(
                    VoidTooltip.builder()
                            .addTooltip(Component.translatable("item.void_cradle.weeping_fungus.tooltip1").withStyle(ChatFormatting.GRAY))
                            .setLineAsStack()
                            .setMin(1)
                            .setAdds(1)
                            .addTooltip(Component.translatable("item.void_cradle.weeping_fungus.tooltip2").withStyle(ChatFormatting.GRAY))
                            .build(),
                    VoidTooltip.basicTooltip(Component.translatable("item.void_cradle.weeping_fungus.tooltip3").withStyle(ChatFormatting.GRAY))
            )
    );
    public static final DeferredItem<Item> ENCRUSTED_KEY = ITEMS.registerItem("encrusted_key", EncrustedKeyItem::new, prop());

    public static final DeferredItem<Item> VOID_CRADLE = ITEMS.registerItem("void_cradle", p -> new BlockItem(ModBlocks.VOID_CRADLE.get(), p));
    public static final DeferredItem<Item> VOID_STALK_BALLOON = ITEMS.registerItem("void_stalk_balloon", p -> new BlockItem(ModBlocks.VOID_STALK_BALLOON.get(), p));
    public static final DeferredItem<Item> VOID_STALK_STEM = ITEMS.registerItem("void_stalk_stem", p -> new BlockItem(ModBlocks.VOID_STALK_STEM.get(), p));

    public static final DeferredItem<Item> COLLAPSE_ICON = ITEMS.registerSimpleItem("collapse_icon");

    private static DeferredItem<Item> regVoid(String name, VoidAbilities.Conditions condition, VoidAbilities.Ability ability, int maxStack, ImmutableList<VoidTooltip> tooltipList) {

        return ITEMS.registerItem(name, p -> new VoidItem(p.component(ModDataComponents.STACKING, 0), condition, ability, name, maxStack, tooltipList), prop());
    }

    public static final Supplier<CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("void_cradle", () -> CreativeModeTab.builder()
            .icon(POLYLUTE::toStack)
            .title(Component.translatable("itemGroup.void_cradle"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(VOID_CRADLE);
                output.accept(VOID_STALK_BALLOON);
                output.accept(VOID_STALK_STEM);
                output.accept(POLYLUTE);
                output.accept(NEEDLETICK);
                output.accept(PLASMA_SHRIMP);
                output.accept(SAFER_SPACES);
                output.accept(WEEPING_FUNGUS);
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
