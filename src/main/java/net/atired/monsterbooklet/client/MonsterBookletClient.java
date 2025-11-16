package net.atired.monsterbooklet.client;

import net.atired.monsterbooklet.accessors.PlayerAccessor;
import net.atired.monsterbooklet.client.models.*;
import net.atired.monsterbooklet.client.renderer.*;
import net.atired.monsterbooklet.entities.YipperEntity;
import net.atired.monsterbooklet.init.MBblockInit;
import net.atired.monsterbooklet.init.MBentityTypeInit;
import net.atired.monsterbooklet.init.MBparticleInit;
import net.atired.monsterbooklet.misc.MBgetDatNoise;
import net.atired.monsterbooklet.networking.payload.CleaverPayload;
import net.atired.monsterbooklet.networking.payload.VelSyncPayload;
import net.atired.monsterbooklet.networking.payload.YipperPayload;
import net.atired.monsterbooklet.particles.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.awt.*;

public class MonsterBookletClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        ParticleFactoryRegistry.getInstance().register(MBparticleInit.YIPPER_PARTICLE, YipperParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(MBparticleInit.SNIPPER_PARTICLE, SnipperParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(MBparticleInit.CLEAVER_PARTICLE, CleaverParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(MBparticleInit.STEAMED_PARTICLE, SteamedParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(MBparticleInit.MOLD_PARTICLE, MoldParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(MBparticleInit.MOLDSMALL_PARTICLE, MoldSmallParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(MBparticleInit.MOLDSPLAT_PARTICLE, MoldSplatParticle.Factory::new);

        ColorProviderRegistry.BLOCK.register((state, world, pos, tintIndex)->{
            float noisy = MBgetDatNoise.sampleNoise3D(pos.getX(),pos.getY(),pos.getZ(),8);
            noisy = Math.clamp(Math.abs(noisy/4.0f),0.0f,1.0f);
            return Color.HSBtoRGB(0.66f,noisy,1.0f);
        },MBblockInit.BLACK_MOLD,MBblockInit.SHORT_MOLD);

        BlockRenderLayerMap.putBlock(MBblockInit.BLACK_MOLD, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(MBblockInit.SHORT_MOLD, BlockRenderLayer.CUTOUT);
        EntityRendererRegistry.register(MBentityTypeInit.YIPPER, (context) -> {
            return new YipperRenderer(context, new YipperModel<>(YipperModel.getTexturedModelData().createModel()),0.6f);
        });
        EntityRendererRegistry.register(MBentityTypeInit.BLACK_MOLD, (context) -> {
            return new BlackMoldRenderer(context, new BlackMoldModel<>(BlackMoldModel.getTexturedModelData().createModel()),0.3f);
        });
        EntityRendererRegistry.register(MBentityTypeInit.FIEND, (context) -> {
            return new FiendRenderer(context, new FiendModel<>(FiendModel.getTexturedModelData().createModel()),0.4f);
        });
        EntityRendererRegistry.register(MBentityTypeInit.SNIPPER, (context) -> {
            return new SnipperRenderer(context, new SnipperModel<>(SnipperModel.getTexturedModelData().createModel()),0.4f);
        });
        EntityRendererRegistry.register(MBentityTypeInit.INFERNO, (context) -> {
            return new InfernoRenderer(context, new InfernoModel<>(InfernoModel.getTexturedModelData().createModel()),0.3f);
        });
        EntityRendererRegistry.register(MBentityTypeInit.MOSQO, (context) -> {
            return new GlowMosqoRenderer(context, new GlowMosqoModel<>(GlowMosqoModel.getTexturedModelData(0f).createModel()),0.2f);
        });
        EntityRendererRegistry.register(MBentityTypeInit.FLAMEBALL, FlameBallRenderer::new);
        EntityRendererRegistry.register(MBentityTypeInit.FIEND_BLOCK, FiendThrownEntityRenderer::new);
        EntityRendererRegistry.register(MBentityTypeInit.BUCKETHEAD, (context) -> {
            return new BucketHeadRenderer(context,new BucketHeadModel(TexturedModelData.of(BucketHeadModel.getModelData(new Dilation(0f),0),64,64).createModel()),new BucketHeadModel(context.getPart(EntityModelLayers.ZOMBIE_INNER_ARMOR)),new BucketHeadModel(context.getPart(EntityModelLayers.ZOMBIE_OUTER_ARMOR)));
        });
        initpayloads();
    }
    private void initpayloads() {
        PayloadTypeRegistry.playS2C().register(YipperPayload.ID, YipperPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(YipperPayload.ID, (payload, context) -> {
            Entity entity = context.client().world.getEntityById(payload.entityID());
            Entity gamer = context.client().world.getEntityById(payload.playerID());
            Vec3d movement = new Vec3d(payload.xVel(), payload.yVel(), payload.zVel());
            if(entity instanceof YipperEntity yipperEntity && gamer instanceof PlayerEntity player){
                yipperEntity.playerEntities.add(player);
                yipperEntity.positions.add(movement);
            }

        });
        PayloadTypeRegistry.playS2C().register(VelSyncPayload.ID, VelSyncPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(VelSyncPayload.ID, (payload, context) -> {
            Entity gamer = context.client().world.getEntityById(payload.playerID());
            Vec3d movement = new Vec3d(payload.xVel(), payload.yVel(), payload.zVel());
            gamer.setVelocity(gamer.getVelocity().multiply(0.8));
            gamer.addVelocity(movement);

        });
        PayloadTypeRegistry.playS2C().register(CleaverPayload.ID, CleaverPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(CleaverPayload.ID, (payload, context) -> {
            Entity gamer = context.client().world.getEntityById(payload.playerID());
            if(gamer instanceof PlayerAccessor accessor){
                accessor.monsterBooklet$setLastAttackedTicks(20);
            }
        });
    }
}
