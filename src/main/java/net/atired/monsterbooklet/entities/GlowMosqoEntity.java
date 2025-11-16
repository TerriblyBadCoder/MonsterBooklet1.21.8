package net.atired.monsterbooklet.entities;

import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.UUID;

public class GlowMosqoEntity extends PathAwareEntity implements Angerable {
    public GlowMosqoEntity(EntityType<? extends PathAwareEntity> entityType, World world) {
        super(entityType, world);
        this.moveControl = new MosqoMoveControl(this);
    }

    @Override
    protected double getGravity() {
        return 0.01d;
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void tickMovement() {
        if(getVelocity().y<0){
            setVelocity(getVelocity().multiply(1,0.6,1));
        }
        super.tickMovement();
    }

    public static DefaultAttributeContainer.Builder createMosqoAttributes() {
        return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH,12.0f).add(EntityAttributes.ATTACK_SPEED, 6.0).add(EntityAttributes.MOVEMENT_SPEED, 0.23000000417232513).add(EntityAttributes.FOLLOW_RANGE, 48.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(4, new FlyRandomlyGoal(this));
        this.goalSelector.add(2,new HomeInAtGoal(this));
        this.targetSelector.add(1, (new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[]{ZombifiedPiglinEntity.class}));
    }

    @Override
    public int getAngerTime() {
        return 0;
    }

    @Override
    public void setAngerTime(int angerTime) {

    }
    @Nullable
    @Override
    public UUID getAngryAt() {
        return null;
    }

    @Override
    public void setAngryAt(@Nullable UUID angryAt) {

    }

    @Override
    public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
        return false;
    }


    @Override
    public void chooseRandomAngerTime() {

    }
    static class MosqoMoveControl extends MoveControl {
        private final GlowMosqoEntity mosqo;
        private int collisionCheckCooldown;

        public MosqoMoveControl(GlowMosqoEntity mosqo) {
            super(mosqo);
            this.mosqo = mosqo;
        }

        public void tick() {

            MoveControl moveControl = this.mosqo.getMoveControl();
            this.mosqo.getLookControl().lookAt(new Vec3d(moveControl.getTargetX(),moveControl.getTargetY(),moveControl.getTargetZ()));
            this.mosqo.lookAt(EntityAnchorArgumentType.EntityAnchor.EYES,new Vec3d(moveControl.getTargetX(),moveControl.getTargetY(),moveControl.getTargetZ()));

            if (this.state == State.MOVE_TO) {
                if (this.collisionCheckCooldown-- <= 0) {
                    this.collisionCheckCooldown += this.mosqo.getRandom().nextInt(5) + 2;
                    Vec3d vec3d = new Vec3d(this.targetX - this.mosqo.getX(), this.targetY - this.mosqo.getY(), this.targetZ - this.mosqo.getZ());
                    double d = vec3d.length();
                    vec3d = vec3d.normalize();
                    if (this.willCollide(vec3d, MathHelper.ceil(d))) {
                        this.mosqo.setVelocity(this.mosqo.getVelocity().multiply(0.6).add(vec3d.multiply(0.2)));
                    } else {
                        this.state = State.WAIT;
                    }
                }

            }
        }

        private boolean willCollide(Vec3d direction, int steps) {
            Box box = this.mosqo.getBoundingBox();

            for(int i = 1; i < steps; ++i) {
                box = box.offset(direction);
                if (!this.mosqo.getWorld().isSpaceEmpty(this.mosqo, box)) {
                    return false;
                }
            }

            return true;
        }
    }
    private static class FlyRandomlyGoal extends Goal {
        private final GlowMosqoEntity mosqo;

        @Override
        public boolean shouldContinue() {
            return false;
        }

        public FlyRandomlyGoal(GlowMosqoEntity mosqo) {
            this.mosqo = mosqo;
            this.setControls(EnumSet.of(Control.MOVE,Control.LOOK));
        }

        public boolean canStart() {
            MoveControl moveControl = this.mosqo.getMoveControl();
            if (!moveControl.isMoving()) {
                return true;
            } else {
                double d = moveControl.getTargetX() - this.mosqo.getX();
                double e = moveControl.getTargetY() - this.mosqo.getY();
                double f = moveControl.getTargetZ() - this.mosqo.getZ();
                double g = d * d + e * e + f * f;
                return g < 1.0 || g > 3600.0;
            }
        }



        public void start() {
            Random random = this.mosqo.getRandom();
            double d = this.mosqo.getX() + (double) ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
            double e = this.mosqo.getY() + (double) ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
            double f = this.mosqo.getZ() + (double) ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
            this.mosqo.getMoveControl().moveTo(d, e, f, 0.7);
        }

        @Override
        public void tick() {
            MoveControl moveControl = this.mosqo.getMoveControl();
            this.mosqo.getLookControl().lookAt(new Vec3d(moveControl.getTargetX(),moveControl.getTargetY(),moveControl.getTargetZ()));
            this.mosqo.lookAt(EntityAnchorArgumentType.EntityAnchor.EYES,new Vec3d(moveControl.getTargetX(),moveControl.getTargetY(),moveControl.getTargetZ()));
            super.tick();
        }
    }
    private static class HomeInAtGoal extends Goal {
        private final GlowMosqoEntity mosqo;
        private int homeCD = 0;
        public HomeInAtGoal(GlowMosqoEntity mosqo) {
            this.mosqo = mosqo;
            this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
        }

        public boolean canStart() {
            LivingEntity livingEntity = this.mosqo.getTarget();
            return livingEntity != null && livingEntity.isAlive() && this.mosqo.canTarget(livingEntity);
        }

        public void start() {

        }

        public void stop() {

        }

        public boolean shouldRunEveryTick() {
            return true;
        }

        public void tick() {
            LivingEntity livingEntity = this.mosqo.getTarget();
            if(homeCD>0){
                this.homeCD-=1;
                return;
            }
            if (livingEntity != null && this.mosqo.getVisibilityCache().canSee(livingEntity) ) {
                if(this.mosqo.distanceTo(livingEntity)<2){
                    this.mosqo.tryAttack(getServerWorld(livingEntity),livingEntity);
                    this.homeCD = 120;
                    this.mosqo.setVelocity(livingEntity.getPos().add(0,livingEntity.getHeight()/2,0).subtract(this.mosqo.getPos()).normalize().multiply(-2));
                }
                this.mosqo.getLookControl().lookAt(livingEntity, 10.0F, 50.0F);
                this.mosqo.getMoveControl().moveTo(livingEntity.getX(),livingEntity.getBodyY(0.5f),livingEntity.getZ(),8.0f);
            }

        }
    }
}
