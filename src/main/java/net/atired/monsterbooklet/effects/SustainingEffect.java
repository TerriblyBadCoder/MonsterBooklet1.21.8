package net.atired.monsterbooklet.effects;

import net.atired.monsterbooklet.init.MBparticleInit;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.world.ServerWorld;

public class SustainingEffect extends StatusEffect {
    public SustainingEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0xffbd59);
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
        return duration%30==1;
    }

    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {

        if(entity instanceof Tameable tameable){
            if(tameable.getOwner()!=null&&tameable.getOwner().distanceTo(entity)<10){
                tameable.getOwner().heal(amplifier*2+4);
            }
        }
        for(LivingEntity livingEntity : entity.getWorld().getEntitiesByClass(LivingEntity.class,entity.getBoundingBox().expand(10),LivingEntity::isAlive)){
            if(!(livingEntity instanceof HostileEntity)&&livingEntity!=entity&&entity.getLastAttacker()!=livingEntity&&entity.distanceTo(livingEntity)<10&&livingEntity.getHealth()/livingEntity.getMaxHealth()<0.98){
                if(entity.getWorld() instanceof ServerWorld serverWorld){
                    serverWorld.spawnParticles(MBparticleInit.YIPPER_PARTICLE,livingEntity.getX(),livingEntity.getBodyY(0.5),livingEntity.getZ(),1,0,0,0,0);
                }
                livingEntity.heal(amplifier*2+4);
            }
        }
        return super.applyUpdateEffect(world, entity, amplifier);
    }
}
