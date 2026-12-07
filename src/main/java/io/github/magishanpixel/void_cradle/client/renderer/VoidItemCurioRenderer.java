package io.github.magishanpixel.void_cradle.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.magishanpixel.void_cradle.init.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class VoidItemCurioRenderer implements ICurioRenderer {
    private final RendItemType rendItemType;

    public VoidItemCurioRenderer(RendItemType v) {
        this.rendItemType = v;
    }

    private interface Rend {
        void v(HumanoidModel<?> humanoidModel, PoseStack poseStack);
    }

    public enum RendItemType {
        POLYLUTE((humanoidModel, poseStack) -> {
            humanoidModel.body.translateAndRotate(poseStack);
            poseStack.mulPose(Axis.XP.rotationDegrees(180f));
            poseStack.mulPose(Axis.ZP.rotationDegrees(-10f));
            poseStack.translate(1f/16f, -11/16f, -2.5f/16f);
        }),
        PLASMA_SHRIMP((humanoidModel, poseStack) -> {
            humanoidModel.body.translateAndRotate(poseStack);
            poseStack.mulPose(Axis.XP.rotationDegrees(180f));
            poseStack.mulPose(Axis.YP.rotationDegrees(180f));

            poseStack.mulPose(Axis.ZP.rotationDegrees(25f));
            poseStack.translate(-3f/16f, -2f/16f, 2f/16f);
            poseStack.scale(0.7f, 0.7f, 0.7f);
        }),
        WEEPING_FUNGUS((humanoidModel, poseStack) -> {
            humanoidModel.body.translateAndRotate(poseStack);
            poseStack.mulPose(Axis.XP.rotationDegrees(180f));
            poseStack.translate(-4f/16f, -11f/16f, -1.5f/16f);
            poseStack.mulPose(Axis.ZP.rotationDegrees(15f));
            poseStack.mulPose(Axis.XP.rotationDegrees(-40f));
            poseStack.scale(0.4f, 0.4f, 0.4f);
        }),
        SAFER_SPACES((humanoidModel, poseStack) -> {
            humanoidModel.body.translateAndRotate(poseStack);
            poseStack.mulPose(Axis.XP.rotationDegrees(180f));
            poseStack.translate(4/16f, -11.5f/16f, 2.2f/16f);
            poseStack.mulPose(Axis.YP.rotationDegrees(180f));
            poseStack.mulPose(Axis.YP.rotationDegrees(25f));
            poseStack.scale(0.45f, 0.45f, 0.45f);

        }),
        NEEDLETICK((humanoidModel, poseStack) -> {
            humanoidModel.head.translateAndRotate(poseStack);
            poseStack.translate(7f/16f, -10.5f/16f, 6f/16f);
            poseStack.mulPose(Axis.YP.rotationDegrees(60f));
            poseStack.mulPose(Axis.XN.rotationDegrees(110f));

            poseStack.scale(0.5f, 0.5f, 0.5f);
        })
        ;

        private final Rend rend;

        RendItemType(Rend v) {
            this.rend = v;
        }
    }

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(ItemStack stack, SlotContext slotContext, PoseStack poseStack, RenderLayerParent<T, M> renderLayerParent, MultiBufferSource renderTypeBuffer, int light, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (renderLayerParent.getModel() instanceof HumanoidModel<?> humanoidModel) {
            Minecraft inst = Minecraft.getInstance();
            ItemRenderer itemRenderer = inst.getItemRenderer();
            BakedModel model = itemRenderer.getModel(stack, null, null, 0);

            poseStack.pushPose();

            rendItemType.rend.v(humanoidModel, poseStack);

            itemRenderer.render(stack, ItemDisplayContext.NONE, false, poseStack, renderTypeBuffer, light, OverlayTexture.NO_OVERLAY, model);

            poseStack.popPose();
        }

    }
}
