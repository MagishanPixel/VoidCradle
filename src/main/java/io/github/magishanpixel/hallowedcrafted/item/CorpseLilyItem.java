package io.github.magishanpixel.hallowedcrafted.item;

import io.github.magishanpixel.hallowedcrafted.entity.CorpseLilyEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class CorpseLilyItem extends Item {
    public CorpseLilyItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPlaceContext placeContext = new BlockPlaceContext(context);
        Level level = placeContext.getLevel();

        if (level.getBlockState(placeContext.getClickedPos()).isAir()) {
            if (CorpseLilyEntity.validPlace(level, placeContext.getClickedPos(), null)) {
                if (!level.isClientSide()) {
                    CorpseLilyEntity lilyEntity = new CorpseLilyEntity(level, placeContext.getClickedPos(), context.getPlayer());
                    level.addFreshEntity(lilyEntity);
                }
            }

            return InteractionResult.sidedSuccess(level.isClientSide());
        }

        return InteractionResult.FAIL;
    }


}
