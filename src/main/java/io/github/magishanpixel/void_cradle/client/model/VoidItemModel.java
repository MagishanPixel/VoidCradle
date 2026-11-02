package io.github.magishanpixel.void_cradle.client.model;

import io.github.magishanpixel.void_cradle.item.VoidItem;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.animation.AnimationProcessor;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;

public class VoidItemModel extends GeoModel<VoidItem> {
    @Override
    public ResourceLocation getModelResource(VoidItem animatable) {
        return MGNConstants.newId("geo/item/" + animatable.getModelName() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(VoidItem animatable) {
        return MGNConstants.newId("textures/item/" + animatable.getModelName() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(VoidItem animatable) {
        return null;
    }

    @Override
    public void setCustomAnimations(VoidItem animatable, long instanceId, AnimationState<VoidItem> animationState) {
        AnimationProcessor<VoidItem> processor = getAnimationProcessor();

        String modelName = animatable.getModelName();

        if (modelName.equals("polylute")) {
            for (int i = 1; i <= 8; i++) {
                GeoBone strBone = processor.getBone("string" + i);

                if (strBone != null) {
                    if (i >= 7) {
                        strBone.setScaleY(0.3f);
                    } else {
                        strBone.setScaleX(0.5f);
                    }

                }
            }

        }

    }
}
