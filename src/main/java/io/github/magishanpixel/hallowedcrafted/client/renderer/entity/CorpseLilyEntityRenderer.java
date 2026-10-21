package io.github.magishanpixel.hallowedcrafted.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import io.github.magishanpixel.hallowedcrafted.client.model.CorpseLilyModel;
import io.github.magishanpixel.hallowedcrafted.entity.CorpseLilyEntity;
import io.github.magishanpixel.hallowedcrafted.init.ModModelLayers;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class CorpseLilyEntityRenderer extends EntityRenderer<CorpseLilyEntity> {
    public static final ResourceLocation TEX = MGNConstants.newId("textures/entity/corpse_lily.png");
    private final CorpseLilyModel model;

    public CorpseLilyEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new CorpseLilyModel(context.bakeLayer(ModModelLayers.CORPSE_LILY));
    }

    @Override
    public ResourceLocation getTextureLocation(CorpseLilyEntity corpseLilyEntity) {
        return TEX;
    }

    @Override
    public void render(CorpseLilyEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
        poseStack.pushPose();

        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.translate(0, -(36.38f/16f), 0);
        poseStack.scale(1.5f, 1.5f, 1.5f);

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(getTextureLocation(entity)));
        model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY);

        poseStack.popPose();
    }
}
