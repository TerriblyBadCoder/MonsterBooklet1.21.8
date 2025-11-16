package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.models.YipperModel;
import net.atired.monsterbooklet.client.renderstates.YipperRenderState;
import net.atired.monsterbooklet.entities.YipperEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.Identifier;

public class YipperRenderer extends MobEntityRenderer<YipperEntity, YipperRenderState, YipperModel<YipperRenderState>> {
    private static final Identifier YIPPER_LOCATION = MonsterBooklet.id("textures/entity/yipper.png");
    public YipperRenderer(EntityRendererFactory.Context ctx, YipperModel<YipperRenderState> model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }

    @Override
    public Identifier getTexture(YipperRenderState entity) {
        return YIPPER_LOCATION;
    }

    @Override
    public void updateRenderState(YipperEntity livingEntity, YipperRenderState livingEntityRenderState, float f) {
        livingEntityRenderState.entity = livingEntity;
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
    }

    @Override
    public YipperRenderState createRenderState() {
        return new YipperRenderState();
    }
}
