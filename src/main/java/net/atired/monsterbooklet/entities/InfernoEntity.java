package net.atired.monsterbooklet.entities;

import net.atired.monsterbooklet.MonsterBooklet;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.structure.processor.StructureProcessorLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.gen.structure.StructureKeys;
import net.minecraft.world.gen.structure.StructureType;
import net.minecraft.world.gen.structure.Structures;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;

public class InfernoEntity extends HostileEntity {
    public InfernoEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.setPathfindingPenalty(PathNodeType.WATER, -1.0F);
        this.setPathfindingPenalty(PathNodeType.LAVA, 12.0F);
        this.setPathfindingPenalty(PathNodeType.DANGER_FIRE, 0.5F);
        this.setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, 0.0F);
    }
    private float eyeOffset = 0.5F;
    private int eyeOffsetCooldown;
    private static final TrackedData<Byte> INFERNO_FLAGS;
    protected void initGoals() {
        this.goalSelector.add(4, new ShootFireballGoal(this));
        this.goalSelector.add(5, new GoToWalkTargetGoal(this, 1.0));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.0, 0.0F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.targetSelector.add(1, (new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
        this.targetSelector.add(2, new ActiveTargetGoal(this, PlayerEntity.class, true));
    }
    @Override
    protected void onKilledBy(@Nullable LivingEntity adversary) {
        if(adversary instanceof PlayerEntity player){
            if(player.getWorld() instanceof ServerWorld serverWorld){
                ServerRecipeManager manager = serverWorld.getRecipeManager();
                RecipeEntry<?> key = manager.get(RegistryKey.of(RegistryKeys.RECIPE,MonsterBooklet.id("booster_pad_craft"))).get();
                player.unlockRecipes(Collections.singleton(key));
            }
        }
        super.onKilledBy(adversary);
    }
    @Override
    public boolean isFireImmune() {

        return true;
    }
    public static boolean canSpawnInferno(EntityType<? extends HostileEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
        return canSpawnInDark(type,world,spawnReason,pos,random);
    }
    public static DefaultAttributeContainer.Builder createInfernoAttributes() {
        return HostileEntity.createHostileAttributes().add(EntityAttributes.ATTACK_DAMAGE, 6.0).add(EntityAttributes.MOVEMENT_SPEED, 0.23000000417232513).add(EntityAttributes.FOLLOW_RANGE, 48.0).add(EntityAttributes.MAX_HEALTH, 15.0);
    }

    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(INFERNO_FLAGS, (byte)0);
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_BLAZE_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_BLAZE_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_BLAZE_DEATH;
    }

    public float getBrightnessAtEyes() {
        return 1.0F;
    }

    public void tickMovement() {
        if (!this.isOnGround() && this.getVelocity().y < 0.0) {
            this.setVelocity(this.getVelocity().multiply(1.0, 0.6, 1.0));
        }

        if (this.getWorld().isClient) {
            if (this.random.nextInt(24) == 0 && !this.isSilent()) {
                this.getWorld().playSound(this,this.getX() + 0.5, this.getY() + 0.5, this.getZ() + 0.5, SoundEvents.ENTITY_BLAZE_BURN, this.getSoundCategory(), 1.0F + this.random.nextFloat(), this.random.nextFloat() * 0.7F + 0.3F);
            }

            for(int i = 0; i < 2; ++i) {
                this.getWorld().addParticleClient(ParticleTypes.LARGE_SMOKE, this.getParticleX(0.5), this.getRandomBodyY(), this.getParticleZ(0.5), 0.0, 0.0, 0.0);
            }
        }

        super.tickMovement();
    }

    public boolean hurtByWater() {
        return true;
    }

    protected void mobTick(ServerWorld serverWorld) {
        --this.eyeOffsetCooldown;
        if (this.eyeOffsetCooldown <= 0) {
            this.eyeOffsetCooldown = 100;
            this.eyeOffset = (float)this.random.nextTriangular(0.5, 6.891);
        }

        LivingEntity livingEntity = this.getTarget();
        if (livingEntity != null && livingEntity.getEyeY() > this.getEyeY() + (double)this.eyeOffset && this.canTarget(livingEntity)) {
            Vec3d vec3d = this.getVelocity();
            this.setVelocity(this.getVelocity().add(0.0, (0.30000001192092896 - vec3d.y), 0.0));
            this.velocityDirty = true;
        }

        super.mobTick(serverWorld);
    }

    public boolean isOnFire() {
        return this.isFireActive();
    }

    private boolean isFireActive() {
        return ((Byte)this.dataTracker.get(INFERNO_FLAGS) & 1) != 0;
    }

    void setFireActive(boolean fireActive) {
        byte b = (Byte)this.dataTracker.get(INFERNO_FLAGS);
        if (fireActive) {
            b = (byte)(b | 1);
        } else {
            b &= -2;
        }

        this.dataTracker.set(INFERNO_FLAGS, b);
    }



    static {
        INFERNO_FLAGS = DataTracker.registerData(InfernoEntity.class, TrackedDataHandlerRegistry.BYTE);
    }

    private static class ShootFireballGoal extends Goal {
        private final InfernoEntity inferno;
        private int fireballsFired;
        private int fireballCooldown;
        private int targetNotVisibleTicks;

        public ShootFireballGoal(InfernoEntity blaze) {
            this.inferno = blaze;
            this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
        }

        public boolean canStart() {
            LivingEntity livingEntity = this.inferno.getTarget();
            return livingEntity != null && livingEntity.isAlive() && this.inferno.canTarget(livingEntity);
        }

        public void start() {
            this.fireballsFired = 0;
        }

        public void stop() {
            this.inferno.setFireActive(false);
             this.targetNotVisibleTicks = 0;
        }

        public boolean shouldRunEveryTick() {
            return true;
        }

        public void tick() {
            --this.fireballCooldown;
            LivingEntity livingEntity = this.inferno.getTarget();
            if (livingEntity != null) {
                boolean bl = this.inferno.getVisibilityCache().canSee(livingEntity);
                if (bl) {
                    this.targetNotVisibleTicks = 0;
                } else {
                    ++this.targetNotVisibleTicks;
                }

                double d = this.inferno.squaredDistanceTo(livingEntity);
                if (d < 81.0) {
                    if (!bl) {
                        return;
                    }

                    if (this.fireballCooldown <= 0 && d < 3.0) {
                        this.fireballCooldown = 20;
                        this.inferno.tryAttack(getServerWorld(this.inferno),livingEntity);
                    }

                    this.inferno.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.0);
                } if (d < this.getFollowRange() * this.getFollowRange() && bl) {
                    double e = livingEntity.getX() - this.inferno.getX();
                    double f = livingEntity.getBodyY(0.5) - this.inferno.getBodyY(0.5)+this.inferno.squaredDistanceTo(livingEntity)/32;
                    double g = livingEntity.getZ() - this.inferno.getZ();
                    if (this.fireballCooldown <= 0) {
                        ++this.fireballsFired;
                        if (this.fireballsFired == 1) {
                            this.fireballCooldown = 60;
                            this.inferno.setFireActive(true);
                        } else if (this.fireballsFired <= 2) {
                            this.fireballCooldown = 4;
                        } else {
                            this.fireballCooldown = 100;
                            this.fireballsFired = 0;
                            this.inferno.setFireActive(false);
                        }

                        if (this.fireballsFired > 1) {
                            double h = Math.sqrt(Math.sqrt(d)) * 0.5;
                            if (!this.inferno.isSilent()) {
                                this.inferno.getWorld().syncWorldEvent((PlayerEntity)null, 1018, this.inferno.getBlockPos(), 0);
                            }

                            for(int i = 0; i < 1; ++i) {
                                Vec3d vec3d = new Vec3d(this.inferno.getRandom().nextTriangular(e, 1.297 * h), f, this.inferno.getRandom().nextTriangular(g, 1.297 * h));
                                this.inferno.addVelocity(this.inferno.getRotationVec(0).multiply(-0.8));
                                GiantFlameBallProjectile giantFlameBallProjectile = new GiantFlameBallProjectile(this.inferno.getWorld(), this.inferno, vec3d.normalize().multiply(2));
                                giantFlameBallProjectile.setPosition(this.inferno.getX(), this.inferno.getBodyY(0.4) , this.inferno.getZ());
                                this.inferno.getWorld().spawnEntity(giantFlameBallProjectile);
                            }
                        }
                    }

                    this.inferno.getLookControl().lookAt(livingEntity, 10.0F, 10.0F);
                } else if (this.targetNotVisibleTicks < 5) {
                    this.inferno.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.0);
                }

                super.tick();
            }
        }

        private double getFollowRange() {
            return this.inferno.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
        }
    }
}
