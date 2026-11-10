package io.github.magishanpixel.void_cradle.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.magishanpixel.void_cradle.client.model.VoidOrbModel;
import io.github.magishanpixel.void_cradle.entity.PlasmaBulletEntity;
import io.github.magishanpixel.void_cradle.init.ModModelLayers;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class PlasmaBulletEntityRenderer extends EntityRenderer<PlasmaBulletEntity> {
    private static final ResourceLocation TEX = MGNConstants.newId("textures/entity/void_orb_full_white.png");
    private final VoidOrbModel orbModel;

    public PlasmaBulletEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        orbModel = new VoidOrbModel(context.bakeLayer(ModModelLayers.VOID_ORB));
    }

    @Override
    public ResourceLocation getTextureLocation(PlasmaBulletEntity plasmaBulletEntity) {
        return TEX;
    }

    @Override
    public void render(PlasmaBulletEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);

        poseStack.pushPose();

        poseStack.translate(0, -0.65, 0);

        float t = ((float) entity.tickCount) + partialTick;

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucentEmissive(TEX));

        ModelPart part = orbModel.fetchPart();

        part.setRotation(
                MGNUtils.quickRad((t * 0.5) % 360),
                MGNUtils.quickRad((t * 0.5) % 360),
                MGNUtils.quickRad((t * 0.5) % 360)
        );

        part.xScale = 0.5f;
        part.yScale = 0.5f;
        part.zScale = 0.5f;

        orbModel.renderToBuffer(poseStack, consumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);


        poseStack.popPose();
    }
}
