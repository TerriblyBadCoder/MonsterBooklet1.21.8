package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.models.SnipperModel;
import net.atired.monsterbooklet.client.renderstates.SnipperRenderState;
import net.atired.monsterbooklet.entities.SnipperEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.CreeperEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class SnipperRenderer extends MobEntityRenderer<SnipperEntity,SnipperRenderState, SnipperModel<SnipperRenderState>> {
    private static final Identifier SNIPPER_LOCATION = MonsterBooklet.id("textures/entity/snipper.png");
    public SnipperRenderer(EntityRendererFactory.Context ctx, SnipperModel<SnipperRenderState> model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }




    @Override
    protected void scale(SnipperRenderState state, MatrixStack matrices) {
        SnipperEntity entity = state.entity;
        float fusetime = entity.getBoomTicks() == -1 ? 20 : entity.getBoomTicks();

            fusetime=(20-fusetime);
            matrices.scale((float) Math.pow(fusetime,0.5f)/12f+1, (float) Math.pow(fusetime,0.5f)/24f+1,(float) Math.pow(fusetime,0.5f)/12f+1);

        super.scale(state, matrices);
    }

    @Override
    protected float getAnimationCounter(SnipperRenderState state) {
        SnipperEntity entity = state.entity;
        float fusetime = entity.getBoomTicks();
        if(fusetime!=-1) {
            fusetime = (20 - fusetime - state.tickDelta) / 20f;
            return fusetime;
        }
        return super.getAnimationCounter(state);
    }

    @Override
    public void updateRenderState(SnipperEntity livingEntity, SnipperRenderState livingEntityRenderState, float f) {
        livingEntityRenderState.tickDelta = f;
        livingEntityRenderState.entity = livingEntity;
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
    }

    @Override
    public Identifier getTexture(SnipperRenderState entity) {
        return SNIPPER_LOCATION;
    }

    @Override
    public SnipperRenderState createRenderState() {
        return new SnipperRenderState();
    }
}
