package net.atired.monsterbooklet.mixin;

import net.atired.monsterbooklet.accessors.PlayerAccessor;
import net.atired.monsterbooklet.effects.BurnOffEffect;
import net.atired.monsterbooklet.init.MBstatusEffects;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stat;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(PlayerEntity.class)
public abstract class MBPlayerEntityMixin extends LivingEntity implements PlayerAccessor {
    protected MBPlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }
    private int myOwnTicks = 0;
    @Shadow public abstract void resetLastAttackedTicks();

    @Shadow public abstract void increaseStat(Stat<?> stat, int amount);

    @Shadow public abstract void increaseStat(Identifier stat, int amount);


    @Shadow public abstract boolean damage(ServerWorld world,DamageSource source, float amount);
    @Inject(method = "tick",at = @At("TAIL"))
    private void tailofTick(CallbackInfo ci) {
        if (myOwnTicks != 0) {
            lastAttackedTicks = myOwnTicks;
            myOwnTicks = 0;
        }
    }

    @Inject(method = "tick",at = @At("HEAD"))
    private void headofTick(CallbackInfo ci){

        List<RegistryEntry<StatusEffect>> listed = new ArrayList<>();
        for(StatusEffectInstance instance : getStatusEffects()){
            if(instance.getEffectType().value() instanceof BurnOffEffect effect){
                if(effect.getStatusBurnOff()!=null){
                    listed.addAll(effect.getStatusBurnOff());
                }
            }
        }
        int count = 0;
        for(RegistryEntry<StatusEffect> statusEffectRegistryEntry : listed){
            if(hasStatusEffect(statusEffectRegistryEntry)){
                count+=1;
                removeStatusEffect(statusEffectRegistryEntry);
            }
        }
        if(count>0&&hasStatusEffect(MBstatusEffects.BRAZIER_EFFECT)){
            if(getWorld().isClient()){
                for (int i = 0; i < 3; i++) {
                    getWorld().addParticleClient(ParticleTypes.FLAME,getParticleX(0.8),getBodyY(0.5+Math.random()/2.0),getParticleZ(0.8),0,0.3,0);
                    getWorld().addParticleClient(ParticleTypes.SMALL_FLAME,getParticleX(0.8),getBodyY(0.5+Math.random()/2.0),getParticleZ(0.8),0,0.3,0);
                }
            }
            else{
                damage((ServerWorld)getWorld(),getDamageSources().onFire(),count*(getStatusEffect(MBstatusEffects.BRAZIER_EFFECT).getAmplifier()*1.5f+2));
            }
        }
    }
    @Override
    public void monsterBooklet$setLastAttackedTicks(int ticks) {
        myOwnTicks = ticks;
    }
}
