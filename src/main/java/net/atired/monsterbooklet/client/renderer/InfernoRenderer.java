package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.models.InfernoModel;
import net.atired.monsterbooklet.client.renderstates.InfernoRenderState;
import net.atired.monsterbooklet.entities.InfernoEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class InfernoRenderer extends MobEntityRenderer<InfernoEntity, InfernoRenderState, InfernoModel<InfernoRenderState>> {
    private static final Identifier INFERNO_LOCATION = MonsterBooklet.id("textures/entity/inferno.png");
    public InfernoRenderer(EntityRendererFactory.Context ctx, InfernoModel<InfernoRenderState> model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }

    @Override
    public void updateRenderState(InfernoEntity livingEntity, InfernoRenderState livingEntityRenderState, float f) {
        livingEntityRenderState.entity = livingEntity;
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
    }

    @Override
    public Identifier getTexture(InfernoRenderState entity) {
        return INFERNO_LOCATION;
    }

    @Override
    public InfernoRenderState createRenderState() {
        return new InfernoRenderState();
    }
}
