package net.atired.monsterbooklet.effects;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;

import java.util.List;

public class AccelerativeEffect  extends StatusEffect implements BurnOffEffect{
    public AccelerativeEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0xc6a4ff);
    }

    @Override
    public void onApplied(AttributeContainer attributeContainer, int amplifier) {

        super.onApplied(attributeContainer, amplifier);
    }



    @Override
    public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) {
        super.onEntityRemoval(world, entity, amplifier, reason);
    }

    @Override
    public void onRemoved(AttributeContainer attributeContainer) {
        super.onRemoved(attributeContainer);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }



    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
        double length = entity.getVelocity().length();
        length = Math.max(length,1);
        entity.fallDistance *= 0.3f;
        entity.setVelocity(entity.getVelocity().multiply(Math.pow(1.045,0.2+1/length)));
        return true;
    }

    @Override
    public List<RegistryEntry<StatusEffect>> getStatusBurnOff() {
        return List.of(StatusEffects.JUMP_BOOST,StatusEffects.SPEED,StatusEffects.DOLPHINS_GRACE);
    }
}