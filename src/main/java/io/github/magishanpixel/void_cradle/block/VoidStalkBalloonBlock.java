package io.github.magishanpixel.void_cradle.block;

import io.github.magishanpixel.void_cradle.init.ModBlocks;
import io.github.magishanpixel.void_cradle.init.ModParticles;
import io.github.magishanpixel.void_cradle.init.ModSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class VoidStalkBalloonBlock extends Block {
    private static final VoxelShape SHAPE = Block.box(3, 0, 3, 13, 16, 13);
    private static final VoxelShape SHAPE_POPPED = Block.box(3, 0, 3, 13, 8, 13);
    public static final BooleanProperty IS_POPPED = BooleanProperty.create("is_popped");

    public VoidStalkBalloonBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(IS_POPPED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(IS_POPPED);

    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(IS_POPPED) ? SHAPE_POPPED : SHAPE;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        BlockState resState = updateStem(state, level, pos);

        return super.updateShape(resState == null ? state : resState, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return updateStem(super.getStateForPlacement(context), context.getLevel(), context.getClickedPos());
    }

    private BlockState updateStem(BlockState state, LevelAccessor level, BlockPos pos) {
        if (!canSurvive(state, level, pos)) {
            level.scheduleTick(pos, this, 1);
            return null;
        }

        return state;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
            if (!state.getValue(IS_POPPED)) {
                popBallon(level, pos);
            }
        }
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState downState = level.getBlockState(pos.below());
        return downState.is(this) || downState.is(ModBlocks.VOID_STALK_STEM.get()) || Block.canSupportCenter(level, pos.below(), Direction.UP);
    }

    private void popBallon(ServerLevel level, BlockPos pos) {
        RandomSource rand = level.getRandom();

        Vec3 vPos = pos.getCenter().add(0, 0.1, 0);

        ExperienceOrb.award(level, vPos, rand.nextIntBetweenInclusive(3, 24));
        level.sendParticles(ModParticles.STALK_BALLON_POPPED.get(), vPos.x(), vPos.y(), vPos.z(), 1, 0, 0, 0, 0);
        level.sendParticles(ModParticles.VOID_CRADLE_DUST.get(), vPos.x(), vPos.y(), vPos.z(), rand.nextIntBetweenInclusive(3, 7), 0, 0, 0, 0);

        level.playSound(null, pos, ModSoundEvents.STALK_BALLON_POP.get(), SoundSource.BLOCKS);
    }


    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!state.getValue(IS_POPPED)) {
            if (!level.isClientSide()) {
                level.setBlock(pos, state.setValue(IS_POPPED, true), Block.UPDATE_ALL);
                popBallon((ServerLevel) level, pos);
            }

            return InteractionResult.sidedSuccess(level.isClientSide());
        }

        return InteractionResult.PASS;
    }
}
