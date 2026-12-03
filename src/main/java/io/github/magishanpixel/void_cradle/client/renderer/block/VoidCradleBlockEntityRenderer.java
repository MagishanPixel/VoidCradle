package io.github.magishanpixel.void_cradle.client.renderer.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import io.github.magishanpixel.void_cradle.block.entity.VoidCradleBlockEntity;
import io.github.magishanpixel.void_cradle.client.model.VoidCradleModel;
import io.github.magishanpixel.void_cradle.client.model.VoidOrbModel;
import io.github.magishanpixel.void_cradle.init.ModModelLayers;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoBlockRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class VoidCradleBlockEntityRenderer extends GeoBlockRenderer<VoidCradleBlockEntity> {
    private final VoidOrbModel model;
    private static final ResourceLocation TEX_BASE = MGNConstants.newId("textures/entity/void_orb_black.png");
    private static final ResourceLocation TEX_WHITE = MGNConstants.newId("textures/entity/void_orb_white.png");

    private final EntityRenderDispatcher entityRenderDispatcher;


    public VoidCradleBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        super(new VoidCradleModel());
        this.model = new VoidOrbModel(context.bakeLayer(ModModelLayers.VOID_ORB));
        this.entityRenderDispatcher = context.getEntityRenderer();

        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }

    // "thing"
    private static final Integer[] offsThing = {
            0,
            20,
            5,
            10
    };

    @Override
    public void preRender(PoseStack poseStack, VoidCradleBlockEntity animatable, BakedGeoModel model, @Nullable MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, int colour) {
        super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, colour);

        GeoBone bottomBody = model.getBone("body").orElse(null);
        GeoBone middleBody = model.getBone("middlebody").orElse(null);
        GeoBone topbody = model.getBone("lastbody").orElse(null);

        if (bottomBody != null && middleBody != null && topbody != null) {
            if (!animatable.isClaimed()) {
                // USING Math.sin() AGAIN YIPPEE-
                double currTick = animatable.getAnimatableInstanceCache().getManagerForId(0).getLastUpdateTime();

                MGNUtils.scaleBone(bottomBody, 1f + (float) MGNUtils.qSin(currTick + 40, 0.2,  0.03));
                MGNUtils.scaleBone(middleBody, 1f + (float) MGNUtils.qSin(currTick + 20, 0.2,  0.03));
                MGNUtils.scaleBone(topbody, 1f + (float) MGNUtils.qSin(currTick, 0.2,  0.03));

                for (int i = 0; i <= 3; i++) {
                    GeoBone thing = model.getBone("thing" + (i + 1)).orElse(null);

                    if (thing != null) {
                        thing.setPosY((float) MGNUtils.qSin(currTick + offsThing[i], 0.2, 0.3));
                    }
                }
            } else {
                if (!animatable.isPopping()) {
                    float currAge = ((float) animatable.getAge()) + partialTick;

                    MGNUtils.scaleBone(bottomBody,
                       MGNUtils.qfCalcAlpha(0.9f, 1f, (float) MGNUtils.EASING.OutBack(MGNUtils.fAlpha(currAge, 10f)))
                    );
                    MGNUtils.scaleBone(middleBody,
                            MGNUtils.qfCalcAlpha(0.9f, 1f, (float) MGNUtils.EASING.OutBack(MGNUtils.fAlpha(currAge, 15f)))
                    );
                    MGNUtils.scaleBone(topbody,
                            MGNUtils.qfCalcAlpha(0.9f, 1f, (float) MGNUtils.EASING.OutBack(MGNUtils.fAlpha(currAge, 20f)))
                    );
                }
            }



        }
    }

    @Override
    public void render(VoidCradleBlockEntity animatable, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        super.render(animatable, partialTick, poseStack, bufferSource, packedLight, packedOverlay);

        AnimatableManager<VoidCradleBlockEntity> manager = animatable.getAnimatableInstanceCache().getManagerForId(0);

        poseStack.pushPose();
        double t = manager.getLastUpdateTime();

        // Math.sin() WOOOOOOO-
        double orbY;

        if (animatable.isClaimed()) {
            boolean resetBro = manager.getData(MGNConstants.DatTickets.LAST_TICKED) == null && manager.getData(MGNConstants.DatTickets.STAGE_ANIM) == null;

            int stg;

            if (!resetBro) {
                stg = manager.getData(MGNConstants.DatTickets.STAGE_ANIM);

                if ((stg == 1 && animatable.isPopping()) || (stg == 2 && !animatable.isPopping())) {
                    resetBro = true;
                }
            }

            if (resetBro) {
                manager.setData(MGNConstants.DatTickets.LAST_TICKED, manager.getLastUpdateTime());
                stg = animatable.isPopping() ? 2 : 1;
                manager.setData(MGNConstants.DatTickets.STAGE_ANIM, stg);
            }

            double currTick = manager.getLastUpdateTime();
            double totalTick = currTick - manager.getData(MGNConstants.DatTickets.LAST_TICKED);

            if (animatable.isPopping()) {
                orbY = MGNUtils.qdCalcAlpha(0.6, -0.2, MGNUtils.EASING.InBack(MGNUtils.dAlpha(totalTick, VoidCradleBlockEntity.POPPED_AGE)));
            } else {
                orbY = MGNUtils.qdCalcAlpha(0.2, 0.6, MGNUtils.EASING.OutBack(MGNUtils.dAlpha(totalTick, VoidCradleBlockEntity.CLAIMING_AGE)));
            }
        } else {
            orbY = 0.5 + ((Math.sin(t * 0.1) * 0.05));
        }

        poseStack.translate(0.5, orbY, 0.5);

        VertexConsumer consumer_base = bufferSource.getBuffer(RenderType.entityCutout(TEX_BASE));

        float frstScale = (float) (1.1 + Math.sin(t * 0.15) * 0.1);

        ModelPart part = model.fetchPart();
        part.xScale = frstScale;
        part.yScale = frstScale;
        part.zScale = frstScale;
        part.xRot = MGNUtils.quickRad((t * 0.7) % 360);
        part.yRot = MGNUtils.quickRad((t * 0.5) % 360);
        part.zRot = MGNUtils.quickRad((t * 1.1) % 360);
        model.renderToBuffer(poseStack, consumer_base, packedLight, packedOverlay);

        VertexConsumer consumer_white = bufferSource.getBuffer(RenderType.entityCutout(TEX_WHITE));

        float scndScale = (float) (1.5 + Math.sin(t * 0.2) * 0.15);

        part.xScale = scndScale;
        part.yScale = scndScale;
        part.zScale = scndScale;
        model.renderToBuffer(poseStack, consumer_white, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);

        poseStack.popPose();


    }

    @Override
    public void renderFinal(PoseStack poseStack, VoidCradleBlockEntity animatable, BakedGeoModel model, MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay, int colour) {
        if (animatable.isClaimed()) return;

        AnimatableManager<VoidCradleBlockEntity> manager = animatable.getAnimatableInstanceCache().getManagerForId(0);
        double t = manager.getLastUpdateTime();

        poseStack.pushPose();
        poseStack.translate(0.5, 1.9 + (MGNUtils.qSin(t, 0.1f, 0.025f)), 0.5);
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        poseStack.scale(0.025F, -0.025F, 0.025F);
        Font font = Minecraft.getInstance().font;

        font.drawInBatch(Component.literal("50% HP").withStyle(v -> v.withColor(0xe61616)), -(font.width("50% HP")/2f), 0f, 0xfffff, false, poseStack.last().pose(), bufferSource, Font.DisplayMode.NORMAL, 0, packedLight);
        poseStack.popPose();
    }
}
