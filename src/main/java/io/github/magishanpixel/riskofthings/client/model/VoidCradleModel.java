package io.github.magishanpixel.riskofthings.client.model;

import io.github.magishanpixel.riskofthings.block.entity.VoidCradleBlockEntity;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import io.github.magishanpixel.riskofthings.misc.MGNUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animation.AnimationProcessor;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.DefaultedGeoModel;
import software.bernie.geckolib.model.GeoModel;

public class VoidCradleModel extends DefaultedGeoModel<VoidCradleBlockEntity> {
    private static final ResourceLocation TEX_NAME = MGNConstants.newId("void_cradle");
    public VoidCradleModel() {
        super(TEX_NAME);
    }

    @Override
    protected String subtype() {
        return "block";
    }

    @Override
    public void setCustomAnimations(VoidCradleBlockEntity animatable, long instanceId, AnimationState<VoidCradleBlockEntity> animationState) {
        AnimationProcessor<VoidCradleBlockEntity> processor = getAnimationProcessor();
        GeoBone basebody = processor.getBone("basebody");

        BlockState state = animatable.getBlockState();

        if (basebody != null) {
            basebody.setScaleX(1.3f);
            basebody.setScaleY(1.3f);
            basebody.setScaleZ(1.3f);
        }



    }
}
