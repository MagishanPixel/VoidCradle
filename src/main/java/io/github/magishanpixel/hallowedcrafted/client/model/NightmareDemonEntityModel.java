package io.github.magishanpixel.hallowedcrafted.client.model;

import io.github.magishanpixel.hallowedcrafted.entity.NightmareDemonEntity;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.github.magishanpixel.hallowedcrafted.misc.MGNUtils;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.animation.AnimationProcessor;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.GeoModel;

public class NightmareDemonEntityModel extends GeoModel<NightmareDemonEntity> {
    @Override
    public ResourceLocation getModelResource(NightmareDemonEntity animatable) {
        return MGNConstants.newId("geo/nightmare_demon.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(NightmareDemonEntity animatable) {
        return MGNConstants.newId("textures/entity/nightmare_demon.png");
    }

    @Override
    public ResourceLocation getAnimationResource(NightmareDemonEntity animatable) {
        return null;
    }

    @Override
    public void setCustomAnimations(NightmareDemonEntity self, long instanceId, AnimationState<NightmareDemonEntity> animationState) {
        AnimationProcessor<NightmareDemonEntity> processor = getAnimationProcessor();
        GeoBone bodyBone = processor.getBone("body");
        GeoBone basebody = processor.getBone("basebody");

        double currTick = animationState.getAnimationTick();


        if (bodyBone != null) {
            bodyBone.setRotY((float) Math.toRadians(Math.sin(currTick * 1.5) * 10));
            bodyBone.setRotX((float) Math.toRadians(Math.sin(currTick * 0.5) * 10));
            bodyBone.setRotZ((float) Math.toRadians(Math.sin(currTick * 0.25) * 10));
        }

        String[] strs = {"left","right"};

        for (int i = 0; i <= 1; i++) {
            String v = strs[i];

            GeoBone leg1 = processor.getBone(v + "_leg_front");
            GeoBone leg2 = processor.getBone( v + "_leg_middle");
            GeoBone leg3 = processor.getBone(v + "_leg_back");

            leg1.setRotX(MGNUtils.quickRad(Math.sin(currTick * 0.3d) * 5));
            leg1.setRotY(MGNUtils.quickRad(-67.5 + (Math.sin(currTick * 0.25d) * 15)));
            leg1.setRotZ(MGNUtils.quickRad(Math.sin(currTick * 0.15d) * 20));

            leg2.setRotX(MGNUtils.quickRad(Math.sin(currTick * 0.35d) * 5));
            leg2.setRotY(MGNUtils.quickRad(0 + (Math.sin(currTick * 0.1d) * 15)));
            leg2.setRotZ(MGNUtils.quickRad(Math.sin(currTick * 0.2d) * 20));

            leg3.setRotX(MGNUtils.quickRad(Math.sin(currTick * 0.2d) * 5));
            leg3.setRotY(MGNUtils.quickRad(67.5 + (Math.sin(currTick * 0.15d) * 15)));
            leg3.setRotZ(MGNUtils.quickRad(Math.sin(currTick * 0.1d) * 20));
        }



    }
}
