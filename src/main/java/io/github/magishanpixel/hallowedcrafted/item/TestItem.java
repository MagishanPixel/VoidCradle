package io.github.magishanpixel.hallowedcrafted.item;

import io.github.magishanpixel.hallowedcrafted.entity.StainedScimitarEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TestItem extends Item {
    public TestItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        if (!level.isClientSide()) {
            StainedScimitarEntity stainedScimitarEntity = new StainedScimitarEntity(level, player);
            stainedScimitarEntity.setPos(player.getBoundingBox().getCenter());
            level.addFreshEntity(stainedScimitarEntity);
        }
        return super.use(level, player, usedHand);
    }
}
