package net.atired.monsterbooklet.client.models;

import net.atired.monsterbooklet.client.renderstates.BucketHeadRenderState;
import net.atired.monsterbooklet.client.renderstates.YipperRenderState;
import net.atired.monsterbooklet.entities.YipperEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3f;

public class YipperModel<Y extends YipperRenderState> extends EntityModel<YipperRenderState> {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart alllegs;
	private final ModelPart leg;
	private final ModelPart bone;
	private final ModelPart leg2;
	private final ModelPart bone2;
	private final ModelPart leg3;
	private final ModelPart bone3;
	private final ModelPart leg4;
	private final ModelPart bone4;
	private final ModelPart leg5;
	private final ModelPart bone5;

	public ModelPart getHead() {
		return this.head;
	}

	public YipperModel(ModelPart root) {
		super(root);
		this.body = root.getChild("body");
		this.head = this.body.getChild("head");
		this.alllegs = this.body.getChild("alllegs");
		this.leg = this.alllegs.getChild("leg");
		this.bone = this.leg.getChild("bone");
		this.leg2 = this.alllegs.getChild("leg2");
		this.bone2 = this.leg2.getChild("bone2");
		this.leg3 = this.alllegs.getChild("leg3");
		this.bone3 = this.leg3.getChild("bone3");
		this.leg4 = this.alllegs.getChild("leg4");
		this.bone4 = this.leg4.getChild("bone4");
		this.leg5 = this.alllegs.getChild("leg5");
		this.bone5 = this.leg5.getChild("bone5");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 20).cuboid(-5.0F, -16.0F, -4.0F, 10.0F, 6.0F, 8.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 24.0F, 0.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-6.0F, -5.5F, -6.0F, 12.0F, 6.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -16.0F, 0.0F, -0.0436F, -0.0019F, -0.0436F));

		ModelPartData alllegs = body.addChild("alllegs", ModelPartBuilder.create(), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		ModelPartData leg = alllegs.addChild("leg", ModelPartBuilder.create(), ModelTransform.of(-0.25F, -9.25F, 0.0F, 0.0F, 1.2566F, 0.0F));

		ModelPartData bone = leg.addChild("bone", ModelPartBuilder.create().uv(1, 36).cuboid(-1.75F, -1.75F, -2.0F, 6.0F, 4.0F, 4.0F, new Dilation(0.0F))
		.uv(25, 36).cuboid(-1.75F, 2.25F, -2.0F, 4.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-7.0F, 0.0F, 0.0F));

		ModelPartData leg2 = alllegs.addChild("leg2", ModelPartBuilder.create(), ModelTransform.of(-0.25F, -9.25F, 0.0F, 0.0F, 2.5133F, 0.0F));

		ModelPartData bone2 = leg2.addChild("bone2", ModelPartBuilder.create().uv(1, 36).cuboid(-1.75F, -1.75F, -2.0F, 6.0F, 4.0F, 4.0F, new Dilation(0.0F))
		.uv(25, 36).cuboid(-1.75F, 2.25F, -2.0F, 4.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-7.0F, 0.0F, 0.0F));

		ModelPartData leg3 = alllegs.addChild("leg3", ModelPartBuilder.create(), ModelTransform.of(-0.25F, -9.25F, 0.0F, 0.0F, -2.5133F, 0.0F));

		ModelPartData bone3 = leg3.addChild("bone3", ModelPartBuilder.create().uv(1, 36).cuboid(-1.75F, -1.75F, -2.0F, 6.0F, 4.0F, 4.0F, new Dilation(0.0F))
		.uv(25, 36).cuboid(-1.75F, 2.25F, -2.0F, 4.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-7.0F, 0.0F, 0.0F));

		ModelPartData leg4 = alllegs.addChild("leg4", ModelPartBuilder.create(), ModelTransform.of(-0.25F, -9.25F, 0.0F, 0.0F, -1.2566F, 0.0F));

		ModelPartData bone4 = leg4.addChild("bone4", ModelPartBuilder.create().uv(1, 36).cuboid(-1.75F, -1.75F, -2.0F, 6.0F, 4.0F, 4.0F, new Dilation(0.0F))
		.uv(25, 36).cuboid(-1.75F, 2.25F, -2.0F, 4.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-7.0F, 0.0F, 0.0F));

		ModelPartData leg5 = alllegs.addChild("leg5", ModelPartBuilder.create(), ModelTransform.origin(-0.25F, -9.25F, 0.0F));

		ModelPartData bone5 = leg5.addChild("bone5", ModelPartBuilder.create().uv(1, 36).cuboid(-1.75F, -1.75F, -2.0F, 6.0F, 4.0F, 4.0F, new Dilation(0.0F))
		.uv(25, 36).cuboid(-1.75F, 2.25F, -2.0F, 4.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-7.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(YipperRenderState state) {
		this.setAngles(state.entity,state.limbSwingAnimationProgress,state.limbSwingAmplitude,state.age,state.relativeHeadYaw,state.pitch);
	}
	public void setAngles(YipperEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.roll = (float) Math.sin(ageInTicks/4f)/25f;
		this.head.yaw = netHeadYaw/180f*3.14f;
		this.head.pitch = headPitch/180f*3.14f/2f;
		float handSwingProgress = entity.handSwingProgress;
		this.leg2.originY =(float) (Math.sin(ageInTicks/5f)/15f)-9.25F;
		this.leg3.originY =(float) (Math.cos(ageInTicks/5f)/15f)-9.25F;
		if(handSwingProgress<0.5f){
			this.body.originY = 24.0F-(handSwingProgress*4);
			this.alllegs.originY = handSwingProgress*4;
		}
		else{
			this.body.originY = 24.0F-((1-handSwingProgress)*4);
			this.alllegs.originY = (1-handSwingProgress)*4;
		}
		this.bone2.roll = (float) Math.sin(ageInTicks/2f+8f)/2f*limbSwingAmount;
		this.bone3.roll = (float) Math.sin(ageInTicks/2f+8f)/2f*limbSwingAmount;
		this.bone5.roll = (float) Math.sin(ageInTicks/1.5f+8f)/5f*limbSwingAmount;
		this.bone4.pitch = (float) Math.sin(ageInTicks/3f+10f)/4f*limbSwingAmount;
		this.bone.pitch = (float) Math.cos(ageInTicks/3f+10f)/4f*limbSwingAmount;
		this.bone4.roll = (float) Math.sin(ageInTicks/3f+10f)/2f*limbSwingAmount;
		this.bone.roll = (float) Math.cos(ageInTicks/3f+10f)/2f*limbSwingAmount;
	}

}