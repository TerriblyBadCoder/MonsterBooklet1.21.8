package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.models.BlackMoldModel;
import net.atired.monsterbooklet.client.models.YipperModel;
import net.atired.monsterbooklet.client.renderstates.BlackMoldRenderState;
import net.atired.monsterbooklet.entities.BlackMoldEntity;
import net.atired.monsterbooklet.entities.YipperEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class BlackMoldRenderer extends MobEntityRenderer<BlackMoldEntity,BlackMoldRenderState, BlackMoldModel<BlackMoldRenderState>> {
    private static final Identifier MOLD_LOCATION = MonsterBooklet.id("textures/entity/black_mold.png");
    public BlackMoldRenderer(EntityRendererFactory.Context ctx, BlackMoldModel<BlackMoldRenderState> model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }

    @Override
    public void updateRenderState(BlackMoldEntity livingEntity, BlackMoldRenderState livingEntityRenderState, float f) {
        livingEntityRenderState.tickDelta = f;
        livingEntityRenderState.entity = livingEntity;
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
    }

    @Override
    public Identifier getTexture(BlackMoldRenderState state) {
        return MOLD_LOCATION;
    }

    @Override
    public BlackMoldRenderState createRenderState() {
        return new BlackMoldRenderState();
    }
}
