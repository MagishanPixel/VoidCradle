package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, MGNConstants.MOD_ID);


    public static void init(IEventBus bus) {

    }
}
