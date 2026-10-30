package io.github.magishanpixel.riskofthings.init;

import io.github.magishanpixel.riskofthings.block.VoidCradleBlock;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MGNConstants.MOD_ID);

    public static final DeferredBlock<VoidCradleBlock> VOID_CRADLE = BLOCKS.registerBlock("void_cradle", VoidCradleBlock::new, BlockBehaviour.Properties.of());

    public static void init(IEventBus bus) {
        BLOCKS.register(bus);
    }

}
