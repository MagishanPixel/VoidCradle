package io.github.magishanpixel.void_cradle.worldgen;

import com.mojang.serialization.Codec;
import io.github.magishanpixel.void_cradle.init.ModBlocks;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class VoidCradleFeature extends Feature<NoneFeatureConfiguration> {
    public VoidCradleFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    // I'm copying the homework from RandomPatchFeature.class btw
    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        MGNConstants.LOGGER.info(context.origin().toString());

        RandomSource rand = context.random();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        BlockPos.MutableBlockPos totalPos = new BlockPos.MutableBlockPos(0,0,0);

        int maxCradle = rand.nextIntBetweenInclusive(1, 3);
        int maxStalks = rand.nextIntBetweenInclusive(2, 5);

        int cradles = 0;
        int stalks = 0;

        boolean isStalksMode = false;

        for (int tr = 0; tr <= 80; tr++) {

            totalPos.setWithOffset(origin,
                        rand.nextIntBetweenInclusive(-5, 5),
                        rand.nextIntBetweenInclusive(-2, 2),
                        rand.nextIntBetweenInclusive(-5, 5)
                    );

            if (level.getBlockState(totalPos).canBeReplaced() && level.getFluidState(totalPos).isEmpty() && !level.getBlockState(totalPos.below()).isAir()) {
                if (Block.canSupportCenter(level, totalPos.below(), Direction.UP)) {
                    if (isStalksMode) {
                        int maxHeight = rand.nextIntBetweenInclusive(0, 2);

                        for (int h = 0; h <= maxHeight; h++) {
                            BlockPos vPos = totalPos.above(h);

                            if (h >= maxHeight || (!level.getBlockState(vPos.above()).canBeReplaced() && level.getFluidState(vPos.above()).isEmpty())) {
                                level.setBlock(vPos, ModBlocks.VOID_STALK_BALLOON.get().defaultBlockState(), 2);
                                break;
                            } else {
                                level.setBlock(vPos, ModBlocks.VOID_STALK_STEM.get().defaultBlockState(), 2);
                            }
                        }

                        stalks++;

                        if (stalks >= maxStalks) {
                            break;
                        }
                    } else {

                        level.setBlock(totalPos, ModBlocks.VOID_CRADLE.get().defaultBlockState(), 2);

                        cradles++;

                        if (cradles >= maxCradle) {
                            isStalksMode = true;
                        }
                    }

                    tr = 0;
                }
            }
        }

        return maxCradle > 0;
    }
}
