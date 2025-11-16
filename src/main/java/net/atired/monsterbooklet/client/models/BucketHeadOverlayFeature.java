package net.atired.monsterbooklet.client.models;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.renderstates.BucketHeadRenderState;
import net.atired.monsterbooklet.entities.BucketHeadEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.DrownedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class BucketHeadOverlayFeature<T extends BucketHeadRenderState> extends FeatureRenderer<T, BucketHeadModel<T>> {
    private static final Identifier SKIN = MonsterBooklet.id("textures/entity/buckethead_overlay.png");
    private final BucketHeadModel<T> model;

    public BucketHeadOverlayFeature(FeatureRendererContext<T, BucketHeadModel<T>> context) {
        super(context);
        this.model =  new BucketHeadModel<>(TexturedModelData.of(BucketHeadModel.getModelData(new Dilation(0.5f),0),64,64).createModel());
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, T state, float limbAngle, float limbDistance) {
        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutout(SKIN));
        this.getContextModel().render(matrices, vertexConsumer, light, OverlayTexture.DEFAULT_UV);
    }

}