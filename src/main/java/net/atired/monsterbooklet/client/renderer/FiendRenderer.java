package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.models.FiendModel;
import net.atired.monsterbooklet.client.renderstates.FiendRenderState;
import net.atired.monsterbooklet.entities.FiendEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.FallingBlockEntityRenderer;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import net.minecraft.world.World;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.List;
import java.util.function.Consumer;

public class FiendRenderer extends MobEntityRenderer<FiendEntity, FiendRenderState, FiendModel<FiendRenderState>> {
    private final BlockRenderManager blockRenderManager;

    private static final Identifier FIEND_LOCATION = MonsterBooklet.id("textures/entity/fiend.png");
    public FiendRenderer(EntityRendererFactory.Context ctx, FiendModel<FiendRenderState> model, float shadowRadius) {
        super(ctx, model, shadowRadius);
        this.blockRenderManager = ctx.getBlockRenderManager();
    }

    @Override
    public void render(FiendRenderState livingEntityRenderState, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        render(livingEntityRenderState.entity,livingEntityRenderState.tickDelta,livingEntityRenderState.tickDelta,matrixStack,vertexConsumerProvider,i);
        super.render(livingEntityRenderState, matrixStack, vertexConsumerProvider, i);
    }

    @Override
    public FiendRenderState createRenderState() {
        return new FiendRenderState();
    }

    @Override
    public Identifier getTexture(FiendRenderState state) {
       return FIEND_LOCATION;
    }

    @Override
    public void updateRenderState(FiendEntity livingEntity, FiendRenderState livingEntityRenderState, float f) {
        livingEntityRenderState.entity = livingEntity;
        livingEntityRenderState.tickDelta = f;
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
    }

    public void render(FiendEntity livingEntity, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        BlockRenderView world = livingEntity.getWorld();
        BlockState blockState = livingEntity.getBlockState();
        BlockPos blockPos = livingEntity.getBlockPos();
        float h = -MathHelper.lerpAngleDegrees(g, livingEntity.lastBodyYaw, livingEntity.bodyYaw)/180f*3.14f;

        matrixStack.push();
        float zrot =0;
        float xrot = 0;
        if(livingEntity.deathTime>0){
            float f2 = ((float)livingEntity.deathTime + g - 1.0F) / 20.0F * 1.6F;
            f2 = MathHelper.sqrt(f2);
            if (f2 > 1.0F) {
                f2 = 1.0F;
            }

            zrot = f2 * 0.5f*3.14f;
        }
        if(livingEntity.getWindupTicks()>0){
            xrot=((float)livingEntity.getWindupTicks()+g)/2.5f;
        }
        matrixStack.multiply(new Quaternionf().rotationZYX(-zrot,h,0));

        matrixStack.translate(0,xrot/6f,0);
        matrixStack.translate(-0.325,0.4,-0.6);
        matrixStack.multiply(new Quaternionf().rotationX(xrot),0.325f*1.34f,0.2f,0.6f*1.34f);
        matrixStack.scale(0.65f,0.65f,0.65f);
        List<BlockModelPart> list = this.blockRenderManager.getModel(blockState).getParts(Random.create(blockState.getRenderingSeed(BlockPos.ORIGIN)));

        this.blockRenderManager.getModelRenderer().render(world, list, blockState, blockPos, matrixStack, vertexConsumerProvider.getBuffer(RenderLayers.getMovingBlockLayer(blockState)), false, OverlayTexture.DEFAULT_UV);
        matrixStack.pop();
    }

}
