package net.atired.monsterbooklet.init;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.entities.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public class MBentityTypeInit {
    public static final EntityType<YipperEntity> YIPPER = EntityType.Builder.create(YipperEntity::new, SpawnGroup.MONSTER).dimensions(EntityType.CREEPER.getWidth()+0.3f, EntityType.CREEPER.getHeight()-0.3f).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("yipper")));
    public static final EntityType<BlackMoldEntity> BLACK_MOLD = EntityType.Builder.create(BlackMoldEntity::new, SpawnGroup.MONSTER).dimensions(EntityType.CREEPER.getWidth()+0.1f, EntityType.CREEPER.getHeight()-0.9f).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("black_mold")));

    public static final EntityType<FiendEntity> FIEND = EntityType.Builder.create(FiendEntity::new, SpawnGroup.MONSTER).dimensions(0.7f, 1.3f).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("fiend")));
    public static final EntityType<SnipperEntity> SNIPPER = EntityType.Builder.create(SnipperEntity::new, SpawnGroup.MONSTER).dimensions(EntityType.CREEPER.getWidth()+0.1f, EntityType.CREEPER.getHeight()).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("snipper")));

    public static final EntityType<InfernoEntity> INFERNO = EntityType.Builder.create(InfernoEntity::new, SpawnGroup.MONSTER).dimensions(EntityType.BLAZE.getWidth(), EntityType.BLAZE.getHeight()-0.2f).eyeHeight(1.2f).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("inferno")));

    public static final EntityType<GlowMosqoEntity> MOSQO = EntityType.Builder.create(GlowMosqoEntity::new, SpawnGroup.MONSTER).dimensions(0.5f, 0.5f).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("glow_mosqo")));
    public static final EntityType<GiantFlameBallProjectile> FLAMEBALL = EntityType.Builder.<GiantFlameBallProjectile>create(GiantFlameBallProjectile::new, SpawnGroup.MISC).dimensions(1.7f, 1.7f).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("flameball")));
    public static final EntityType<FiendThrownBlockEntity> FIEND_BLOCK = EntityType.Builder.<FiendThrownBlockEntity>create(FiendThrownBlockEntity::new, SpawnGroup.MISC).dimensions(1f, 1f).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("fiend_block")));
    public static final EntityType<BucketHeadEntity> BUCKETHEAD = EntityType.Builder.create(BucketHeadEntity::new, SpawnGroup.MONSTER).dimensions(EntityType.ZOMBIE.getWidth(), EntityType.ZOMBIE.getHeight()).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, MonsterBooklet.id("buckethead")));
    public static void init(){
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("buckethead"), BUCKETHEAD);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("fiend"), FIEND);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("yipper"), YIPPER);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("black_mold"), BLACK_MOLD);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("snipper"), SNIPPER);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("inferno"), INFERNO);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("glow_mosqo"), MOSQO);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("flameball"), FLAMEBALL);
        Registry.register(Registries.ENTITY_TYPE, MonsterBooklet.id("fiend_block"), FIEND_BLOCK);
        FabricDefaultAttributeRegistry.register(BUCKETHEAD, BucketHeadEntity.createZombieAttributes());
        FabricDefaultAttributeRegistry.register(FIEND, FiendEntity.createHostileAttributes());
        FabricDefaultAttributeRegistry.register(YIPPER, YipperEntity.createYipperAttributes());
        FabricDefaultAttributeRegistry.register(BLACK_MOLD, BlackMoldEntity.createMoldAttributes());
        FabricDefaultAttributeRegistry.register(SNIPPER, YipperEntity.createYipperAttributes());
        FabricDefaultAttributeRegistry.register(MOSQO, GlowMosqoEntity.createMosqoAttributes());
        FabricDefaultAttributeRegistry.register(INFERNO, InfernoEntity.createInfernoAttributes());
    }
}
