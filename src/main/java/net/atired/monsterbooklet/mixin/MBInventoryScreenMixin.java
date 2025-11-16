package net.atired.monsterbooklet.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.effects.BurnOffEffect;
import net.fabricmc.fabric.impl.client.indigo.renderer.helper.ColorHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.StatusEffectsDisplay;
import net.minecraft.client.texture.Sprite;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Colors;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;
import java.util.Iterator;

@Mixin(StatusEffectsDisplay.class)
public abstract class MBInventoryScreenMixin  {
    private static final Identifier EFFECT_BACKGROUND_TEXTURE_FIRE2 = MonsterBooklet.id("container/inventory/effect_background_large_fire");
    private static final Identifier EFFECT_BACKGROUND_TEXTURE_FIRE = MonsterBooklet.id("container/inventory/effect_background_small_fire");



    @WrapOperation(method = "Lnet/minecraft/client/gui/screen/ingame/StatusEffectsDisplay;drawStatusEffectBackgrounds(Lnet/minecraft/client/gui/DrawContext;IILjava/lang/Iterable;Z)V",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V",ordinal = 1))
    private void modifyBC1(DrawContext instance, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original, @Local StatusEffectInstance statusEffectInstance){
        if(statusEffectInstance.getEffectType().value() instanceof BurnOffEffect){
            instance.drawGuiTexture(pipeline,EFFECT_BACKGROUND_TEXTURE_FIRE, x, y, width, height);
        }
        else{
            original.call(instance,pipeline, sprite, x, y, width, height);
        }
    }
    @WrapOperation(method = "Lnet/minecraft/client/gui/screen/ingame/StatusEffectsDisplay;drawStatusEffectBackgrounds(Lnet/minecraft/client/gui/DrawContext;IILjava/lang/Iterable;Z)V",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V",ordinal = 0))
    private void modifyBC2(DrawContext instance, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original, @Local StatusEffectInstance statusEffectInstance){
        if(statusEffectInstance.getEffectType().value() instanceof BurnOffEffect burnOffEffect){
            instance.drawGuiTexture(pipeline,EFFECT_BACKGROUND_TEXTURE_FIRE2, x, y, width, height);

            int offX = 27/burnOffEffect.getStatusBurnOff().size();
            int i = 0;

            for(RegistryEntry<StatusEffect> statusEffectRegistryEntry : burnOffEffect.getStatusBurnOff()){
                RegistryEntry<StatusEffect> registryEntry = statusEffectInstance.getEffectType();
                Identifier identifier = InGameHud.getEffectTexture(statusEffectRegistryEntry);
                float timeSin = (float)(Math.sin(MinecraftClient.getInstance().world.getTimeOfDay()/8.0+i* 30L)*3.5);
                instance.getMatrices().translate(0,timeSin,instance.getMatrices());
                instance.drawGuiTexture(RenderPipelines.GUI_TEXTURED,identifier,x + 100 - offX*i, y + 7, 18, 18, Color.HSBtoRGB(0.05f,0.8f,1.0f));
                instance.getMatrices().translate(0,-timeSin,instance.getMatrices());
                i+=1;
            }


        }
        else{
            original.call(instance, pipeline,sprite, x, y, width, height);
        }
    }
}
