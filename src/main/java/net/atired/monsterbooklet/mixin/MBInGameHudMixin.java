package net.atired.monsterbooklet.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.effects.BurnOffEffect;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class MBInGameHudMixin {
    private static final Identifier EFFECT_BACKGROUND_TEXTURE_FIRE = MonsterBooklet.id("hud/effect_burning_bg");
    @Shadow @Final private static Identifier EFFECT_BACKGROUND_TEXTURE;

    @WrapOperation(
            method = "Lnet/minecraft/client/gui/hud/InGameHud;renderStatusEffectOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at= @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"),
            slice = @Slice(
                    from = @At(value = "INVOKE", target ="Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"
                    , ordinal = 1),
            to = @At("TAIL")
    ))
    private void renderBurningStatusEffects(DrawContext instance, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original, @Local StatusEffectInstance statusEffectInstance){
        if(statusEffectInstance.getEffectType().value() instanceof BurnOffEffect){
            instance.drawGuiTexture(pipeline,EFFECT_BACKGROUND_TEXTURE_FIRE, x, y, 24, 24);
        }
        else{
            original.call(instance, pipeline, sprite, x, y, width, height);
        }
    }
}
