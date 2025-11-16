package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.models.BucketHeadOverlayFeature;
import net.atired.monsterbooklet.client.models.GlowMosqoModel;
import net.atired.monsterbooklet.client.models.MosqoOverlayFeature;
import net.atired.monsterbooklet.client.renderstates.GlowMosqoRenderState;
import net.atired.monsterbooklet.entities.GlowMosqoEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class GlowMosqoRenderer extends MobEntityRenderer<GlowMosqoEntity,GlowMosqoRenderState, GlowMosqoModel<GlowMosqoRenderState>> {
    private static final Identifier GLOWMOSQO_LOCATION = MonsterBooklet.id("textures/entity/mosqo.png");
    public GlowMosqoRenderer(EntityRendererFactory.Context ctx, GlowMosqoModel<GlowMosqoRenderState> model, float shadowRadius) {
        super(ctx, model, shadowRadius);
        this.addFeature(new MosqoOverlayFeature<>(this));
    }


    @Override
    public void updateRenderState(GlowMosqoEntity livingEntity, GlowMosqoRenderState livingEntityRenderState, float f) {
        livingEntityRenderState.entity = livingEntity;
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
    }

    @Override
    public Identifier getTexture(GlowMosqoRenderState entity) {
        return GLOWMOSQO_LOCATION;
    }

    @Override
    public GlowMosqoRenderState createRenderState() {
        return new GlowMosqoRenderState();
    }
}
