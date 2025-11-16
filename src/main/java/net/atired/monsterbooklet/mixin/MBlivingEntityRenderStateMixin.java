package net.atired.monsterbooklet.mixin;

import net.atired.monsterbooklet.accessors.LivingEntityRenderStateAccessor;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LivingEntityRenderState.class)
public abstract class MBlivingEntityRenderStateMixin implements LivingEntityRenderStateAccessor {
    private LivingEntity living;
    @Override
    public void monsterBooklet1_21_8$setEntity(LivingEntity living2) {
        this.living = living2;
    }

    @Override
    public LivingEntity monsterBooklet1_21_8$getEntity() {
        return this.living;
    }
}
