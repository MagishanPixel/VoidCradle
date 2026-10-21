package io.github.magishanpixel.hallowedcrafted.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.magishanpixel.hallowedcrafted.client.model.CorpseLilyModel;
import io.github.magishanpixel.hallowedcrafted.client.renderer.entity.CorpseLilyEntityRenderer;
import io.github.magishanpixel.hallowedcrafted.init.ModModelLayers;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;

public class CorpseLilyItemRenderer extends BlockEntityWithoutLevelRenderer {
    private static CorpseLilyModel model = null;

    public static void bakeModel(EntityRendererProvider.Context context) {
        model = new CorpseLilyModel(context.bakeLayer(ModModelLayers.CORPSE_LILY));
    }

    public CorpseLilyItemRenderer(BlockEntityRenderDispatcher blockEntityRenderDispatcher, EntityModelSet entityModelSet) {
        super(blockEntityRenderDispatcher, entityModelSet);
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (model != null) {
            poseStack.pushPose();

            poseStack.mulPose(new Quaternionf().rotationXYZ((float) Math.toRadians(180), (float) Math.toRadians(180), (float) Math.toRadians(0)));
            poseStack.translate(-0.5f, -1.5f, 0.5f);

            VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutout(CorpseLilyEntityRenderer.TEX));

            model.renderToBuffer(poseStack, consumer, packedLight, packedOverlay);

            poseStack.popPose();
        }

    }
}
