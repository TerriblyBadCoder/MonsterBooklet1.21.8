package net.atired.monsterbooklet.mixin;

import net.atired.monsterbooklet.items.LickableItem;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
    @Inject(method = "applyEatOrDrinkTransformation(Lnet/minecraft/client/util/math/MatrixStack;FLnet/minecraft/util/Arm;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/PlayerEntity;)V",at = @At("HEAD"),cancellable = true)
    private void applyLickTransformation(MatrixStack matrices, float tickDelta, Arm arm, ItemStack stack, PlayerEntity player, CallbackInfo ci){
        if(stack.getItem() instanceof LickableItem){
            float f = (float)player.getItemUseTimeLeft() - tickDelta + 1.0F;
            float g = f / (float)stack.getMaxUseTime(player);
            float h;
            if (g < 0.8F) {
                h = MathHelper.abs(MathHelper.cos(f / 4.0F * 3.1415927F) * 0.1F);
                matrices.translate(0.0F, h, 0.0F);
            }

            h = 1.0F - (float)Math.pow((double)g, 27.0);
            int i = arm == Arm.RIGHT ? 1 : -1;
            matrices.translate(h * (-0.25F+i*0.55f), h * (-0.2F+i*0.4f)+(float)Math.sin(f/1.5f)/6, h * 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)i * h * 90.0F));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-h * 45.0F*i));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)i * h * 10.0F));
            ci.cancel();
        }
    }
}
