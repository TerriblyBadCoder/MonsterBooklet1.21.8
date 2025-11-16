package net.atired.monsterbooklet.entities;

import net.atired.monsterbooklet.init.MBentityTypeInit;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ProjectileDeflection;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class FiendThrownBlockEntity extends ThrownEntity {
    protected static final TrackedData<BlockState> STATE_TRACKED_DATA;
    public FiendThrownBlockEntity(EntityType<? extends ThrownEntity> entityType, World world) {
        super(MBentityTypeInit.FIEND_BLOCK, world);
    }
    public FiendThrownBlockEntity(World world, double x, double y, double z, LivingEntity owner) {
        super(MBentityTypeInit.FIEND_BLOCK, world);
        this.setPosition(x, y, z);
        this.lastRenderX = x;
        this.lastRenderY = y;
        this.lastRenderZ = z;
        this.setOwner(owner);
    }
    public void setBlockState(BlockState state){
        this.dataTracker.set(STATE_TRACKED_DATA,state);
    }
    public BlockState getBlockState(){
        return this.dataTracker.get(STATE_TRACKED_DATA);
    }

    protected boolean canHit(Entity entity) {
        return super.canHit(entity) && !entity.noClip;
    }



    @Override
    protected void onDeflected(@Nullable Entity deflector, boolean fromAttack) {
        setVelocity(getVelocity().multiply(2));
        super.onDeflected(deflector, fromAttack);
    }

    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {
        super.onBlockHit(blockHitResult);
        getWorld().playSound(this,getBlockPos(),getBlockState().getSoundGroup().getBreakSound(), SoundCategory.NEUTRAL,2,0.3f);
        if((this.getWorld() instanceof ServerWorld serverWorld)){
            serverWorld.spawnParticles( new BlockStateParticleEffect(ParticleTypes.BLOCK, this.getBlockState()),getX(),getBodyY(0.5),getZ(),8,0.4,0.4,0.4,0.3);
        }
        this.discard();
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        if(entityHitResult.getEntity()!=getOwner()){
            getWorld().playSound(this,getBlockPos(),getBlockState().getSoundGroup().getBreakSound(), SoundCategory.NEUTRAL,4,0.3f);
            entityHitResult.getEntity().addVelocity(this.getVelocity().getX()*4,this.getVelocity().getY()*4,this.getVelocity().getZ()*4);
            if((this.getWorld() instanceof ServerWorld serverWorld)){
                entityHitResult.getEntity().damage((ServerWorld)getWorld(),this.getDamageSources().fallingAnvil(getOwner()), (float) (getVelocity().length()+3)*2+getBlockState().getHardness(getWorld(), BlockPos.ORIGIN));

                serverWorld.spawnParticles( new BlockStateParticleEffect(ParticleTypes.BLOCK, this.getBlockState()),getX(),getBodyY(0.5),getZ(),8,0.4,0.4,0.4,0.3);
            }
            this.discard();
        }
        super.onEntityHit(entityHitResult);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(STATE_TRACKED_DATA, Blocks.STONE.getDefaultState());
    }
    static {
        STATE_TRACKED_DATA = DataTracker.registerData(FiendThrownBlockEntity.class, TrackedDataHandlerRegistry.BLOCK_STATE);
    }
}
