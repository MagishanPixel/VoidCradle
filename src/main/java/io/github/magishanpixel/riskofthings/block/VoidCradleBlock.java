package io.github.magishanpixel.riskofthings.block;

import com.mojang.serialization.MapCodec;
import io.github.magishanpixel.riskofthings.block.entity.VoidCradleBlockEntity;
import io.github.magishanpixel.riskofthings.init.ModBlockEntities;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.checkerframework.checker.units.qual.C;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VoidCradleBlock extends BaseEntityBlock {
    private static final VoxelShape SHAPE = Block.box(1,0, 1, 15, 15, 15);
    private static final BooleanProperty IS_CLAIMED = BooleanProperty.create("is_claimed");
    public static final BooleanProperty IS_POPPING = BooleanProperty.create("is_popping");
    private static final MapCodec<VoidCradleBlock> CODEC = simpleCodec(VoidCradleBlock::new);

    public VoidCradleBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState()
                .setValue(IS_CLAIMED, false)
                .setValue(IS_POPPING, false)
        );
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!state.getValue(IS_CLAIMED)) {
            if (!level.isClientSide()) {
                level.setBlock(pos, state.setValue(IS_CLAIMED, true), 3);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(IS_CLAIMED);
        builder.add(IS_POPPING);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new VoidCradleBlockEntity(blockPos, blockState);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return (!level.isClientSide() && state.getValue(IS_CLAIMED)) ? createTickerHelper(
                blockEntityType, ModBlockEntities.VOID_CRADLE.get(), VoidCradleBlockEntity::onTick
        ) : null;
    }
}
