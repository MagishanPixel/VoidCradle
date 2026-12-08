package io.github.magishanpixel.void_cradle.block;

import com.mojang.serialization.MapCodec;
import io.github.magishanpixel.void_cradle.block.entity.VoidCradleBlockEntity;
import io.github.magishanpixel.void_cradle.client.renderer.EncrustedKeyScreen;
import io.github.magishanpixel.void_cradle.init.ModBlockEntities;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class VoidCradleBlock extends BaseEntityBlock {
    private static final VoxelShape SHAPE = Block.box(1,0, 1, 15, 15, 15);
    public static final BooleanProperty IS_CLAIMED = BooleanProperty.create("is_claimed");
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
        if (stack.is(ModItems.ENCRUSTED_KEY)) {
            if (!level.isClientSide()) {
                if (level.getBlockEntity(pos) instanceof VoidCradleBlockEntity blockEntity) {
                    blockEntity.onEncrustedKey(player);
                }
            }

            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        } else {
            if (!state.getValue(IS_CLAIMED)) {
                if (player.getHealth() >= (player.getMaxHealth()/2f) || player.hasInfiniteMaterials()) {

                    if (!level.isClientSide()) {
                        level.setBlock(pos, state.setValue(IS_CLAIMED, true), Block.UPDATE_ALL);

                        if (!player.hasInfiniteMaterials()) {
                            player.setHealth(player.getHealth() - (player.getMaxHealth()/2f));
                        }

                    }
                }

                return ItemInteractionResult.sidedSuccess(level.isClientSide());
            }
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
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return Block.canSupportCenter(level, pos.below(), Direction.UP);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return (!level.isClientSide() && state.getValue(IS_CLAIMED)) ? createTickerHelper(
                blockEntityType, ModBlockEntities.VOID_CRADLE.get(), VoidCradleBlockEntity::onTick
        ) : null;
    }
}
