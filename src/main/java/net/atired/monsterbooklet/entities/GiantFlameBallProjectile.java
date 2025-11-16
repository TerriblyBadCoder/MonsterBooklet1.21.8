package net.atired.monsterbooklet.entities;

import net.atired.monsterbooklet.init.MBentityTypeInit;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ProjectileDeflection;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class GiantFlameBallProjectile extends ProjectileEntity {
    private Vec3d[] trailPositions = new Vec3d[64];
    private int trailPointer = -1;
    private Vec3d lastPos;
    public GiantFlameBallProjectile(EntityType<? extends ProjectileEntity> entityType, World world) {
        super(MBentityTypeInit.FLAMEBALL, world);
        this.noClip = false;
        setRenderDistanceMultiplier(10);
        this.lastPos = new Vec3d(0,0,0);
    }
    public GiantFlameBallProjectile(World world, LivingEntity owner, Vec3d velocity) {
        super(MBentityTypeInit.FLAMEBALL, world);
        this.setOwner(owner);
        this.setVelocity(velocity);
        this.setVelocityClient(getVelocity().x,getVelocity().y,getVelocity().z);
        this.noClip = false;
        setRenderDistanceMultiplier(10);
        this.lastPos = new Vec3d(0,0,0);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        if(hitResult.getType() == HitResult.Type.ENTITY)
        {
            System.out.println("yippee");
        }
        super.onCollision(hitResult);
    }

    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {
        Vec3i dir = blockHitResult.getSide().getVector();
        Vec3d vel = getVelocity();
        if(dir.getY()!=0){
            vel=vel.multiply(1,-1,1);
            vel.add(0,0.4,0);
        }
        if(dir.getX()!=0){
            vel=vel.multiply(-1,1,1);
        }
        if(dir.getZ()!=0){
            vel= vel.multiply(1,1,-1);
        }
        setVelocity(vel);
        super.onBlockHit(blockHitResult);
    }

    @Override
    protected void onBlockCollision(BlockState state) {
        super.onBlockCollision(state);
    }

    public Vec3d getTrailPosition(int pointer, float partialTick) {
        if (this.isRemoved()) {
            partialTick = 1.0F;
        }
        int i = this.trailPointer - pointer & 63;
        int j = this.trailPointer - pointer - 1 & 63;
        Vec3d d0 = this.trailPositions[j];
        Vec3d d1 = this.trailPositions[i].subtract(d0);
        return d0.add(d1.multiply(partialTick));
    }
    public boolean hasTrail() {
        return trailPointer != -1;
    }
    @Override
    public void tick() {

        Vec3d vel = getVelocity();
        setVelocity(vel.multiply(0.94));
        addVelocity(0,-0.12,0);
        this.setPosition(this.getX()+vel.getX(),this.getY()+vel.getY(),this.getZ()+vel.getZ());
        if(this.getWorld().isClient){
            for(int i = 0; i < 3; ++i) {
                this.getWorld().addParticleClient(ParticleTypes.LARGE_SMOKE, this.getParticleX(0.5), this.getRandomBodyY(), this.getParticleZ(0.5), -vel.x,  -vel.y,  -vel.z);
            }
            this.lastPos = this.getPos();
            Vec3d trailAt = this.getPos().add(0, this.getHeight() / 2F, 0);
            if (trailPointer == -1) {
                Vec3d backAt = trailAt;
                for (int i = 0; i < trailPositions.length; i++) {
                    trailPositions[i] = backAt;
                }
            }
            if (++this.trailPointer == this.trailPositions.length) {
                this.trailPointer = 0;
            }
            this.trailPositions[this.trailPointer] = trailAt;
        }
        Vec3d vec3d3 = this.getPos();
        Vec3d vec3d2;
        vec3d2 = vec3d3.add(this.getVelocity());
        HitResult hitResult = this.getWorld().raycast(new RaycastContext(vec3d3, vec3d2, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
        if (((HitResult)hitResult).getType() != HitResult.Type.MISS) {
            vec3d2 = ((HitResult)hitResult).getPos();
        }
        while(!this.isRemoved()) {
            EntityHitResult entityHitResult = this.getEntityCollision(vec3d3, vec3d2.add(this.getVelocity()));
            if (entityHitResult != null) {
                hitResult = entityHitResult;
            }

            if (hitResult != null && ((HitResult)hitResult).getType() == HitResult.Type.ENTITY) {
                Entity entity = ((EntityHitResult)hitResult).getEntity();
                Entity entity2 = this.getOwner();
                if (entity instanceof PlayerEntity && entity2 instanceof PlayerEntity && !((PlayerEntity)entity2).shouldDamagePlayer((PlayerEntity)entity)) {
                    hitResult = null;
                    entityHitResult = null;
                }
                else{
                    onCollision(hitResult);
                }
            }

            if (hitResult != null && !this.noClip) {
                ProjectileDeflection projectileDeflection = this.hitOrDeflect((HitResult)hitResult);
                this.velocityDirty = true;
                if (projectileDeflection != ProjectileDeflection.NONE) {
                    break;
                }
            }

            if (entityHitResult == null ) {
                break;
            }
            break;

        }
        if(this.getVelocity().length()<0.2 && !getWorld().isClient){

            getWorld().createExplosion(this,getX(),getBodyY(0.5),getZ(),1, World.ExplosionSourceType.MOB);
            this.discard();
        }

        super.tick();
    }
    @Nullable
    protected EntityHitResult getEntityCollision(Vec3d currentPosition, Vec3d nextPosition) {
        return ProjectileUtil.getEntityCollision(this.getWorld(), this, currentPosition, nextPosition, this.getBoundingBox().stretch(this.getVelocity()).expand(3.0), this::canHit,1);
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        if(getWorld() instanceof ServerWorld serverWorld)
            entityHitResult.getEntity().damage((ServerWorld)getWorld(),getDamageSources().onFire(),8);
        entityHitResult.getEntity().setFireTicks(30);
        entityHitResult.getEntity().setVelocity(getVelocity().multiply(1,0.3,1).add(0,0.4,0));

        super.onEntityHit(entityHitResult);
    }

    @Override
    public boolean shouldRender(double distance) {
        return super.shouldRender(distance);
    }

    @Override
    public boolean shouldRender(double cameraX, double cameraY, double cameraZ) {
        return true;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {

    }
}
