package net.atired.monsterbooklet.items;

import net.atired.monsterbooklet.accessors.PlayerAccessor;
import net.atired.monsterbooklet.init.MBparticleInit;
import net.atired.monsterbooklet.networking.payload.CleaverPayload;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public class SteelHatchetItem extends AxeItem {
    public SteelHatchetItem(Settings settings) {
        super(ToolMaterial.IRON,5.0f,-0.34f, settings);
    }

    @Override
    public float getBonusAttackDamage(Entity target, float baseAttackDamage, DamageSource damageSource) {
        System.out.println(baseAttackDamage);
        if(!target.isOnGround()&&baseAttackDamage>5.1&&damageSource.getAttacker() instanceof PlayerEntity player){
            if(target.getWorld() instanceof ServerWorld serverWorld){
                System.out.println("WOW");
                serverWorld.spawnParticles(MBparticleInit.CLEAVER_PARTICLE,target.getX()+0.5,target.getBodyY(0.5),target.getZ()+0.5,6,0,0.3,0,0);
                serverWorld.spawnParticles(ParticleTypes.CRIT,target.getX(),target.getBodyY(0.5),target.getZ(),6,0.3,0.3,0.3,0.2);

            }
            target.fallDistance+=2;
            target.setVelocity(new Vec3d(0,0.4,0).add(target.getPos().subtract(damageSource.getAttacker().getPos()).multiply(1,0,1).normalize().multiply(0.5)));
            return super.getBonusAttackDamage(target,baseAttackDamage,damageSource)+7.0f;
        }
        return super.getBonusAttackDamage(target, baseAttackDamage, damageSource);
    }

    @Override
    public void postDamageEntity(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if(attacker instanceof PlayerEntity player && player instanceof PlayerAccessor accessor){
            if(target.isOnGround()&&player.getWorld() instanceof ServerWorld serverWorld){
                accessor.monsterBooklet$setLastAttackedTicks(20);
                target.setVelocity(0,0.6,0);
                for(ServerPlayerEntity player1 : PlayerLookup.tracking(target)){
                    ServerPlayNetworking.send(player1,new CleaverPayload(attacker.getId(),0,0,0));
                }
            }
        }
        super.postDamageEntity(stack, target, attacker);
    }
}
