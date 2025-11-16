package net.atired.monsterbooklet.entities;

import net.atired.monsterbooklet.init.MBblockInit;
import net.atired.monsterbooklet.init.MBentityTypeInit;
import net.atired.monsterbooklet.init.MBparticleInit;
import net.atired.monsterbooklet.misc.MBgetDatNoise;
import net.minecraft.block.Blocks;
import net.minecraft.block.MyceliumBlock;
import net.minecraft.block.ShortPlantBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BlackMoldEntity extends PassiveEntity  {
    private static final TrackedData<Integer> MOLD_TICKS = DataTracker.registerData(BlackMoldEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public BlackMoldEntity(EntityType<? extends PassiveEntity> entityType, World world) {
        super(entityType, world);
    }
    public void setMoldTicks(int charging){
        this.dataTracker.set(MOLD_TICKS,charging);
    }
    public int getMoldTicks(){
        return (int)this.dataTracker.get(MOLD_TICKS);
    }
    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }
    public static DefaultAttributeContainer.Builder createMoldAttributes() {
        return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH,20.0).add(EntityAttributes.FOLLOW_RANGE, 35.0).add(EntityAttributes.MOVEMENT_SPEED, 0.1f).add(EntityAttributes.ATTACK_DAMAGE, 0).add(EntityAttributes.ARMOR, 0.0);
    }


    public boolean canImmediatelyDespawn(double distanceSquared) {
        return false;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(MOLD_TICKS,-1);
        super.initDataTracker(builder);
    }
    @Override
    protected void initGoals() {
        this.goalSelector.add(3, new WanderNearTargetGoal(this, 0.9, 8.0F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.goalSelector.add(3, new FleeEntityGoal(this, CowEntity.class, 2.0F, 1.0, 1.2));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.3));
        super.initGoals();
    }
    private EntityData initializeRider(ServerWorldAccess world, LocalDifficulty difficulty, MobEntity rider, @Nullable EntityData entityData) {
        rider.refreshPositionAndAngles(this.getX(), this.getY(), this.getZ(), this.getYaw(), 0.0F);
        rider.initialize(world, difficulty, SpawnReason.JOCKEY, entityData);
        rider.startRiding(this, true);
        return new PassiveEntity.PassiveData(0.0F);
    }

    @Override
    public Vec3d getPassengerRidingPos(Entity passenger) {
        return super.getPassengerRidingPos(passenger).add(0,-0.2,0);
    }

    @Override
    public boolean damage(ServerWorld serverWorld,DamageSource source, float amount) {
        dismountVehicle();
        if(amount>2){
            serverWorld.spawnParticles(MBparticleInit.MOLD_PARTICLE, getX(), getBodyY(0.1) + 0.3f, getZ(), 5, 0.3, 0.1, 0.3, 0.2);
            serverWorld.spawnParticles(MBparticleInit.MOLDSMALL_PARTICLE, getX(), getBodyY(0.1) + 0.3f, getZ(), 10, 0.5, 0.1, 0.5, 0.4);
            spreadMold(getPos());
            return false;
        }
        return super.damage(serverWorld,source, amount);
    }

    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        Random random = world.getRandom();
        if (random.nextInt(2) == 0) {
            PassiveEntity passiveEntity = (PassiveEntity) MBentityTypeInit.BLACK_MOLD.create(world.toServerWorld(),SpawnReason.MOB_SUMMONED);
            if (passiveEntity != null) {
                entityData = this.initializeRider(world, difficulty, passiveEntity, (EntityData)null);
            }
        } else {
            entityData = new PassiveEntity.PassiveData(0.0F);
        }

        return super.initialize(world, difficulty, spawnReason, entityData);
    }
    public void spreadMold(Vec3d pos){

        if(getWorld() instanceof ServerWorld serverWorld){
            if(isOnGround()){
                serverWorld.spawnParticles(MBparticleInit.MOLDSPLAT_PARTICLE,getX(),getBodyY(0.1),getZ(),1,0,0.0,0,0.0);

            }
            serverWorld.spawnParticles(MBparticleInit.MOLD_PARTICLE,getX(),getBodyY(0.1)+0.3f,getZ(),5,0,0.1,0,0.1);
            serverWorld.spawnParticles(MBparticleInit.MOLDSMALL_PARTICLE,getX(),getBodyY(0.1)+0.3f,getZ(),30,0.4,0.1,0.4,0.3);

            for (int x = -6; x < 6; x++) {
                for (int y = -6; y < 6; y++) {
                    for (int z = -6; z < 6; z++) {
                        float noise = Math.max(MBgetDatNoise.sampleNoise3D(x+(int)pos.x,y+(int)pos.y,z+(int)pos.z,10)/2.0f,MBgetDatNoise.sampleNoise3D(x+(int)pos.x,y+(int)pos.y,z+(int)pos.z,8));
                        if(noise>0.14){
                            BlockPos bpos = new BlockPos(x+(int)pos.x,y+(int)pos.y,z+(int)pos.z);
                            if(!getWorld().isClient()&&new Vec3d(x,y,z).length()<8)
                            {   Vec3d cent = bpos.toCenterPos();
                                if(getWorld().getBlockState(bpos).isIn(BlockTags.DIRT)&&!getWorld().getBlockState(bpos.up()).isSolid()){
                                    serverWorld.spawnParticles(MBparticleInit.MOLDSMALL_PARTICLE,cent.x,cent.y+0.4f,cent.z,4,0.3,0.2,0.3,0.5);
                                    if(noise>0.7){
                                        serverWorld.spawnParticles(MBparticleInit.MOLD_PARTICLE,cent.x,cent.y+0.45f,cent.z,2,0.25,0.05,0.25,0.1);
                                    }
                                    getWorld().setBlockState(bpos, MBblockInit.BLACK_MOLD.getDefaultState(),2);
                                }
                                if((noise>0.3&&random.nextFloat()>0.66&&!getWorld().getBlockState(bpos).isSolid()&&getWorld().getBlockState(bpos.down()).isIn(BlockTags.DIRT))||getWorld().getBlockState(bpos).getBlock() instanceof ShortPlantBlock){
                                    getWorld().setBlockState(bpos, MBblockInit.SHORT_MOLD.getDefaultState(),2);
                                    serverWorld.spawnParticles(MBparticleInit.MOLDSMALL_PARTICLE,cent.x,cent.y-0.4f,cent.z,4,0.3,0.2,0.3,0.5);
                                }
                            }

                        }
                    }
                }
            }
            discard();
        }

    }
    @Override
    public void tick() {
        if(getWorld() instanceof ServerWorld serverWorld && Math.random()>0.6){
            //serverWorld.spawnParticles(ParticleTypes.ASH,getParticleX(0.4),getBodyY(0.9),getParticleZ(0.4),1,0,0,0,0.1);
        }
        int mold = getMoldTicks();
        if(mold>3&&mold<11){
            getWorld().addParticleClient(MBparticleInit.MOLDSMALL_PARTICLE,getParticleX(Math.random()),getBodyY(0.1),getParticleZ(Math.random()),0,0.1,0);
        }
        if((age>100||(age<30))&&!hasPassengers()&&!hasVehicle()&&mold!=-1){
            if(!getWorld().isClient())
                setMoldTicks(mold-1);
            Vec3d pos = getPos();
            if(getMoldTicks()<=0){
                if(age<100){
                    discard();
                }
                else{
                    this.spreadMold(pos);
                }
            }
        }
        else if(mold==-1){
            if(!getWorld().isClient())
                setMoldTicks(12+random.nextBetween(5,12));
        }
        super.tick();
    }
}
