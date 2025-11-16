package net.atired.monsterbooklet.entities;

import net.fabricmc.loader.impl.lib.sat4j.core.Vec;
import net.minecraft.block.*;
import net.minecraft.client.particle.BlockDustParticle;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.OcelotEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;

public class FiendEntity extends HostileEntity {
    private BlockState block;
    protected static final TrackedData<BlockState> STATE_TRACKED_DATA;
    protected static final TrackedData<Integer> WINDUP_TICKS;
    private static final List<Block> BLOCK_LIST = List.of(Blocks.TNT,Blocks.STONE,Blocks.ANDESITE,Blocks.DIORITE,Blocks.DEEPSLATE,Blocks.ANVIL,Blocks.SNOW_BLOCK);
    public FiendEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }
    public void setBlockState(BlockState state){
        this.dataTracker.set(STATE_TRACKED_DATA,state);
    }
    public BlockState getBlockState(){
        return this.dataTracker.get(STATE_TRACKED_DATA);
    }

    public void setWindupTicks(int windupTicks){
        this.dataTracker.set(WINDUP_TICKS,windupTicks);
    }
    public int getWindupTicks(){
        return this.dataTracker.get(WINDUP_TICKS);
    }

    @Nullable
    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        setBlockState(BLOCK_LIST.get(this.getRandom().nextBetween(0,BLOCK_LIST.size()-1)).getDefaultState());
        return super.initialize(world, difficulty, spawnReason, entityData);
    }

    @Override
    public void tick() {
        if(this.getWindupTicks()>=0){
            this.setWindupTicks(this.getWindupTicks()+1);
        }
        else if(this.getWindupTicks()<-1&&this.isOnGround()&&this.getWorld().isClient){
            for (int i = 0; i < 5; i++) {
                this.getWorld().addParticleClient( new BlockStateParticleEffect(ParticleTypes.DUST_PILLAR, this.getWorld().getBlockState(getBlockPos().add(0,-1,0))),getParticleX(0.4),getY(),getParticleZ(0.4),0,0.3,0);

            }
        }
        super.tick();
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(STATE_TRACKED_DATA, Blocks.STONE.getDefaultState());
        builder.add(WINDUP_TICKS, -1);
    }

    public static DefaultAttributeContainer.Builder createFiendAttributes() {
        return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH,15.0).add(EntityAttributes.FOLLOW_RANGE, 35.0).add(EntityAttributes.MOVEMENT_SPEED, 0.15f).add(EntityAttributes.ATTACK_DAMAGE, 0).add(EntityAttributes.ARMOR, 3.0);
    }
    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new PeltWithBlocksGoal(this));
        this.goalSelector.add(3, new FiendAttackGoal(this,0.3,true));
        this.goalSelector.add(5, new GoToWalkTargetGoal(this, 1.0));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 0.5));
        this.targetSelector.add(1, (new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
        this.targetSelector.add(2, new ActiveTargetGoal(this, PlayerEntity.class, true));
    }
    public void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.put("BlockState", NbtHelper.fromBlockState(getBlockState()));
    }

    @Override
    protected void writeCustomData(WriteView view) {
        view.put("BlockState",BlockState.CODEC,getBlockState());
        super.writeCustomData(view);
    }

    @Override
    protected void readCustomData(ReadView view) {
        if(view.read("BlockState",BlockState.CODEC).isPresent())
            setBlockState(view.read("BlockState",BlockState.CODEC).get());

        super.readCustomData(view);
    }


    static {
        STATE_TRACKED_DATA = DataTracker.registerData(FiendEntity.class, TrackedDataHandlerRegistry.BLOCK_STATE);
        WINDUP_TICKS =  DataTracker.registerData(FiendEntity.class, TrackedDataHandlerRegistry.INTEGER);
    }
    private static class FiendAttackGoal extends MeleeAttackGoal{
        private int recoupTicks;
        private int preTicks;
        private final FiendEntity fiend;

        public FiendAttackGoal(FiendEntity mob, double speed, boolean pauseWhenMobIdle) {
            super(mob, speed, pauseWhenMobIdle);
            this.fiend = mob;
        }

        @Override
        public void tick() {

            LivingEntity livingEntity = this.fiend.getTarget();
            if (livingEntity != null) {
                boolean bl = this.fiend.getVisibilityCache().canSee(livingEntity);
                if (this.fiend.distanceTo(livingEntity)>5) {
                    if(this.preTicks==0){
                        this.fiend.getNavigation().setSpeed(0.3f/4);
                    }
                    this.preTicks+=1;
                    if(preTicks>50){
                        this.fiend.getNavigation().stop();
                        if(this.recoupTicks==0){

                            this.fiend.setWindupTicks(-2);
                        }
                        this.recoupTicks+=1;
                        if(this.recoupTicks>=40){
                            this.fiend.setBlockState(BLOCK_LIST.get(this.fiend.getRandom().nextBetween(0,BLOCK_LIST.size()-1)).getDefaultState());
                            stop();
                        }
                        return;
                    }

                }
                else if(this.recoupTicks>0 || this.preTicks>0){
                    this.fiend.getNavigation().setSpeed(0.3f);
                    this.fiend.setWindupTicks(-1);
                    this.recoupTicks = Math.clamp(this.recoupTicks-1,0,12);
                    this.preTicks = 0;
                    super.tick();
                    return;
                }
            }
            super.tick();
        }

        @Override
        public void stop() {
            this.fiend.setWindupTicks(-1);
            this.recoupTicks = 0;
            this.preTicks = 0;
            super.stop();
        }

        @Override
        public boolean canStart() {
            if(this.fiend.getBlockState().isAir())
                return super.canStart();
            else
                return false;
        }
    }
    private static class PeltWithBlocksGoal extends Goal {
        private final FiendEntity fiend;
        private int throwTicks;
        private int targetVisibleTicks;

        public PeltWithBlocksGoal(FiendEntity fiend) {
            this.fiend = fiend;
            this.throwTicks = 0;
            this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
        }

        public boolean canStart() {
            LivingEntity livingEntity = this.fiend.getTarget();
            return livingEntity != null && livingEntity.isAlive() && this.fiend.canTarget(livingEntity)&&!(this.fiend.getBlockState().getBlock() instanceof AirBlock);
        }

        @Override
        public void start() {
            this.throwTicks = 0;
            super.start();
        }

        @Override
        public void stop() {
            this.throwTicks = 0;
            this.targetVisibleTicks = 0;
            if(this.fiend!=null){
                this.fiend.setWindupTicks(-1);
            }
            super.stop();
        }

        @Override
        public void tick() {
            LivingEntity livingEntity = this.fiend.getTarget();
            if (livingEntity != null) {
                boolean bl = this.fiend.getVisibilityCache().canSee(livingEntity);
                if (bl){
                    this.fiend.getLookControl().lookAt(livingEntity, 10.0F, 10.0F);
                    this.targetVisibleTicks+=1;

                }

            }
            if(this.targetVisibleTicks>=10 && !this.fiend.getWorld().isClient) {
                if(this.throwTicks == 0)
                    this.fiend.setWindupTicks(0);
                this.throwTicks+=1;
                if(this.throwTicks==3){
                    this.fiend.getWorld().playSound(this.fiend,this.fiend.getBlockPos(), SoundEvents.BLOCK_DISPENSER_LAUNCH, SoundCategory.NEUTRAL,4,0.3f);
                    BlockState state= this.fiend.getBlockState();
                    if(state.getBlock() == Blocks.TNT){
                        TntEntity entity = new TntEntity(this.fiend.getWorld(),this.fiend.getX(),this.fiend.getBodyY(0.9),this.fiend.getZ(),this.fiend);
                        Vec3d dir = livingEntity.getPos().subtract(this.fiend.getPos()).add(0,3,0).normalize().multiply(Math.pow(livingEntity.distanceTo(this.fiend),0.7f)/8f+0.1f);
                        entity.setVelocity(dir);
                        entity.setFuse(40);

                        this.fiend.getWorld().spawnEntity(entity);
                    }
                    else{
                        FiendThrownBlockEntity entity = new FiendThrownBlockEntity(this.fiend.getWorld(),this.fiend.getX(),this.fiend.getBodyY(0.9),this.fiend.getZ(),this.fiend);
                        Vec3d dir = livingEntity.getPos().subtract(this.fiend.getPos()).add(0,7,0).normalize().multiply(Math.pow(livingEntity.distanceTo(this.fiend),0.7f)/11f+0.1f);
                        entity.setVelocity(dir);
                        entity.setBlockState(state);
                        this.fiend.getWorld().spawnEntity(entity);
                        if(state.getBlock() == Blocks.SNOW_BLOCK){
                            for (int i = 0; i < 20; i++) {
                                SnowballEntity snowballEntity = new SnowballEntity(this.fiend.getWorld(),this.fiend.getX(),this.fiend.getBodyY(0.9),this.fiend.getZ(),new ItemStack(Items.SNOWBALL));
                                snowballEntity.setOwner(this.fiend);
                                Vec3d newDir = new Vec3d(this.fiend.getRandom().nextTriangular(dir.getX(), 3),this.fiend.getRandom().nextTriangular(dir.getY(), 3), this.fiend.getRandom().nextTriangular(dir.getZ(), 3)).normalize().multiply(dir.length());
                                snowballEntity.setVelocity(newDir);
                                this.fiend.getWorld().spawnEntity(snowballEntity);
                            }
                        }
                    }
                    this.fiend.setBlockState(Blocks.AIR.getDefaultState());
                    stop();
                }

            }
            super.tick();
        }
    }
    public static boolean canFiendSpawn(EntityType<? extends HostileEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
        return canSpawnInDark(type,world,spawnReason,pos,random)&&pos.getY()<20;
    }
}
