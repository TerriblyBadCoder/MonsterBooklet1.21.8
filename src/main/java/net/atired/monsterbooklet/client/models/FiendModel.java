// Made with Blockbench 4.12.2
// Exported for Minecraft version 1.17+ for Yarn
package net.atired.monsterbooklet.client.models;

import net.atired.monsterbooklet.client.renderstates.BucketHeadRenderState;
import net.atired.monsterbooklet.client.renderstates.FiendRenderState;
import net.atired.monsterbooklet.entities.FiendEntity;
import net.minecraft.block.Blocks;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.math.MathHelper;

// Paste this class into your mod and generate all required imports
public class FiendModel<F extends FiendRenderState> extends EntityModel<FiendRenderState> {
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart lleg;
	private final ModelPart rleg;
	private final ModelPart larm;
	private final ModelPart rarm;
	public FiendModel(ModelPart root) {
		super(root);
		this.root = root.getChild("root");
		this.head = this.root.getChild("head");
		this.body = this.root.getChild("body");
		this.lleg = this.root.getChild("lleg");
		this.rleg = this.root.getChild("rleg");
		this.larm = this.root.getChild("larm");
		this.rarm = this.root.getChild("rarm");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(-0.5F, 14.3478F, -3.971F));

		ModelPartData head = root.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.75F, -7.0F, -5.5F, 10.0F, 7.0F, 9.0F, new Dilation(0.0F)), ModelTransform.origin(0.25F, -1.3478F, -1.529F));

		ModelPartData cube_r1 = head.addChild("cube_r1", ModelPartBuilder.create().uv(1, 46).cuboid(-5.0F, -8.0F, -6.0F, 11.0F, 8.0F, 10.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

		ModelPartData body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.origin(1.0F, 4.6522F, 1.971F));

		ModelPartData cube_r2 = body.addChild("cube_r2", ModelPartBuilder.create().uv(0, 16).cuboid(-5.0F, -9.0F, -2.0F, 9.0F, 8.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 0.0F, 0.48F, 0.0F, 0.0F));

		ModelPartData cube_r3 = body.addChild("cube_r3", ModelPartBuilder.create().uv(2, 82).cuboid(-5.0F, -2.0F, -3.5F, 11.0F, 6.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, -4.6522F, -1.971F, 0.2618F, 0.0F, 0.0F));

		ModelPartData lleg = root.addChild("lleg", ModelPartBuilder.create().uv(30, 16).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(3.0F, 3.6522F, 1.471F));

		ModelPartData rleg = root.addChild("rleg", ModelPartBuilder.create().uv(24, 30).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, 3.6522F, 1.471F));

		ModelPartData larm = root.addChild("larm", ModelPartBuilder.create(), ModelTransform.origin(6.0F, -1.1752F, 0.3064F));

		ModelPartData cube_r4 = larm.addChild("cube_r4", ModelPartBuilder.create().uv(12, 30).cuboid(-1.0F, -1.0F, -1.0F, 3.0F, 9.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 0.8274F, 0.6646F, 1.0908F, 0.0F, 0.0F));

		ModelPartData rarm = root.addChild("rarm", ModelPartBuilder.create(), ModelTransform.origin(-5.0F, -1.1752F, 0.3064F));

		ModelPartData cube_r5 = rarm.addChild("cube_r5", ModelPartBuilder.create().uv(0, 30).cuboid(-2.0F, -1.0F, -1.0F, 3.0F, 9.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 0.8274F, 0.6646F, 1.0908F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 96);
	}
	@Override
	public void setAngles(FiendRenderState state) {
		this.setAngles(state.entity,state.limbSwingAnimationProgress,state.limbSwingAmplitude,state.age,state.relativeHeadYaw,state.pitch);
	}
	public void setAngles(FiendEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw/180f*3.14f;
		this.head.originY = -1.3478F;
		this.head.originZ =-1.529F;
		this.head.pitch = headPitch/180f*3.14f;
		this.lleg.pitch = -(float) (Math.sin(ageInTicks/1.5f)*limbSwingAmount)/2;
		this.rleg.pitch = (float) (Math.sin(ageInTicks/1.5f)*limbSwingAmount)/2;
		this.larm.yaw=0;
		this.rarm.yaw =0;
		this.larm.pitch = 0;
		this.rarm.pitch = 0;
		if(entity.getBlockState().isAir())
		{
			double v = Math.sin(ageInTicks / 2f + 2) * limbSwingAmount/3;
			float swing = 0.0f;

				swing = MathHelper.lerp(1f-Math.abs(entity.handSwingProgress-0.5f)*2f,0f,1.2f);


			this.larm.pitch = (float) (-1.4f+(float)v-swing);
			this.rarm.pitch = (float) (-1.4f-(float)v-swing);
		}
		if(entity.getWindupTicks()<-1){
			this.head.pitch *= 0.4f;
			this.head.yaw-=0.8f;
			this.head.pitch+=0.8f;
			this.head.originY = 0;
			this.head.originZ = -3;
			this.larm.pitch = -(float) (Math.sin(ageInTicks/1.5f))-1.5f;
			this.rarm.pitch = (float) (Math.sin(ageInTicks/1.5f))-1.5f;
		}
		this.head.yaw+=(float) (Math.cos(ageInTicks/15f))/10;
		this.rarm.pitch+=(float) (Math.cos(ageInTicks/20f))/10;
		this.rarm.roll=(float) (Math.cos(ageInTicks/20f))/30;
		this.larm.pitch+=(float) (Math.sin(ageInTicks/20f))/10;
		this.larm.roll=-(float) (Math.sin(ageInTicks/20f))/30;
	}


}