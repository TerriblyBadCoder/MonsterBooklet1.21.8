package net.atired.monsterbooklet.entities;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.init.MBparticleInit;
import net.atired.monsterbooklet.networking.payload.YipperPayload;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.entity.ZombieBaseEntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.OcelotEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class YipperEntity extends HostileEntity {

    public List<PlayerEntity> playerEntities = new ArrayList<>();
    public List<Vec3d> positions = new ArrayList<>();
    public YipperEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void onKilledBy(@Nullable LivingEntity adversary) {
        if(adversary instanceof PlayerEntity player){
            if(player.getWorld() instanceof ServerWorld serverWorld){
                ServerRecipeManager manager = serverWorld.getRecipeManager();
                RecipeEntry<?> key = manager.get(RegistryKey.of(RegistryKeys.RECIPE,MonsterBooklet.id("yipper_lollipop_craft"))).get();
                player.unlockRecipes(Collections.singleton(key));
            }
        }
        super.onKilledBy(adversary);
    }

    @Override
    public boolean tryAttack(ServerWorld serverWorld,Entity target){

        if(target instanceof HostileEntity entity){
            entity.heal(10);
            if(!entity.hasStatusEffect(StatusEffects.RESISTANCE)){
                entity.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,60,2));
            }
            if(getWorld() instanceof ServerWorld world){
                playSound(SoundEvents.ENTITY_CREEPER_PRIMED,2f,2);
                world.spawnParticles(MBparticleInit.YIPPER_PARTICLE,getX(),getBodyY(0.5),getZ(),1,0,0,0,0.01);
                world.spawnParticles(MBparticleInit.YIPPER_PARTICLE,entity.getX(),entity.getBodyY(0.5),entity.getZ(),2,0,0,0,0.01);
            }

        }
        return false;
    }

    @Override
    public void move(MovementType movementType, Vec3d movement) {
        for(Entity entity : findRidingEntities()){

            if(movementType == MovementType.SELF && getWorld() instanceof ServerWorld serverWorld){
                if(entity instanceof ServerPlayerEntity player){
                    for(ServerPlayerEntity player1 : PlayerLookup.tracking(this)){
                        ServerPlayNetworking.send(player1,new YipperPayload(this.getId(),player.getId(),movement.getX(),movement.getY(),movement.getZ()));
                    }
                }

            }
            entity.move(MovementType.SHULKER_BOX,movement);
        }
        super.move(movementType, movement);
    }

    protected List<Entity> findRidingEntities() {

        List<Entity> onTopOfEntities2 = new ArrayList<>();
        List<Entity> onTopOfEntities = getWorld().getOtherEntities(this, getBoundingBox().contract(0, getHeight() - 1, 0).offset(new Vec3d(0, getHeight() - 0.5, 0)).expand(-.05, 0.5, -.05));
            for (Entity entity : onTopOfEntities) {
                if (entity != null && entity.getY() >= this.getY() + 0.5 )
                    onTopOfEntities2.add(entity);
            }
        return onTopOfEntities2;
    }
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_CREEPER_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_CREEPER_DEATH;
    }
    @Override
    public void tick() {
        if(getWorld().isClient())
        {
            for(int i = 0; i < playerEntities.size();i++){
                PlayerEntity player = playerEntities.get(i);
                Vec3d move = positions.get(i);
                player.move(MovementType.SHULKER_BOX,move);
            }
        }

        if(!playerEntities.isEmpty()){
            playerEntities.clear();
            positions.clear();
        }
        LivingEntity target = getTarget();
        if(target!= null){
            if( target.getHealth()/target.getMaxHealth()>=0.9){
                this.setTarget(null);
            }
        }

        super.tick();
    }


    @Override
    public boolean isCollidable(@Nullable Entity entity) {
        return true;
    }

    @Override
    public boolean isInAttackRange(LivingEntity entity) {
        return distanceTo(entity)<4;
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new MeleeAttackGoal(this, 0.9, true));
        this.goalSelector.add(3, new WanderNearTargetGoal(this, 0.9, 7.0F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.goalSelector.add(3, new FleeEntityGoal(this, OcelotEntity.class, 6.0F, 1.0, 1.2));
        this.goalSelector.add(3, new FleeEntityGoal(this, CatEntity.class, 6.0F, 1.0, 1.2));
        this.goalSelector.add(2, new FleeEntityGoal(this, PlayerEntity.class, 3F, 0.9, 1.2));
        this.goalSelector.add(2, new FleeEntityGoal(this, IronGolemEntity.class, 6.0F, 0.9, 2));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.2));
        this.targetSelector.add(3, new ActiveTargetGoal<>(this, HostileEntity.class,5, true,true, (entity,serverWorld)->{
            HostileEntity hostileEntity = (HostileEntity)entity;
            return hostileEntity.getTarget()!=null && !(hostileEntity instanceof YipperEntity) && hostileEntity.getHealth()/hostileEntity.getMaxHealth() < 0.9;
        }));

        super.initGoals();
    }


    public static DefaultAttributeContainer.Builder createYipperAttributes() {
        return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH,30.0).add(EntityAttributes.FOLLOW_RANGE, 35.0).add(EntityAttributes.MOVEMENT_SPEED, 0.23f).add(EntityAttributes.ATTACK_DAMAGE, 0).add(EntityAttributes.ARMOR, 3.0);
    }
}
