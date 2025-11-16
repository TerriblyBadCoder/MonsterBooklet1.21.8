package net.atired.monsterbooklet.entities;

import net.atired.monsterbooklet.init.MBparticleInit;
import net.atired.monsterbooklet.networking.payload.YipperPayload;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.OcelotEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SnipperEntity extends HostileEntity {

    private static final TrackedData<Integer> SNIPPER_TICKS = DataTracker.registerData(SnipperEntity.class, TrackedDataHandlerRegistry.INTEGER);
    public SnipperEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    public void setBoomTicks(int charging){
        this.dataTracker.set(SNIPPER_TICKS,charging);
    }
    public int getBoomTicks(){
        return (int)this.dataTracker.get(SNIPPER_TICKS);
    }
    @Override
    public boolean tryAttack(ServerWorld serverWorld,Entity target){
        if(distanceTo(target)<2&&getBoomTicks()==-1){
           setBoomTicks(20);
        }

        return false;
    }

    @Override
    public void move(MovementType movementType, Vec3d movement) {

        super.move(movementType, movement);
    }


    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_CREEPER_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_CREEPER_DEATH;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(SNIPPER_TICKS,-1);
        super.initDataTracker(builder);
    }
    private List<Entity> getRandomEntity(){
        switch (getRandom().nextInt(5)){
            case 0: return List.of(new StrayEntity(EntityType.STRAY,getWorld()));
            case 1: return List.of(new SilverfishEntity(EntityType.SILVERFISH,getWorld()),new SilverfishEntity(EntityType.SILVERFISH,getWorld()),new SilverfishEntity(EntityType.SILVERFISH,getWorld()));
            case 2: return List.of(new CreeperEntity(EntityType.CREEPER,getWorld()));
            case 3: return List.of(new SkeletonEntity(EntityType.SKELETON,getWorld()),new SilverfishEntity(EntityType.SILVERFISH,getWorld()));
        }
        return List.of(new ZombieEntity(getWorld()),new ZombieEntity(getWorld()));
    }
    @Override
    public void tick() {
        LivingEntity target = getTarget();
        if(getBoomTicks()>0&& getWorld() instanceof ServerWorld serverWorld){
            if(target!=null){
                setBoomTicks(getBoomTicks()-2);
                if(getBoomTicks()==0){
                    serverWorld.spawnParticles(MBparticleInit.SNIPPER_PARTICLE,getX(),getBodyY(0.0),getZ(),1,0,0,0,0);
                    serverWorld.spawnParticles(ParticleTypes.SNOWFLAKE,getX(),getBodyY(0.5),getZ(),24,0.4,0.6,0.4,0.5);
                    serverWorld.spawnParticles(ParticleTypes.SNOWFLAKE,getX(),getBodyY(0.5),getZ(),24,0.4,0.6,0.4,0.1);
                    for(Entity entity : getRandomEntity()){
                        entity.setPos(getParticleX(0.2),getY(),getParticleZ(0.2));
                        entity.setVelocity((Math.random()-0.5)/5,0.6,(Math.random()-0.5)/5);
                        if(entity instanceof HostileEntity hostileEntity){
                            hostileEntity.initialize(serverWorld,serverWorld.getLocalDifficulty(getBlockPos()), SpawnReason.NATURAL,null);

                                ItemStack stack = new ItemStack(Items.LEATHER_HELMET);
                                stack.setDamage(getRandom().nextBetween(20,40));
                                hostileEntity.equipStack(EquipmentSlot.HEAD,stack);

                        }

                        serverWorld.spawnEntity(entity);
                    }

                    this.discard();
                    return;
                }
            }
            else{
                setBoomTicks(-1);
            }
        }

        super.tick();
    }




    @Override
    public boolean isCollidable(@Nullable Entity entity) {
        return false;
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
        this.goalSelector.add(2, new FleeEntityGoal(this, IronGolemEntity.class, 6.0F, 0.9, 2));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.2));
        this.targetSelector.add(3, new ActiveTargetGoal<>(this, PlayerEntity.class,5, true,true, (entity,serverWorld)->{
            return true;
        }));

        super.initGoals();
    }


    public static DefaultAttributeContainer.Builder createYipperAttributes() {
        return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH,20.0).add(EntityAttributes.FOLLOW_RANGE, 35.0).add(EntityAttributes.MOVEMENT_SPEED, 0.08f).add(EntityAttributes.ATTACK_DAMAGE, 0).add(EntityAttributes.ARMOR, 2.0);
    }
}
