package net.atired.monsterbooklet.client.models;// Made with Blockbench 4.12.5
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
import net.atired.monsterbooklet.client.renderstates.BlackMoldRenderState;
import net.atired.monsterbooklet.entities.BlackMoldEntity;
import net.atired.monsterbooklet.entities.YipperEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.ZombieEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3f;
public class BlackMoldModel<B extends BlackMoldRenderState> extends EntityModel<BlackMoldRenderState> {
	private final ModelPart root;
	private final ModelPart corebody;
	private final ModelPart eyeright;
	private final ModelPart eyeleft;
	private final ModelPart moldbox;
	private final ModelPart rBackLeg;
	private final ModelPart lBackLeg;
	private final ModelPart rFrontLeg;
	private final ModelPart lFrontLeg;
	private final ModelPart bone;
	public BlackMoldModel(ModelPart root) {
        super(root);
        this.root = root.getChild("root");
		this.corebody = this.root.getChild("corebody");
		this.bone = this.corebody.getChild("bone");
		this.eyeright = this.bone.getChild("eyeright");
		this.eyeleft = this.bone.getChild("eyeleft");
		this.moldbox = this.corebody.getChild("moldbox");
		this.rBackLeg = this.root.getChild("rBackLeg");
		this.lBackLeg = this.root.getChild("lBackLeg");
		this.rFrontLeg = this.root.getChild("rFrontLeg");
		this.lFrontLeg = this.root.getChild("lFrontLeg");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(4.0F, 24.0F, -4.0F));

		ModelPartData corebody = root.addChild("corebody", ModelPartBuilder.create(), ModelTransform.origin(-4.0F, -3.0F, 5.0F));

		ModelPartData bone = corebody.addChild("bone", ModelPartBuilder.create(), ModelTransform.origin(0f,0.0f,-1f));

		ModelPartData body = bone.addChild("body", ModelPartBuilder.create().uv(0, 22).cuboid(-3.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(0f,-3.0f,1f));

		ModelPartData eyeright = bone.addChild("eyeright", ModelPartBuilder.create().uv(2, 2).cuboid(-0.5F, 1.5F, 0.0F, 1.0F, 2.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-1.601F, -6.0436F, -3.1F, 0.0F, 0.0F, -0.0436F));

		ModelPartData eyeleft = bone.addChild("eyeleft", ModelPartBuilder.create().uv(2, 2).cuboid(-0.5F, 1.5F, 0.0F, 1.0F, 2.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(1.6F, -7.0F, -3.1F, 0.0F, 0.0F, 0.1745F));

		ModelPartData moldbox = corebody.addChild("moldbox", ModelPartBuilder.create().uv(3, 2).cuboid(-4.5F, -5.5F, -4.5F, 9.0F, 11.0F, 9.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -4.5F, -1.0F));

		ModelPartData rBackLeg = root.addChild("rBackLeg", ModelPartBuilder.create().uv(32, 22).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(-8.0F, -3.5F, 8.0F));

		ModelPartData lBackLeg = root.addChild("lBackLeg", ModelPartBuilder.create().uv(32, 28).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.5F, 8.0F));

		ModelPartData rFrontLeg = root.addChild("rFrontLeg", ModelPartBuilder.create().uv(24, 22).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(-8.0F, -4.5F, 0.0F));

		ModelPartData lFrontLeg = root.addChild("lFrontLeg", ModelPartBuilder.create().uv(24, 29).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -4.5F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}

	@Override
	public void setAngles(BlackMoldRenderState state) {
		super.setAngles(state);
		this.setAngles(state,state.limbSwingAnimationProgress,state.limbSwingAmplitude,state.age,state.relativeHeadYaw,state.pitch);
	}

	public void setAngles(BlackMoldRenderState state, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		BlackMoldEntity moldEntity = state.entity;

		this.rFrontLeg.pitch = (float) Math.sin(ageInTicks/6f+8f)*1.5f*limbSwingAmount;
		this.root.setOrigin(4.0F, 24.0F, -4.0F);
		if(moldEntity.hasVehicle())
			this.root.moveOrigin(new Vector3f(0.4f,0,0).rotateY(ageInTicks/4.0f+moldEntity.getId()*2.0f));
		this.lFrontLeg.pitch = (float) Math.cos(ageInTicks/6f+8f)*1.5f*limbSwingAmount;
		this.rBackLeg.roll = (float) Math.cos(ageInTicks/4f+3f)/5f*limbSwingAmount;
		this.lBackLeg.roll = (float) Math.sin(ageInTicks/4f+3f)/5f*limbSwingAmount;
		this.rBackLeg.pitch = (float) Math.cos(ageInTicks/3f+3.5f)*1.2f*limbSwingAmount;
		this.lBackLeg.pitch = (float) Math.sin(ageInTicks/3f+3.5f)*1.2f*limbSwingAmount;
		this.eyeleft.roll = (float) Math.cos(ageInTicks/6f+3f)/10f;
		this.eyeright.roll = (float) Math.sin(ageInTicks/6f+3f)/10f;
		this.moldbox.yaw =  (float)Math.sin(ageInTicks/12.0f)/4.0f;
		this.bone.roll = (float) Math.sin(ageInTicks/4f)/25f;
		this.moldbox.yScale = 1.0f;
		this.moldbox.xScale=(float) (1+Math.sin(ageInTicks/10f)/12f);
		this.moldbox.zScale=(float) (1+Math.sin(ageInTicks/10f)/12f);
		this.bone.yaw = netHeadYaw/180f*3.14f;
		this.bone.pitch = headPitch/180f*3.14f/2f;

		this.root.xScale = 1.0f;
		this.root.zScale = 1.0f;
		this.root.yaw =0;
		if(moldEntity.getMoldTicks()<5&&moldEntity.getMoldTicks()!=-1){
			float scale = (moldEntity.getMoldTicks()+state.tickDelta)/5.0f;
			this.root.xScale = scale;
			this.root.zScale = scale;
			this.root.moveOrigin(new Vector3f(-4.0f*(1-scale),0f,4.0f*(1-scale)));
			this.root.yaw = (1.0f-scale)*1.28f;
		}
	}


}