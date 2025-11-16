package net.atired.monsterbooklet.client.models;

import net.atired.monsterbooklet.client.renderstates.BlackMoldRenderState;
import net.atired.monsterbooklet.client.renderstates.BucketHeadRenderState;
import net.atired.monsterbooklet.entities.BucketHeadEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.DrownedEntityModel;
import net.minecraft.client.render.entity.model.ZombieEntityModel;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.ZombieEntity;

public class BucketHeadModel<B extends BucketHeadRenderState> extends ZombieEntityModel<BucketHeadRenderState> {
    public BucketHeadModel(ModelPart modelPart) {
        super(modelPart);

    }
    public static ModelData getModelData(Dilation dilation, float pivotOffsetY) {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -6.0F, -4.0F, 8.0F, 6.0F, 8.0F, dilation), ModelTransform.origin(0.0F, 0.0F + pivotOffsetY, 0.0F));
        head.addChild("hat", ModelPartBuilder.create().uv(0, 32).cuboid(-4.0F, -12.0F, -4.5F, 8.0F, 12.0F, 8.0F, dilation.add(0.9F)), ModelTransform.origin(0.0F, 0.0F + 0.0f, 0.0F));
        modelPartData.addChild("body", ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, dilation), ModelTransform.origin(0.0F, 0.0F + pivotOffsetY, 0.0F));
        modelPartData.addChild("right_arm", ModelPartBuilder.create().uv(40, 16).cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation), ModelTransform.origin(-5.0F, 2.0F + pivotOffsetY, 0.0F));
        modelPartData.addChild("left_arm", ModelPartBuilder.create().uv(40, 16).mirrored().cuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation), ModelTransform.origin(5.0F, 2.0F + pivotOffsetY, 0.0F));
        modelPartData.addChild("right_leg", ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation), ModelTransform.origin(-1.9F, 12.0F + pivotOffsetY, 0.0F));
        modelPartData.addChild("left_leg", ModelPartBuilder.create().uv(0, 16).mirrored().cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation), ModelTransform.origin(1.9F, 12.0F + pivotOffsetY, 0.0F));
        return modelData;
    }
    @Override
    public void setAngles(BucketHeadRenderState state) {
        super.setAngles(state);
        this.setAngles(state,state.limbSwingAnimationProgress,state.limbSwingAmplitude,state.age,state.relativeHeadYaw,state.pitch);
    }
    public void setAngles(BucketHeadRenderState state, float f, float g, float h, float i, float j) {
        BucketHeadEntity hostileEntity = state.entity;
        if(hostileEntity.getCharging()==2){
            leftArm.pitch = -0.8f;
            rightArm.pitch = -0.8f;
            leftArm.yaw = 0.5f;
            rightArm.yaw = -0.5f;
        }
        if(hostileEntity.isCharging() || hostileEntity.getChargingTicks()>0){
            int tickactual = 7;
            if(hostileEntity.getChargingTicks()>0){
                tickactual = hostileEntity.getChargingTicks();
            }
            float ticks = (7-tickactual)/2f;
            leftArm.pitch = 2.15f+ticks;
            rightArm.pitch = 2.15f+ticks;
            head.originZ = 0.4f*(tickactual/7f);
            body.originY +=1.5f*(tickactual/7f);
            body.pitch = -0.5f*(tickactual/7f);
            this.rightLeg.originZ = -4.0F*(tickactual)/7f;
            this.leftLeg.originZ = -4.0F*(tickactual)/7f;
            leftArm.yaw = -0.7f;
            rightArm.yaw = 0.7f;
            leftArm.originZ = 4.0f;
            rightArm.originZ = 4.0f;
        }
        else{
            leftArm.originZ = -1.0f;
            rightArm.originZ = -1.0f;
        }
        if(!hostileEntity.getEquippedStack(EquipmentSlot.HEAD).isEmpty()){
            hat.visible = false;
        }
        else{
            hat.visible = true;
        }
        hat.pitch -=0.2f;
    }
}
