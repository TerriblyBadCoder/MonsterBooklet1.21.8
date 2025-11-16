package net.atired.monsterbooklet.client.models;

import net.atired.monsterbooklet.client.renderstates.GlowMosqoRenderState;
import net.atired.monsterbooklet.client.renderstates.SnipperRenderState;
import net.atired.monsterbooklet.entities.GlowMosqoEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.PathAwareEntity;

// Made with Blockbench 4.11.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class GlowMosqoModel<G extends GlowMosqoRenderState> extends EntityModel<G> {
	private final ModelPart body;
	private final ModelPart wingleft;
	private final ModelPart wingright;
	private final ModelPart mainbody;
	public GlowMosqoModel(ModelPart root) {
		super(root,RenderLayer::getEntityTranslucent);
		this.body =root.getChild("body");
		this.mainbody = this.body.getChild("mainbody_r1");
		this.wingleft = this.body.getChild("wingleft");
		this.wingright = this.body.getChild("wingright");
	}
	public static TexturedModelData getTexturedModelData(float dilation) {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));

		ModelPartData mainbody_r1 = body.addChild("mainbody_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -6.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(dilation)), ModelTransform.of(0.0F, -2.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		ModelPartData mainbody_r2 = body.addChild("mainbody_r2", ModelPartBuilder.create().uv(0, 32).cuboid(-4.0F, -6.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(dilation+0.1f)), ModelTransform.of(0.0F, -2.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		ModelPartData nose_r1 = body.addChild("nose_r1", ModelPartBuilder.create().uv(0, 3).cuboid(-6.25F, -7.0F, -18.25F, 0.0F, 6.0F, 15.0F, new Dilation(0.0F)), ModelTransform.of(6.25F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0436F));

		ModelPartData wingleft = body.addChild("wingleft", ModelPartBuilder.create(), ModelTransform.origin(-0.5F, -6.0F, 3.0F));

		ModelPartData wingleft_r1 = wingleft.addChild("wingleft_r1", ModelPartBuilder.create().uv(5, 25).cuboid(-2.5F, 0.0F, 0.0F, 5.0F, 0.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 3.0F, -2.0F, -0.8123F, 0.0433F, 1.6118F));

		ModelPartData wingright = body.addChild("wingright", ModelPartBuilder.create(), ModelTransform.origin(0.5F, -6.0F, 3.0F));

		ModelPartData wingright_r1 = wingright.addChild("wingright_r1", ModelPartBuilder.create().uv(5, 25).mirrored().cuboid(-2.5F, 0.0F, 0.0F, 5.0F, 0.0F, 6.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(2.0F, 3.0F, -2.0F, -0.8123F, -0.0433F, -1.6118F));
		return TexturedModelData.of(modelData, 32, 48);
	}
	@Override
	public void setAngles(GlowMosqoRenderState state) {
		this.setAngles(state.entity,state.limbSwingAnimationProgress,state.limbSwingAmplitude,state.age,state.relativeHeadYaw,state.pitch);
	}
	public void setAngles(GlowMosqoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.body.yaw = netHeadYaw/180f*3.14f;
		this.body.pitch= headPitch/180f*3.14f;
		float angle = (float) (Math.sin(ageInTicks*2f)*0.4f);
		float angle2 = (float) (Math.cos(ageInTicks*2f)*0.4f);
		this.wingright.roll = -1.0F+angle;
		this.wingleft.roll = 1.0F+angle2;
		this.mainbody.xScale = (float) (0.95f+Math.sin(ageInTicks/2.1f)/20f);
		this.mainbody.zScale = this.mainbody.xScale;
		this.mainbody.yScale =this.mainbody.zScale;
		this.mainbody.roll = (float) Math.cos(ageInTicks/12.5f)/7f;
	}

}