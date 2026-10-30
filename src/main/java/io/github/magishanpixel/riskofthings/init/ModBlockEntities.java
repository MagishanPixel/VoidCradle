package io.github.magishanpixel.riskofthings.init;

import io.github.magishanpixel.riskofthings.block.VoidCradleBlock;
import io.github.magishanpixel.riskofthings.block.entity.VoidCradleBlockEntity;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MGNConstants.MOD_ID);

    public static final Supplier<BlockEntityType<VoidCradleBlockEntity>> VOID_CRADLE = BLOCK_ENTITIES.register("void_cradle", () -> BlockEntityType.Builder.of(
                    VoidCradleBlockEntity::new,
                    ModBlocks.VOID_CRADLE.get()
            )
            .build(null));

    public static void init(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}
