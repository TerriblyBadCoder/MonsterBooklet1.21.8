package net.atired.monsterbooklet.client.models;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.client.renderstates.GlowMosqoRenderState;
import net.atired.monsterbooklet.entities.BucketHeadEntity;
import net.atired.monsterbooklet.entities.GlowMosqoEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class MosqoOverlayFeature<T extends GlowMosqoRenderState> extends FeatureRenderer<T, GlowMosqoModel<T>> {
    private static final Identifier SKIN = MonsterBooklet.id("textures/entity/mosqo_overlay.png");
    private final GlowMosqoModel<T> model;

    public MosqoOverlayFeature(FeatureRendererContext<T, GlowMosqoModel<T>> context) {
        super(context);
        this.model =  new GlowMosqoModel<>(GlowMosqoModel.getTexturedModelData(0.3f).createModel());
    }

    @Override
    public GlowMosqoModel<T> getContextModel() {
        return super.getContextModel();
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, T state, float limbAngle, float limbDistance) {
        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(SKIN));
        this.getContextModel().render(matrices, vertexConsumer, 255, OverlayTexture.DEFAULT_UV);
    }

}