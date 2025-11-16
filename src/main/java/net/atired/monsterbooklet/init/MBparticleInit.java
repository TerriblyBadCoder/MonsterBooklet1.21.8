package net.atired.monsterbooklet.init;

import com.mojang.serialization.MapCodec;
import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.particles.types.AngledParticleEffect;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class MBparticleInit {
    public static final SimpleParticleType YIPPER_PARTICLE = FabricParticleTypes.simple();

    public static final SimpleParticleType MOLD_PARTICLE = FabricParticleTypes.simple();

    public static final SimpleParticleType MOLDSPLAT_PARTICLE = FabricParticleTypes.simple();

    public static final SimpleParticleType MOLDSMALL_PARTICLE = FabricParticleTypes.simple();
    public static final SimpleParticleType CLEAVER_PARTICLE = FabricParticleTypes.simple();
    public static final SimpleParticleType SNIPPER_PARTICLE = FabricParticleTypes.simple();
    public static final ParticleType<AngledParticleEffect> STEAMED_PARTICLE =new ParticleType<>(true) {
        @Override
        public MapCodec<AngledParticleEffect> getCodec() {
            return AngledParticleEffect.CODEC;
        }

        @Override
        public PacketCodec<? super RegistryByteBuf, AngledParticleEffect> getPacketCodec() {
            return AngledParticleEffect.PACKET_CODEC;
        }
    };
    public static void  registerParticles() {
        Registry.register(Registries.PARTICLE_TYPE, MonsterBooklet.id("mold"), MOLD_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, MonsterBooklet.id("mold_small"), MOLDSMALL_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, MonsterBooklet.id("moldsplat"), MOLDSPLAT_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, MonsterBooklet.id("yipper_particle"), YIPPER_PARTICLE);

        Registry.register(Registries.PARTICLE_TYPE, MonsterBooklet.id("cleaver_particle"), CLEAVER_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, MonsterBooklet.id("snipper_particle"), SNIPPER_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, MonsterBooklet.id("steamed"), STEAMED_PARTICLE);
    }
}
