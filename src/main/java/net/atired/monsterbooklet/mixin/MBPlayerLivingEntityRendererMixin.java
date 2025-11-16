package net.atired.monsterbooklet.mixin;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.accessors.LivingEntityRenderStateAccessor;
import net.atired.monsterbooklet.init.MBstatusEffects;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LivingEntityRenderer.class)
public abstract class MBPlayerLivingEntityRendererMixin<T extends LivingEntity,S extends LivingEntityRenderState, M extends EntityModel<S>> extends EntityRenderer<T,S> implements FeatureRendererContext<S, M> {
    @Shadow protected M model;


    @Shadow @Final protected List<FeatureRenderer<S, M>> features;

    @Shadow protected abstract void setupTransforms(S state, MatrixStack matrices, float bodyYaw, float baseHeight);

    @Shadow protected abstract void scale(S state, MatrixStack matrices);

    @Shadow protected abstract boolean isVisible(S state);

    @Shadow
    public static int getOverlay(LivingEntityRenderState state, float whiteOverlayProgress) {
        return 0;
    }

    @Shadow protected abstract float getAnimationCounter(S state);

    @Shadow @Nullable protected abstract RenderLayer getRenderLayer(S state, boolean showBody, boolean translucent, boolean showOutline);

    @Shadow protected abstract int getMixColor(S state);

    @Shadow protected abstract boolean shouldRenderFeatures(S state);

    private static final Identifier ACCELERANT_TEXTURE = MonsterBooklet.id("textures/misc/accelplayer.png");

    protected MBPlayerLivingEntityRendererMixin(EntityRendererFactory.Context ctx) {
        super(ctx);
    }
    @Inject(method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",at=@At("HEAD"))
    private void injectRenderState(T livingEntity, S livingEntityRenderState, float f, CallbackInfo ci){
        if(livingEntityRenderState instanceof LivingEntityRenderStateAccessor accessor){
            accessor.monsterBooklet1_21_8$setEntity(livingEntity);
        }
    }
    @Inject(method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",at= @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;pop()V",shift = At.Shift.AFTER))
    private void renderAccelerant(S livingEntityRenderState, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i, CallbackInfo ci){
        if(livingEntityRenderState instanceof LivingEntityRenderStateAccessor accessor){
            if(accessor.monsterBooklet1_21_8$getEntity()!=null){
                LivingEntity livingEntity = accessor.monsterBooklet1_21_8$getEntity();
                if(livingEntity instanceof PlayerEntity player && player.hasStatusEffect(MBstatusEffects.ACCELERANT_EFFECT)) {
                    matrixStack.push();
                    Vec3d vel = livingEntity.getVelocity().multiply(-1);
                    matrixStack.translate(vel.getX(),vel.getY(),vel.getZ());
                    float length =(float) Math.min(vel.length()/1.5f,1);
                    if (livingEntityRenderState.isInPose(EntityPose.SLEEPING)) {
                        Direction direction = livingEntityRenderState.sleepingDirection;
                        if (direction != null) {
                            float f = livingEntityRenderState.standingEyeHeight - 0.1F;
                            matrixStack.translate((float)(-direction.getOffsetX()) * f, 0.0F, (float)(-direction.getOffsetZ()) * f);
                        }
                    }

                    float g = livingEntityRenderState.baseScale;
                    matrixStack.scale(g, g, g);
                    this.setupTransforms(livingEntityRenderState, matrixStack, livingEntityRenderState.bodyYaw, g);
                    matrixStack.scale(-1.0F, -1.0F, 1.0F);
                    this.scale(livingEntityRenderState, matrixStack);
                    matrixStack.translate(0.0F, -1.501F, 0.0F);
                    this.model.setAngles(livingEntityRenderState);
                    boolean bl = this.isVisible(livingEntityRenderState);
                    boolean bl2 = !bl && !livingEntityRenderState.invisibleToPlayer;
                    RenderLayer renderLayer =  RenderLayer.getItemEntityTranslucentCull(ACCELERANT_TEXTURE);
                    if (renderLayer != null) {
                        VertexConsumer vertexConsumer = vertexConsumerProvider.getBuffer(renderLayer);
                        int j = getOverlay(livingEntityRenderState, this.getAnimationCounter(livingEntityRenderState));
                        int k = bl2 ? 654311423 : -1;
                        int l = ColorHelper.mix(k, this.getMixColor(livingEntityRenderState));
                        this.model.render(matrixStack, vertexConsumer, i, j, l+((int)(length*255)<<24));
                    }


                    matrixStack.pop();
                }
            }
        }
//
//            this.model.handSwingProgress = this.getHandSwingProgress(livingEntity, g);
//            this.model.riding = livingEntity.hasVehicle();
//            this.model.child = livingEntity.isBaby();
//            float h = MathHelper.lerpAngleDegrees(g, livingEntity.prevBodyYaw, livingEntity.bodyYaw);
//            float j = MathHelper.lerpAngleDegrees(g, livingEntity.prevHeadYaw, livingEntity.headYaw);
//            float k = j - h;
//            float l;
//            if (livingEntity.hasVehicle()) {
//                Entity var11 = livingEntity.getVehicle();
//                if (var11 instanceof LivingEntity) {
//                    LivingEntity livingEntity2 = (LivingEntity)var11;
//                    h = MathHelper.lerpAngleDegrees(g, livingEntity2.prevBodyYaw, livingEntity2.bodyYaw);
//                    k = j - h;
//                    l = MathHelper.wrapDegrees(k);
//                    if (l < -85.0F) {
//                        l = -85.0F;
//                    }
//
//                    if (l >= 85.0F) {
//                        l = 85.0F;
//                    }
//
//                    h = j - l;
//                    if (l * l > 2500.0F) {
//                        h += l * 0.2F;
//                    }
//
//                    k = j - h;
//                }
//            }
//
//            float m = MathHelper.lerp(g, livingEntity.prevPitch, livingEntity.getPitch());
//            if (LivingEntityRenderer.shouldFlipUpsideDown(livingEntity)) {
//                m *= -1.0F;
//                k *= -1.0F;
//            }
//
//            k = MathHelper.wrapDegrees(k);
//            float n;
//            if (livingEntity.isInPose(EntityPose.SLEEPING)) {
//                Direction direction = livingEntity.getSleepingDirection();
//                if (direction != null) {
//                    n = livingEntity.getEyeHeight(EntityPose.STANDING) - 0.1F;
//                    matrixStack.translate((float)(-direction.getOffsetX()) * n, 0.0F, (float)(-direction.getOffsetZ()) * n);
//                }
//            }
//
//            l = livingEntity.getScale();
//            matrixStack.scale(l, l, l);
//            n = this.getAnimationProgress(livingEntity, g);
//            this.setupTransforms(livingEntity, matrixStack, n, h, g, l);
//            matrixStack.scale(-1.0F, -1.0F, 1.0F);
//            this.scale(livingEntity, matrixStack, g);
//            matrixStack.translate(0.0F, -1.501F, 0.0F);
//
//            float o = 0.0F;
//            float p = 0.0F;
//            if (!livingEntity.hasVehicle() && livingEntity.isAlive()) {
//                o = livingEntity.limbAnimator.getSpeed(g);
//                p = livingEntity.limbAnimator.getPos(g);
//                if (livingEntity.isBaby()) {
//                    p *= 3.0F;
//                }
//
//                if (o > 1.0F) {
//                    o = 1.0F;
//                }
//            }
//
//            this.model.animateModel(livingEntity, p, o, g);
//            this.model.setAngles(livingEntity, p, o, n, k, m);
//            MinecraftClient minecraftClient = MinecraftClient.getInstance();
//            boolean bl = this.isVisible(livingEntity);
//            boolean bl2 = !bl && !livingEntity.isInvisibleTo(minecraftClient.player);
//            boolean bl3 = minecraftClient.hasOutline(livingEntity);
//            RenderLayer renderLayer = RenderLayer.getItemEntityTranslucentCull(ACCELERANT_TEXTURE);
//            if (renderLayer != null) {
//                VertexConsumer vertexConsumer = vertexConsumerProvider.getBuffer(renderLayer);
//                int q = LivingEntityRenderer.getOverlay(livingEntity, this.getAnimationProgress(livingEntity, g));
//                this.model.render(matrixStack, vertexConsumer, i, q, bl2 ? 654311423 : ColorHelper.Argb.fromFloats(length,1,1,1));
//            }
//        }
    }
}
