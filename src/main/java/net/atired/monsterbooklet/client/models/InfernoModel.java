package net.atired.monsterbooklet.client.models;// Made with Blockbench 4.12.1
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
import net.atired.monsterbooklet.client.renderstates.InfernoRenderState;
import net.atired.monsterbooklet.client.renderstates.SnipperRenderState;
import net.atired.monsterbooklet.entities.InfernoEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.HostileEntity;

public class InfernoModel<I extends InfernoRenderState> extends EntityModel<InfernoRenderState> {
	private final ModelPart body;
	private final ModelPart trulyupper;
	private final ModelPart upperrods;
	private final ModelPart lowerrods;
	private final ModelPart uppestrods;
	private final ModelPart upperrod1;
	private final ModelPart upperrod2;
	private final ModelPart upperrod4;
	private final ModelPart upperrod3;
	private final ModelPart head;
	public InfernoModel(ModelPart root) {
		super(root);
		this.body = root.getChild("body");
		this.trulyupper = this.body.getChild("trulyupper");
		this.upperrods = this.trulyupper.getChild("upperrods");
		this.lowerrods = this.body.getChild("lowerrods");
		this.uppestrods = this.body.getChild("uppestrods");
		this.upperrod1 = this.uppestrods.getChild("upperrod1");
		this.upperrod2 = this.uppestrods.getChild("upperrod2");
		this.upperrod4 = this.uppestrods.getChild("upperrod4");
		this.upperrod3 = this.uppestrods.getChild("upperrod3");
		this.head = this.body.getChild("head");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));

		ModelPartData trulyupper = body.addChild("trulyupper", ModelPartBuilder.create(), ModelTransform.of(0.0F, -13.0F, 0.0F, 0.0F, -2.618F, 0.0F));

		ModelPartData upperrods = trulyupper.addChild("upperrods", ModelPartBuilder.create(), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2182F));

		ModelPartData cube_r1 = upperrods.addChild("cube_r1", ModelPartBuilder.create().uv(10, 29).cuboid(8.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, -3.1416F, 0.6283F, -2.9234F));

		ModelPartData cube_r2 = upperrods.addChild("cube_r2", ModelPartBuilder.create().uv(10, 29).cuboid(8.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 1.2566F, 0.2182F));

		ModelPartData cube_r3 = upperrods.addChild("cube_r3", ModelPartBuilder.create().uv(10, 29).cuboid(8.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, -3.1416F, -0.6283F, -2.9234F));

		ModelPartData cube_r4 = upperrods.addChild("cube_r4", ModelPartBuilder.create().uv(10, 29).cuboid(8.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, -1.2566F, 0.2182F));

		ModelPartData cube_r5 = upperrods.addChild("cube_r5", ModelPartBuilder.create().uv(10, 29).cuboid(8.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2182F));

		ModelPartData lowerrods = body.addChild("lowerrods", ModelPartBuilder.create(), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 2.618F, 0.0F));

		ModelPartData cube_r6 = lowerrods.addChild("cube_r6", ModelPartBuilder.create().uv(10, 29).cuboid(3.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 2.7829F, 1.0075F, 2.7242F));

		ModelPartData cube_r7 = lowerrods.addChild("cube_r7", ModelPartBuilder.create().uv(10, 29).cuboid(3.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, -2.7829F, -1.0075F, 2.7242F));

		ModelPartData cube_r8 = lowerrods.addChild("cube_r8", ModelPartBuilder.create().uv(10, 29).cuboid(3.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2182F));

		ModelPartData uppestrods = body.addChild("uppestrods", ModelPartBuilder.create(), ModelTransform.of(0.0F, -9.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		ModelPartData upperrod1 = uppestrods.addChild("upperrod1", ModelPartBuilder.create(), ModelTransform.of(0.0F, -5.5F, 6.0F, -0.3491F, 0.0F, 0.0F));

		ModelPartData cube_r9 = upperrod1.addChild("cube_r9", ModelPartBuilder.create().uv(0, 22).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData cube_r10 = upperrod1.addChild("cube_r10", ModelPartBuilder.create().uv(0, 28).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 2.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData upperrod2 = uppestrods.addChild("upperrod2", ModelPartBuilder.create().uv(0, 28).cuboid(-1.0F, -2.5F, -3.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F))
		.uv(0, 22).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.5F, -6.0F, 0.3491F, 0.0F, 0.0F));

		ModelPartData upperrod4 = uppestrods.addChild("upperrod4", ModelPartBuilder.create(), ModelTransform.of(0.0F, -5.5F, 0.0F, 0.0F, 1.5708F, 0.3491F));

		ModelPartData cube_r11 = upperrod4.addChild("cube_r11", ModelPartBuilder.create().uv(0, 22).mirrored().cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.0F, -2.0521F, 5.6382F, 0.0F, -3.1416F, 0.0F));

		ModelPartData cube_r12 = upperrod4.addChild("cube_r12", ModelPartBuilder.create().uv(0, 28).mirrored().cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.0F, -2.0521F, 7.6382F, 0.0F, -3.1416F, 0.0F));

		ModelPartData upperrod3 = uppestrods.addChild("upperrod3", ModelPartBuilder.create(), ModelTransform.of(0.0F, -5.5F, 0.0F, 0.0F, -1.5708F, -0.3491F));

		ModelPartData cube_r13 = upperrod3.addChild("cube_r13", ModelPartBuilder.create().uv(0, 22).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -2.0521F, 5.6382F, 0.0F, 3.1416F, 0.0F));

		ModelPartData cube_r14 = upperrod3.addChild("cube_r14", ModelPartBuilder.create().uv(0, 28).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -2.0521F, 7.6382F, 0.0F, 3.1416F, 0.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-5.0F, -9.0F, -5.0F, 10.0F, 9.0F, 10.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -16.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(InfernoRenderState state) {
		this.setAngles(state.entity,state.limbSwingAnimationProgress,state.limbSwingAmplitude,state.age,state.relativeHeadYaw,state.pitch);
	}
	public void setAngles(InfernoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.roll = (float) Math.cos(ageInTicks/12f)/30;
		this.head.yaw = netHeadYaw/180f*3.14f+(float) Math.sin(ageInTicks/4f)/70f;
		this.head.pitch = headPitch/180f*3.14f;
		this.trulyupper.yaw = ageInTicks/4f;
		this.uppestrods.yaw = -ageInTicks/3f;
		this.trulyupper.originY = -13.0f+(float) Math.cos(ageInTicks/15f+2)*1.5f;
		this.uppestrods.roll = 0;
		this.uppestrods.pitch = 0;
		this.trulyupper.pitch =0;
		this.trulyupper.roll =0;
		if(entity.isOnFire()){
			this.trulyupper.yaw = ageInTicks/2f;
			this.trulyupper.pitch = (float) (Math.cos(ageInTicks/2f+2)/40f);

			this.uppestrods.pitch = (float) Math.sin(ageInTicks/3f)/40;
			this.uppestrods.roll = (float) Math.cos(ageInTicks/3f)/40;
		}
		this.lowerrods.yaw = ageInTicks/2f;
	}
}