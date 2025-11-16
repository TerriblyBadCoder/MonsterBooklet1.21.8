package net.atired.monsterbooklet.client.models;

import net.atired.monsterbooklet.client.renderstates.SnipperRenderState;
import net.atired.monsterbooklet.client.renderstates.YipperRenderState;
import net.atired.monsterbooklet.entities.SnipperEntity;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.HostileEntity;

// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class SnipperModel<S extends SnipperRenderState> extends EntityModel<SnipperRenderState> {
	private final ModelPart bone;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart cube_r2;
	private final ModelPart legRightBack;
	private final ModelPart legLeftFr;
	private final ModelPart legRightFr;
	private final ModelPart legLeftBack;
	public  SnipperModel(ModelPart root) {
		super(root);
		this.bone = root.getChild("bone");
		this.body = this.bone.getChild("body");
		this.head = this.body.getChild("head");
		this.cube_r2 = this.head.getChild("cube_r2");
		this.legRightBack = this.bone.getChild("legRightBack");
		this.legLeftFr = this.bone.getChild("legLeftFr");
		this.legRightFr = this.bone.getChild("legRightFr");
		this.legLeftBack = this.bone.getChild("legLeftBack");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData bone = modelPartData.addChild("bone", ModelPartBuilder.create(), ModelTransform.origin(3.0F, 18.0F, 5.0F));

		ModelPartData body = bone.addChild("body", ModelPartBuilder.create(), ModelTransform.origin(-3.0F, 0.0F, -4.0F));

		ModelPartData cube_r1 = body.addChild("cube_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -5.0F, -5.0F, 8.0F, 16.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -8.0F, 0.0F, 0.3491F, 0.0F, 0.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -11.25F, -2.5F));

		ModelPartData cube_r2 = head.addChild("cube_r2", ModelPartBuilder.create().uv(0, 36).cuboid(-5.0F, -3.0F, -5.0F, 10.0F, 3.0F, 10.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -4.0F, 0.0F, -0.1706F, -0.7117F, 0.0301F));

		ModelPartData cube_r3 = head.addChild("cube_r3", ModelPartBuilder.create().uv(0, 23).mirrored().cuboid(-5.0F, -3.0F, -5.0F, 10.0F, 3.0F, 10.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.0F, -2.0F, 0.0F, -0.0043F, 0.4799F, -0.0454F));

		ModelPartData cube_r4 = head.addChild("cube_r4", ModelPartBuilder.create().uv(0, 23).cuboid(-5.0F, -3.0F, -5.0F, 10.0F, 3.0F, 10.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 0.0F, 0.0F, -0.1745F, 0.0F));

		ModelPartData legRightBack = bone.addChild("legRightBack", ModelPartBuilder.create(), ModelTransform.origin(-6.0F, 0.0F, 0.0F));

		ModelPartData cube_r5 = legRightBack.addChild("cube_r5", ModelPartBuilder.create().uv(40, 39).cuboid(-2.0F, -1.0F, -1.0F, 3.0F, 7.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		ModelPartData legLeftFr = bone.addChild("legLeftFr", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -3.0F, -8.0F));

		ModelPartData cube_r6 = legLeftFr.addChild("cube_r6", ModelPartBuilder.create().uv(40, 13).cuboid(-1.0F, -4.0F, -2.0F, 3.0F, 10.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 3.0F, 0.0F, -0.2182F, -0.3054F, 0.0F));

		ModelPartData legRightFr = bone.addChild("legRightFr", ModelPartBuilder.create(), ModelTransform.origin(-6.0F, -3.0F, -8.0F));

		ModelPartData cube_r7 = legRightFr.addChild("cube_r7", ModelPartBuilder.create().uv(40, 26).cuboid(-2.0F, -4.0F, -2.0F, 3.0F, 10.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 3.0F, 0.0F, -0.2182F, 0.3054F, 0.0F));

		ModelPartData legLeftBack = bone.addChild("legLeftBack", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

		ModelPartData cube_r8 = legLeftBack.addChild("cube_r8", ModelPartBuilder.create().uv(0, 49).cuboid(-1.0F, -1.0F, -1.0F, 3.0F, 7.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}

	@Override
	public void setAngles(SnipperRenderState state) {
		this.setAngles(state.entity,state.limbSwingAnimationProgress,state.limbSwingAmplitude,state.age,state.relativeHeadYaw,state.pitch);
	}
	public void setAngles(SnipperEntity entity, float limbAngle, float limbSwingAmount, float ageInTicks, float headYaw, float headPitch) {
		this.head.roll = (float) Math.sin(ageInTicks/4f)/25f;
		this.body.roll = (float) Math.cos(ageInTicks/4f)/50f;
		this.head.yaw = headYaw/180f*3.14f/2f;
		this.head.pitch = headPitch/180f*3.14f/4f;
		this.cube_r2.yaw = headYaw/180f*3.14f/2f;
		this.cube_r2.pitch = headPitch/180f*3.14f/4f;
		float fusetime = entity.getBoomTicks();
		if(fusetime!=-1) {
			fusetime = (20 - fusetime) / 20f*3.14f;
			this.head.yaw += fusetime;
			this.head.yaw -= fusetime*2;
		}
		this.legLeftFr.roll = (float) Math.sin(ageInTicks/2f+8f)/8f*limbSwingAmount;
		this.legRightFr.roll = (float) Math.cos(ageInTicks/2f+8f)/8f*limbSwingAmount;
		this.legLeftFr.pitch = (float) Math.sin(ageInTicks/2f)/1.5f*limbSwingAmount;
		this.legRightFr.pitch = (float) Math.cos(ageInTicks/2f)/1.5f*limbSwingAmount;
		this.legLeftBack.pitch = (float) Math.cos(ageInTicks/3f)/3f*limbSwingAmount;
		this.legRightBack.pitch = (float) Math.sin(ageInTicks/3f)/3f*limbSwingAmount;
	}

}