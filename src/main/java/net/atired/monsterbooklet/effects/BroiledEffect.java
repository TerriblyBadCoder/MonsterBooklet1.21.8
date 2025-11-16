package net.atired.monsterbooklet.effects;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;

import java.util.List;

public class BroiledEffect extends StatusEffect implements BurnOffEffect{
    public BroiledEffect() {
        super(StatusEffectCategory.HARMFUL, 0xd94734);
    }

    @Override
    public void onApplied(AttributeContainer attributeContainer, int amplifier) {

        super.onApplied(attributeContainer, amplifier);
    }



    @Override
    public void onRemoved(AttributeContainer attributeContainer) {
        super.onRemoved(attributeContainer);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return false;
    }



    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
        return true;
    }

    @Override
    public List<RegistryEntry<StatusEffect>> getStatusBurnOff() {

        return List.of(StatusEffects.WEAKNESS,StatusEffects.SLOWNESS,StatusEffects.POISON,StatusEffects.MINING_FATIGUE);
    }
}