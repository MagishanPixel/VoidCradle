package io.github.magishanpixel.hallowedcrafted.init;

import com.mojang.serialization.Codec;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENT_TYPES = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, MGNConstants.MOD_ID);

    public static final Supplier<DataComponentType<Long>> LAST_TICKED = DATA_COMPONENT_TYPES.registerComponentType("last_ticked",
            b -> b.networkSynchronized(ByteBufCodecs.VAR_LONG).persistent(Codec.LONG)
           );

    public static void init(IEventBus bus) {
        DATA_COMPONENT_TYPES.register(bus);
    }
}
