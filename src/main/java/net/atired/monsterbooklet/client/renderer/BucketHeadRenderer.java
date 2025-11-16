package net.atired.monsterbooklet.client.renderer;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.models.BucketHeadModel;
import net.atired.monsterbooklet.client.models.BucketHeadOverlayFeature;
import net.atired.monsterbooklet.client.renderstates.BucketHeadRenderState;
import net.atired.monsterbooklet.entities.BucketHeadEntity;
import net.minecraft.client.render.entity.DrownedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ZombieBaseEntityRenderer;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.client.render.entity.feature.DrownedOverlayFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.ZombieEntityModel;
import net.minecraft.util.Identifier;

public class BucketHeadRenderer extends ZombieBaseEntityRenderer<BucketHeadEntity, BucketHeadRenderState,BucketHeadModel<BucketHeadRenderState>> {

    private static final Identifier SKIN = MonsterBooklet.id("textures/entity/buckethead.png");
    public BucketHeadRenderer(EntityRendererFactory.Context ctx, BucketHeadModel bodyModel, BucketHeadModel legsArmorModel, BucketHeadModel bodyArmorModel) {
        super(ctx, bodyModel,bodyModel, legsArmorModel, bodyArmorModel,legsArmorModel,bodyArmorModel);
        this.addFeature(new BucketHeadOverlayFeature<>(this));
    }

    @Override
    public void updateRenderState(BucketHeadEntity zombieEntity, BucketHeadRenderState zombieEntityRenderState, float f) {
        zombieEntityRenderState.entity = zombieEntity;
        super.updateRenderState(zombieEntity, zombieEntityRenderState, f);
    }

    @Override
    public Identifier getTexture(BucketHeadRenderState entity) {
        return SKIN;
    }

    @Override
    public BucketHeadRenderState createRenderState() {
        return new BucketHeadRenderState();
    }
}
