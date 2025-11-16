package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.renderstates.GiantFlameProjectileRenderState;
import net.atired.monsterbooklet.entities.GiantFlameBallProjectile;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class FlameBallRenderer extends EntityRenderer<GiantFlameBallProjectile, GiantFlameProjectileRenderState> {
    private static final Vector3f ROTATION_VECTOR = (new Vector3f(0.5F, 0.5F, 0.5F)).normalize();
    private static final Vector3f TRANSFORM_VECTOR = new Vector3f(-1.0F, -1.0F, 0.0F);
    public static final Identifier TEXTURE = MonsterBooklet.id("textures/misc/dirt.png");
    public static final Identifier TEXTURETIPS = MonsterBooklet.id("textures/misc/tip.png");
    public FlameBallRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    @Override
    public void render(GiantFlameProjectileRenderState state, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        GiantFlameBallProjectile entity = state.projectile;
        float tickDelta = state.tickDelta;
        if (entity.hasTrail()) {
            double x = MathHelper.lerp(tickDelta, entity.lastRenderX, entity.getX());
            double y = MathHelper.lerp(tickDelta, entity.lastRenderY, entity.getY());
            double z = MathHelper.lerp(tickDelta, entity.lastRenderZ, entity.getZ());
            matrices.push();
            matrices.translate(-x, -y, -z);
            renderTrail(entity,tickDelta,matrices,vertexConsumers,1f,1,1,1f,light,0);
            matrices.translate(x, y, z);
            matrices.pop();
        }

        super.render(state, matrices, vertexConsumers, light);
    }

    @Override
    public void updateRenderState(GiantFlameBallProjectile entity, GiantFlameProjectileRenderState state, float tickProgress) {
        state.projectile = entity;
        state.tickDelta = tickProgress;
        super.updateRenderState(entity, state, tickProgress);
    }

    @Override
    public GiantFlameProjectileRenderState createRenderState() {
        return new GiantFlameProjectileRenderState();
    }

    @Override
    public boolean shouldRender(GiantFlameBallProjectile entity, Frustum frustum, double x, double y, double z) {
        return super.shouldRender(entity,frustum,x,y,z);
    }

    private void renderTrail(GiantFlameBallProjectile entityIn, float partialTicks, MatrixStack poseStack, VertexConsumerProvider bufferIn, float trailR, float trailG, float trailB, float trailA, int packedLightIn, float addedrot) {
        int sampleSize = 12;
        float trailHeight = 1F;
        Vec3d drawFrom = entityIn.getTrailPosition(0, partialTicks);

        VertexConsumer vertexconsumer2 = bufferIn.getBuffer(RenderLayer.getEntityTranslucent(TEXTURETIPS));
        Vec3d dir =entityIn.getTrailPosition(1, partialTicks).subtract(drawFrom).normalize();
        float yRot = (float) Math.atan2(dir.x, dir.z);
        float pitch = (float)Math.asin(-dir.y);
        List<Vec3d> oldPositions= new ArrayList<>(List.of());
        MatrixStack.Entry posestack$pose = poseStack.peek();
        Matrix4f matrix4f = posestack$pose.getPositionMatrix();
        List<Consumer<Quaternionf>> OLDquaternionfConsumer = List.of(rot(yRot,0,pitch),rot(yRot,1.57f,pitch),rot(yRot,3.14f,pitch),rot(yRot,3.14f+1.57f,pitch));
        for(Consumer<Quaternionf> quaternionfConsumer : OLDquaternionfConsumer)
        {
            Quaternionf $$8 = (new Quaternionf()).setAngleAxis(0.0F, ROTATION_VECTOR.x(), ROTATION_VECTOR.y(), ROTATION_VECTOR.z());
            quaternionfConsumer.accept($$8);
            $$8.transform(TRANSFORM_VECTOR);
            oldPositions.add(new Vec3d(new Vector3f(trailHeight/2f, 0, 0).rotate($$8)).add(drawFrom));

        }
        packedLightIn = 250;
        vertexconsumer2.vertex(matrix4f, (float) oldPositions.get(0).x, (float) oldPositions.get(0).y, (float) oldPositions.get(0).z).color(trailR, trailG, trailB, trailA).texture(0f, 0f).overlay(OverlayTexture.DEFAULT_UV).light(packedLightIn).normal(posestack$pose, 0F, 1.0f, 0.0F);
        vertexconsumer2.vertex(matrix4f, (float) oldPositions.get(1).x, (float) oldPositions.get(1).y, (float) oldPositions.get(1).z).color(trailR, trailG, trailB,  trailA).texture(1.0f, 0f).overlay(OverlayTexture.DEFAULT_UV).light(packedLightIn).normal(posestack$pose, 0F, 1.0f, 0.0F);
        vertexconsumer2.vertex(matrix4f, (float) oldPositions.get(2).x, (float) oldPositions.get(2).y, (float) oldPositions.get(2).z).color(trailR, trailG, trailB,  trailA).texture(1.0f,  1.0f).overlay(OverlayTexture.DEFAULT_UV).light(packedLightIn).normal(posestack$pose, 0F, 1.0f, 0.0F);
        vertexconsumer2.vertex(matrix4f, (float) oldPositions.get(3).x, (float) oldPositions.get(3).y, (float) oldPositions.get(3).z).color(trailR, trailG, trailB,  trailA).texture(0f, 1.0f).overlay(OverlayTexture.DEFAULT_UV).light(packedLightIn).normal(posestack$pose, 0F, 1.0f, 0.0F);
        VertexConsumer vertexconsumer = bufferIn.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        for(int samples = 0; samples < sampleSize; samples++) {
            Vec3d sample = entityIn.getTrailPosition(samples + 1, partialTicks);
            dir =sample.subtract(entityIn.getTrailPosition(samples, partialTicks)).normalize();
            yRot = (float) Math.atan2(dir.x, dir.z);
            pitch = (float)Math.asin(-dir.y);
            List<Consumer<Quaternionf>> consumerList = List.of(rot(yRot,0,pitch),rot(yRot,1.57f,pitch),rot(yRot,3.14f,pitch),rot(yRot,3.14f+1.57f,pitch));

            int light2 = LightmapTextureManager.pack(getBlockLight(entityIn,BlockPos.ofFloored(sample.getX(),sample.getY(),sample.getZ())),getSkyLight(entityIn,BlockPos.ofFloored(sample.getX(),sample.getY(),sample.getZ())));
            int light1 = LightmapTextureManager.pack(getBlockLight(entityIn,BlockPos.ofFloored(sample.getX(),sample.getY(),sample.getZ())),getSkyLight(entityIn,BlockPos.ofFloored(sample.getX(),sample.getY(),sample.getZ())));
            ArrayList<Vec3d> newPositions = new ArrayList<>(List.of());
            light1 = 250;
            light2 = 250;
            Vec3d draw2 = sample;
            for(Consumer<Quaternionf> quaternionfConsumer : consumerList)
            {
                Quaternionf $$8 = (new Quaternionf()).setAngleAxis(0.0F, ROTATION_VECTOR.x(), ROTATION_VECTOR.y(), ROTATION_VECTOR.z());
                quaternionfConsumer.accept($$8);
                $$8.transform(TRANSFORM_VECTOR);
                newPositions.add(new Vec3d(new Vector3f((float) Math.pow(trailHeight*(1d- (double) (samples+1d) /sampleSize),0.4f), 0, 0).rotate($$8)).add(draw2));
            }
            posestack$pose = poseStack.peek();
            matrix4f = posestack$pose.getPositionMatrix();
            //stuff
            for(int i = 0; i < (long) newPositions.size(); i++){
                int j = (i+1)%newPositions.size();
                vertexconsumer.vertex(matrix4f, (float) oldPositions.get(j).x, (float) oldPositions.get(j).y, (float) oldPositions.get(j).z).color(trailR, trailG, trailB, trailA).texture((float) (samples) /sampleSize, (float)(i+1) /newPositions.size()).overlay(OverlayTexture.DEFAULT_UV).light(light1).normal(posestack$pose, 0F, 1.0f, 0.0F);
                vertexconsumer.vertex(matrix4f,  (float) newPositions.get(j).x, (float) newPositions.get(j).y, (float) newPositions.get(j).z).color(trailR, trailG, trailB,  trailA).texture((float) (samples + 1) /sampleSize, (float) (i+1) /newPositions.size()).overlay(OverlayTexture.DEFAULT_UV).light(light2).normal(posestack$pose, 0F, 1.0f, 0.0F);
                vertexconsumer.vertex(matrix4f, (float) newPositions.get(i).x, (float) newPositions.get(i).y, (float) newPositions.get(i).z).color(trailR, trailG, trailB,  trailA).texture((float) (samples + 1) /sampleSize,  (float)i/newPositions.size()).overlay(OverlayTexture.DEFAULT_UV).light(light2).normal(posestack$pose, 0F, 1.0f, 0.0F);
                vertexconsumer.vertex(matrix4f, (float) oldPositions.get(i).x, (float) oldPositions.get(i).y, (float) oldPositions.get(i).z).color(trailR, trailG, trailB,  trailA).texture((float) (samples)/sampleSize, (float)i/newPositions.size()).overlay(OverlayTexture.DEFAULT_UV).light(light1).normal(posestack$pose, 0F, 1.0f, 0.0F);
            }


            drawFrom = sample;
            oldPositions = (List<Vec3d>) newPositions.clone();
            newPositions.clear();
        }

    }
    private Consumer<Quaternionf> rot(float yRot, float xRot,float zRot)
    {
        return (p_253347_) -> {
            p_253347_.mul(((new Quaternionf()).rotationYXZ(yRot,zRot,xRot)));
        };
    }
}
