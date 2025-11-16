package net.atired.monsterbooklet.datagen;

import net.atired.monsterbooklet.entities.BlackMoldEntity;
import net.atired.monsterbooklet.entities.FiendEntity;
import net.atired.monsterbooklet.init.MBentityTypeInit;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

public class MBEntityGen {
    public static void addSpawns(){
        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.VILLAGE_DESERT_HAS_STRUCTURE), SpawnGroup.MONSTER, MBentityTypeInit.YIPPER,20,1,1);
        SpawnRestriction.register(MBentityTypeInit.YIPPER, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.SPAWNS_SNOW_FOXES), SpawnGroup.MONSTER, MBentityTypeInit.SNIPPER,20,1,1);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(BiomeKeys.GROVE), SpawnGroup.MONSTER, MBentityTypeInit.SNIPPER,10,1,1);
        SpawnRestriction.register(MBentityTypeInit.SNIPPER, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld().and(BiomeSelectors.tag(BiomeTags.WITHOUT_PATROL_SPAWNS).negate()), SpawnGroup.MONSTER, MBentityTypeInit.BUCKETHEAD,10,1,1);
        SpawnRestriction.register(MBentityTypeInit.BUCKETHEAD, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(BiomeKeys.LUSH_CAVES), SpawnGroup.MONSTER, MBentityTypeInit.MOSQO,15,4,5);
        SpawnRestriction.register(MBentityTypeInit.MOSQO, SpawnLocationTypes.UNRESTRICTED, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, MobEntity::canMobSpawn);

        SpawnRestriction.register(MBentityTypeInit.INFERNO, SpawnLocationTypes.UNRESTRICTED, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnIgnoreLightLevel);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), SpawnGroup.MONSTER, MBentityTypeInit.FIEND,30,1,1);
        SpawnRestriction.register(MBentityTypeInit.FIEND, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING, FiendEntity::canFiendSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(BiomeKeys.MUSHROOM_FIELDS), SpawnGroup.CREATURE, MBentityTypeInit.BLACK_MOLD,10,2,4);
        SpawnRestriction.register(MBentityTypeInit.BLACK_MOLD, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING, BlackMoldEntity::canMobSpawn);

    }
}
