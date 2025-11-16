package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.client.renderstates.FiendThrownEntityRenderState;
import net.atired.monsterbooklet.entities.FiendEntity;
import net.atired.monsterbooklet.entities.FiendThrownBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ProjectileEntityRenderer;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.joml.Quaternionf;

import java.util.List;

public class FiendThrownEntityRenderer extends EntityRenderer<FiendThrownBlockEntity, FiendThrownEntityRenderState> {
    private final BlockRenderManager blockRenderManager;
    public FiendThrownEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.blockRenderManager = context.getBlockRenderManager();
    }

    @Override
    public void updateRenderState(FiendThrownBlockEntity entity, FiendThrownEntityRenderState state, float tickProgress) {
        state.projectile = entity;
        super.updateRenderState(entity, state, tickProgress);
    }

    @Override
    public void render(FiendThrownEntityRenderState state, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        super.render(state, matrices, vertexConsumers, light);
        FiendThrownBlockEntity thrownBlockEntity = state.projectile;
        if(thrownBlockEntity==null){
            return;
        }
        float tickDelta = state.tickDelta;
        World world = thrownBlockEntity.getWorld();
        BlockState blockState = thrownBlockEntity.getBlockState();
        BlockPos blockPos = thrownBlockEntity.getBlockPos();
        float y = thrownBlockEntity.getYaw(tickDelta)/180f*3.14f;
        float p = thrownBlockEntity.getPitch(tickDelta)/180f*3.14f;
        matrices.push();

        matrices.multiply(new Quaternionf().rotationYXZ(y,p,(thrownBlockEntity.age+tickDelta)/1.4f));
        matrices.translate(-0.5f,-0.5f,-0.5f);
        List<BlockModelPart> list = this.blockRenderManager.getModel(blockState).getParts(Random.create(blockState.getRenderingSeed(BlockPos.ORIGIN)));
        this.blockRenderManager.getModelRenderer().render(world,list, blockState, blockPos, matrices, vertexConsumers.getBuffer(RenderLayers.getMovingBlockLayer(blockState)), false, OverlayTexture.DEFAULT_UV);

        matrices.pop();
    }

    @Override
    public FiendThrownEntityRenderState createRenderState() {
        return new FiendThrownEntityRenderState();
    }

}
