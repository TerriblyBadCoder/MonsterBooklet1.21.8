package net.atired.monsterbooklet.blocks;

import com.mojang.serialization.MapCodec;
import net.atired.monsterbooklet.init.MBblockInit;
import net.atired.monsterbooklet.networking.payload.VelSyncPayload;
import net.atired.monsterbooklet.particles.types.AngledParticleEffect;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.block.WireOrientation;
import org.jetbrains.annotations.Nullable;

public class BoosterPadBlock extends FacingBlock {
    public static final MapCodec<BoosterPadBlock> CODEC = createCodec(BoosterPadBlock::new);
    public static final BooleanProperty TRIGGERED;
    public BoosterPadBlock(Settings settings) {
        super(settings);
        this.setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with(FACING, Direction.NORTH).with(TRIGGERED,false)));
    }

    @Override
    protected MapCodec<? extends BoosterPadBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
        if (world.isReceivingRedstonePower(pos)) {
            if(state.get(TRIGGERED)){
                return;
            } else if (!world.getBlockTickScheduler().isQueued(pos, MBblockInit.BOOSTER_PAD)) {
                world.setBlockState(pos,state.with(TRIGGERED,true),2);
                world.scheduleBlockTick(pos, MBblockInit.BOOSTER_PAD,25);
            }
            if(world instanceof ServerWorld serverWorld){
                Vec3d pos2 = pos.toCenterPos();
                Vec3d dir = new Vec3d(state.get(FACING).getUnitVector());
                pos2 = pos2.add(dir.multiply(0.6));
                serverWorld.spawnParticles(new AngledParticleEffect(state.get(FACING).getUnitVector(),0),pos2.getX(),pos2.getY(),pos2.getZ(),1,0,0,0,0);
                serverWorld.spawnParticles(new AngledParticleEffect(state.get(FACING).getUnitVector(),-0.4f),pos2.getX(),pos2.getY(),pos2.getZ(),1,0,0,0,0);
                pos2 = pos2.add(dir.multiply(0.2));
                serverWorld.spawnParticles(new AngledParticleEffect(state.get(FACING).getUnitVector(),0.2f),pos2.getX(),pos2.getY(),pos2.getZ(),1,0,0,0,0);
                for(Entity livingEntity : serverWorld.getEntitiesByClass(Entity.class,new Box(pos).offset(state.get(FACING).getUnitVector().mul(2)).expand(0.9),Entity::isAlive)){

                    livingEntity.setVelocity(livingEntity.getVelocity().multiply(0.8));
                    livingEntity.addVelocity(dir.multiply(0.8));
                    if(livingEntity instanceof ServerPlayerEntity player){
                        ServerPlayNetworking.send(player,new VelSyncPayload(player.getId(),dir.multiply(0.8).getX(),dir.multiply(0.8).getY(),dir.multiply(0.8).getZ()));
                    }
                }
            }
        }
        super.neighborUpdate(state, world, pos, sourceBlock, wireOrientation, notify);
    }



    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        super.scheduledTick(state, world, pos, random);
        world.setBlockState(pos,state.with(TRIGGERED,false),2);
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        Vec3d pos2 = pos.toCenterPos();
        Vec3d multed = new Vec3d(state.get(FACING).getUnitVector()).multiply(state.get(FACING).getDirection().offset()).add(1,1,1);
        multed = new Vec3d(Math.random()-0.5,Math.random()-0.5,Math.random()-0.5).multiply(multed);
        pos2 = pos2.add(new Vec3d(state.get(FACING).getUnitVector()).multiply(0.6)).add(multed);
        multed =new Vec3d(state.get(FACING).getUnitVector()).multiply(0.3);
        world.addParticleClient(ParticleTypes.LARGE_SMOKE,pos2.getX(),pos2.getY(),pos2.getZ(),multed.getX(),multed.getY(),multed.getZ());
        super.randomDisplayTick(state, world, pos, random);
    }

    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return (BlockState)state.with(FACING, rotation.rotate((Direction)state.get(FACING)));
    }

    protected BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation((Direction)state.get(FACING)));
    }
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING,TRIGGERED});
    }
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return (BlockState)this.getDefaultState().with(FACING, ctx.getPlayerLookDirection().getOpposite()).with(TRIGGERED,false);
    }
    static {
        TRIGGERED = Properties.TRIGGERED;
    }

}
