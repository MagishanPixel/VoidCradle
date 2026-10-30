package io.github.magishanpixel.riskofthings.client.renderer.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.magishanpixel.riskofthings.block.entity.VoidCradleBlockEntity;
import io.github.magishanpixel.riskofthings.client.model.VoidCradleModel;
import io.github.magishanpixel.riskofthings.client.model.VoidOrbModel;
import io.github.magishanpixel.riskofthings.init.ModModelLayers;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import io.github.magishanpixel.riskofthings.misc.MGNUtils;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.cache.texture.AutoGlowingTexture;
import software.bernie.geckolib.renderer.GeoBlockRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class VoidCradleBlockEntityRenderer extends GeoBlockRenderer<VoidCradleBlockEntity> {
    private final VoidOrbModel model;
    private static final ResourceLocation TEX_BASE = MGNConstants.newId("textures/entity/void_orb_black.png");
    private static final ResourceLocation TEX_WHITE = MGNConstants.newId("textures/entity/void_orb_white.png");

    public VoidCradleBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        super(new VoidCradleModel());
        this.model = new VoidOrbModel(context.bakeLayer(ModModelLayers.VOID_ORB));
    }

    @Override
    public void render(VoidCradleBlockEntity animatable, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        super.render(animatable, partialTick, poseStack, bufferSource, packedLight, packedOverlay);

        poseStack.pushPose();
        double t = animatable.getTick(null);

        double orbY = 0.35 + ((Math.sin(t * 0.1) * 0.05));

        poseStack.translate(0.5, orbY, 0.5);

        VertexConsumer consumer_base = bufferSource.getBuffer(RenderType.entityCutout(TEX_BASE));

        ModelPart part = model.fetchPart();
        part.xScale = 1.2f;
        part.yScale = 1.2f;
        part.zScale = 1.2f;
        part.xRot = MGNUtils.quickRad((t * 0.7) % 360);
        part.yRot = MGNUtils.quickRad((t * 0.5) % 360);
        part.zRot = MGNUtils.quickRad((t * 1.1) % 360);
        model.renderToBuffer(poseStack, consumer_base, packedLight, packedOverlay);

        VertexConsumer consumer_white = bufferSource.getBuffer(RenderType.entityCutout(TEX_WHITE));

        part.xScale = 1.5f;
        part.yScale = 1.5f;
        part.zScale = 1.5f;
        model.renderToBuffer(poseStack, consumer_white, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);

        poseStack.popPose();
    }
}
