package net.atired.monsterbooklet.entities;

import net.atired.monsterbooklet.init.MBitemInit;
import net.atired.monsterbooklet.init.MBparticleInit;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.World;

import java.util.EnumSet;

public class BucketHeadEntity extends ZombieEntity {
    private static final TrackedData<Byte> BUCKET_HEAD_CHARGING;
    private static final TrackedData<Integer> BUCKET_HEAD_TICKS;
    public BucketHeadEntity(EntityType<? extends ZombieEntity> entityType, World world) {
        super(entityType, world);
    }
    public void setCharging(byte charging){
        this.dataTracker.set(BUCKET_HEAD_CHARGING,charging);
    }
    public boolean isCharging(){
        return this.dataTracker.get(BUCKET_HEAD_CHARGING)==(1);
    }
    public byte getCharging(){
        return this.dataTracker.get(BUCKET_HEAD_CHARGING);
    }
    public void setChargingTicks(int charging){
        this.dataTracker.set(BUCKET_HEAD_TICKS,charging);
    }
    public int getChargingTicks(){
        return (int)this.dataTracker.get(BUCKET_HEAD_TICKS);
    }
    static {
        BUCKET_HEAD_CHARGING = DataTracker.registerData(BucketHeadEntity.class, TrackedDataHandlerRegistry.BYTE);
        BUCKET_HEAD_TICKS = DataTracker.registerData(BucketHeadEntity.class, TrackedDataHandlerRegistry.INTEGER);
    }

    @Override
    public void tick() {
        if(isCharging() && getWorld().isClient){
            getWorld().addParticleClient(ParticleTypes.SPLASH,getX()+(Math.random()-0.5)/2f,getEyeY()+(Math.random()-0.5)/2f,getZ()+(Math.random()-0.5)/2f,0,0.4,0);
        }
        if(getChargingTicks()>0){
            setChargingTicks(getChargingTicks()-1);
        }

        super.tick();
    }

    @Override
    public boolean tryAttack(ServerWorld serverWorld,Entity target) {
        boolean tried = super.tryAttack(serverWorld,target);
        Vec3d norHor = target.getPos().subtract(this.getPos()).multiply(1,0,1).normalize();
        if(!this.isOnGround() && target instanceof LivingEntity living&&this.getEquippedStack(EquipmentSlot.MAINHAND).getItem()==MBitemInit.STEEL_HATCHET){
            living.setVelocity(norHor.multiply(0.8).add(0,-0.5,0));
            if(tried){
                serverWorld.spawnParticles(MBparticleInit.CLEAVER_PARTICLE,living.getX()+0.5,living.getBodyY(0.5),living.getZ()+0.5,6,0,0.3,0,0);
                serverWorld.spawnParticles(ParticleTypes.CRIT,living.getX(),living.getBodyY(0.5),living.getZ(),6,0.3,0.3,0.3,0.2);
            }
        }
        if(tried||
                isOnGround()){
            this.swingHand(Hand.MAIN_HAND);
        }
        if(tried  && target instanceof LivingEntity living&& isCharging()){
            living.velocityModified = true;
            living.velocityDirty = true;

            living.setVelocity(norHor.multiply(-0.2).add(0,1,0));
            if(this.getEquippedStack(EquipmentSlot.MAINHAND).getItem()==MBitemInit.STEEL_HATCHET){
                this.setVelocity(0,0.76,0);
                living.setVelocity(0,0.8,0);
                this.addVelocity(norHor.multiply(0.3));
                living.hurtTime = 1;
            }
            setChargingTicks(7);
        }

        return tried;
    }

    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(BUCKET_HEAD_CHARGING, (byte)0);
        builder.add(BUCKET_HEAD_TICKS, 0);
    }

    @Override
    protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
        super.initEquipment(random, localDifficulty);
        this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.AIR));
        if (random.nextFloat() < (this.getWorld().getDifficulty() == Difficulty.HARD ? 0.49F : 0.2F)) {
            int i = random.nextInt(4);
            if (i == 0) {
                this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_AXE));
            }
            else if (i <= 2) {
                this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(MBitemInit.STEEL_HATCHET));
            }
            else{
                this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.STONE_AXE));
            }
        }
        else{
            this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.STONE_SHOVEL));
        }
    }

    @Override
    protected void initGoals() {
        super.initGoals();
    }

    @Override
    protected void initCustomGoals() {
        this.goalSelector.add(1, new RamAtEntityGoal(this));
        this.goalSelector.add(6, new MoveThroughVillageGoal(this, 1.0, true, 4, this::canBreakDoors));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.0));
        this.targetSelector.add(1, (new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[]{ZombifiedPiglinEntity.class}));
        this.targetSelector.add(2, new ActiveTargetGoal(this, PlayerEntity.class, true));
        this.targetSelector.add(3, new ActiveTargetGoal(this, MerchantEntity.class, false));
        this.targetSelector.add(3, new ActiveTargetGoal(this, IronGolemEntity.class, true));
        this.targetSelector.add(5, new ActiveTargetGoal(this, TurtleEntity.class, 10, true, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
    }
    @Override
    protected boolean burnsInDaylight() {
        return false;
    }

    @Override
    public void takeKnockback(double strength, double x, double z) {
        if(isCharging()){
            return;
        }
        super.takeKnockback(strength, x, z);
    }

    private static class RamAtEntityGoal extends MeleeAttackGoal {
        private final BucketHeadEntity bucketHead;
        private Vec3d pos = Vec3d.ZERO;
        private int ramTime = 0;
        private int ramCD = 0;
        private int ramBefore = 0;
        private Vec3d pathDash;
        private boolean isRamming;

        public RamAtEntityGoal(BucketHeadEntity bucketHead) {
            super(bucketHead,1.0f,true);
            this.bucketHead = bucketHead;
            this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
        }

        @Override
        public void tick() {
            LivingEntity livingEntity = this.bucketHead.getTarget();
            if(livingEntity == null){
                stopCharging();
            }
            if (livingEntity != null && !this.isRamming && this.ramCD==0 && this.bucketHead.isOnGround()) {
                boolean bl = this.bucketHead.getVisibilityCache().canSee(livingEntity);
                if (bl && this.bucketHead.distanceTo(livingEntity) > 3 && Math.abs((livingEntity.getY()-this.bucketHead.getY()))<1 && (Math.abs((livingEntity.getX()-this.bucketHead.getX()))<2||Math.abs((livingEntity.getZ()-this.bucketHead.getZ()))<2)) {
                    this.isRamming = true;
                    this.ramBefore = 9;
                    this.bucketHead.setCharging((byte)2);
                    this.bucketHead.getNavigation().stop();
                    this.pathDash = livingEntity.getPos().subtract(this.bucketHead.getPos()).multiply(1,0,1).normalize().multiply(0.6);
                    this.mob.lookAt(EntityAnchorArgumentType.EntityAnchor.EYES,livingEntity.getPos().add(0,1.8f,0));
                }
            }
            if(this.isRamming){
                if(this.ramBefore>0){
                    this.ramBefore-=1;
                    if(this.ramBefore==0){
                        this.bucketHead.setCharging((byte)1);
                    }
                }
                else{
                    this.bucketHead.addVelocity(this.pathDash);
                    if(this.bucketHead.distanceTo(livingEntity)<1.8){
                        attack(livingEntity);
                    }
                    ramTime+=1;
                    if(ramTime>12){
                        stopCharging();
                    }
                }

            }
            else {
                if(this.ramCD>0){
                    this.ramCD-=1;
                }
                this.ramTime = 0;
                super.tick();
            }

        }

        @Override
        protected void attack(LivingEntity target) {
            if (this.canAttack(target)) {

                this.bucketHead.tryAttack(getServerWorld(target),target);
                stopCharging();
            }
        }
        private void stopCharging(){

            if(this.bucketHead.isCharging())
                this.bucketHead.setChargingTicks(7);
            else if(this.bucketHead.isOnGround()){
                resetCooldown();
            }
            this.ramCD = 40;
            this.bucketHead.setCharging((byte)0);
            this.isRamming = false;
            this.ramTime = 0;
        }
        @Override
        protected boolean canAttack(LivingEntity target) {
            if(isRamming){
                boolean can = this.bucketHead.getAttackBox().expand(12).intersects(target.getBoundingBox()) && this.mob.getVisibilityCache().canSee(target);
                return can;
            }
            return super.canAttack(target);
        }

        @Override
        public void stop() {
            stopCharging();
            super.stop();
        }

        @Override
        public boolean canStart() {
            LivingEntity livingEntity = this.bucketHead.getTarget();
            return livingEntity != null && livingEntity.isAlive() && this.bucketHead.canTarget(livingEntity) ;
        }
    }
}
