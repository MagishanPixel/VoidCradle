package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MGNConstants.MOD_ID);

    public static void init(IEventBus bus) {
        ENTITY_TYPES.register(bus);
    }
}
