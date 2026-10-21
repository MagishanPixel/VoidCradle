package io.github.magishanpixel.hallowedcrafted.client.model;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class CorpseLilyModel extends EntityModel<Entity> {
	private final ModelPart grassbone;
	private final ModelPart grassmidbone;
	private final ModelPart grassbone4;
	private final ModelPart grassmidbone4;
	private final ModelPart grassbone5;
	private final ModelPart grassmidbone5;
	private final ModelPart grassbone2;
	private final ModelPart grassmidbone2;
	private final ModelPart grassbone3;
	private final ModelPart grassmidbone3;
	private final ModelPart bb_main;

	public CorpseLilyModel(ModelPart root) {
		this.grassbone = root.getChild("grassbone");
		this.grassmidbone = this.grassbone.getChild("grassmidbone");
		this.grassbone4 = root.getChild("grassbone4");
		this.grassmidbone4 = this.grassbone4.getChild("grassmidbone4");
		this.grassbone5 = root.getChild("grassbone5");
		this.grassmidbone5 = this.grassbone5.getChild("grassmidbone5");
		this.grassbone2 = root.getChild("grassbone2");
		this.grassmidbone2 = this.grassbone2.getChild("grassmidbone2");
		this.grassbone3 = root.getChild("grassbone3");
		this.grassmidbone3 = this.grassbone3.getChild("grassmidbone3");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition grassbone = partdefinition.addOrReplaceChild("grassbone", CubeListBuilder.create().texOffs(0, 17).addBox(-9.0F, 0.0F, -1.5F, 10.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.25F, 0.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition grassmidbone = grassbone.addOrReplaceChild("grassmidbone", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9163F));

		PartDefinition cube_r1 = grassmidbone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(12, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2654F));

		PartDefinition grassbone4 = partdefinition.addOrReplaceChild("grassbone4", CubeListBuilder.create().texOffs(0, 17).addBox(-9.0F, 0.0F, -1.5F, 10.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.25F, 0.0F, 0.0F, -0.9425F, 0.0F));

		PartDefinition grassmidbone4 = grassbone4.addOrReplaceChild("grassmidbone4", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9163F));

		PartDefinition cube_r2 = grassmidbone4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(12, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2654F));

		PartDefinition grassbone5 = partdefinition.addOrReplaceChild("grassbone5", CubeListBuilder.create().texOffs(0, 17).addBox(-9.0F, 0.0F, -1.5F, 10.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.25F, 0.0F, 0.0F, -2.2078F, 0.0F));

		PartDefinition grassmidbone5 = grassbone5.addOrReplaceChild("grassmidbone5", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9163F));

		PartDefinition cube_r3 = grassmidbone5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(12, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2654F));

		PartDefinition grassbone2 = partdefinition.addOrReplaceChild("grassbone2", CubeListBuilder.create().texOffs(0, 17).addBox(-9.0F, 0.0F, -1.5F, 10.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.25F, 0.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition grassmidbone2 = grassbone2.addOrReplaceChild("grassmidbone2", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9163F));

		PartDefinition cube_r4 = grassmidbone2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(12, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2654F));

		PartDefinition grassbone3 = partdefinition.addOrReplaceChild("grassbone3", CubeListBuilder.create().texOffs(0, 17).addBox(-9.0F, 0.0F, -1.5F, 10.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.25F, 0.0F, 0.0F, 2.8187F, 0.0F));

		PartDefinition grassmidbone3 = grassbone3.addOrReplaceChild("grassmidbone3", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9163F));

		PartDefinition cube_r5 = grassmidbone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(12, 20).addBox(-3.0F, 0.0F, -1.5F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2654F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 10).addBox(-3.5F, -1.0F, -9.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition petal_r1 = bb_main.addOrReplaceChild("petal_r1", CubeListBuilder.create().texOffs(0, 10).addBox(-3.5F, -0.5F, -9.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 1.2566F, 0.0F));

		PartDefinition petal_r2 = bb_main.addOrReplaceChild("petal_r2", CubeListBuilder.create().texOffs(0, 10).addBox(-3.5F, -0.5F, -9.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -2.5133F, 0.0F));

		PartDefinition petal_r3 = bb_main.addOrReplaceChild("petal_r3", CubeListBuilder.create().texOffs(0, 10).addBox(-3.5F, -0.5F, -9.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 2.5133F, 0.0F));

		PartDefinition petal_r4 = bb_main.addOrReplaceChild("petal_r4", CubeListBuilder.create().texOffs(0, 10).addBox(-3.5F, -0.5F, -9.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -1.2566F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int col) {
		grassbone.render(poseStack, vertexConsumer, packedLight, packedOverlay, col);
		grassbone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, col);
		grassbone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, col);
		grassbone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, col);
		grassbone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, col);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, col);
	}
}