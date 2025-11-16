package net.atired.monsterbooklet;

import net.atired.monsterbooklet.datagen.MBEntityGen;
import net.atired.monsterbooklet.init.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.item.ItemGroups;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class MonsterBooklet implements ModInitializer {
    public static final String MODID = "monsterbooklet";
    @Override
    public void onInitialize() {
        MBitemInit.init();
        MBblockInit.init();
        MBentityTypeInit.init();
        MBparticleInit.registerParticles();
        MBEntityGen.addSpawns();
        MBstatusEffects.init();
        MBpotionInit.init();
        initPots();
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(MBitemInit.STEEL_HATCHET);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(MBitemInit.YIPPER_LOLLYPOP);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(itemGroup -> {
            itemGroup.add(MBitemInit.YIPPER_SPAWN_EGG);
            itemGroup.add(MBitemInit.SNIPPER_SPAWN_EGG);
            itemGroup.add(MBitemInit.BUCKETHEAD_SPAWN_EGG);
            itemGroup.add(MBitemInit.INFERNO_SPAWN_EGG);
            itemGroup.add(MBitemInit.FIEND_SPAWN_EGG);
            itemGroup.add(MBitemInit.GLOW_MOSQO_SPAWN_EGG);
        });
    }
    public static void initPots(){
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.STRONG_POISON,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.BRAZIER_POTION)
            );
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.LONG_POISON,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.LONG_BRAZIER_POTION)
            );
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.POISON,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.BRAZIER_POTION)
            );
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.STRONG_LEAPING,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.STRONG_ACCELERANT_POTION)
            );
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.LONG_LEAPING,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.LONG_ACCELERANT_POTION)
            );
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.LEAPING,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.ACCELERANT_POTION)
            );
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.STRONG_SWIFTNESS,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.STRONG_ACCELERANT_POTION)
            );
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {builder.registerPotionRecipe(Potions.LONG_SWIFTNESS, MBitemInit.SMOULDERING_POWDER, Registries.POTION.getEntry(MBpotionInit.LONG_ACCELERANT_POTION));
        });
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    // Input potion.
                    Potions.SWIFTNESS,
                    // Ingredient
                    MBitemInit.SMOULDERING_POWDER,
                    // Output potion.
                    Registries.POTION.getEntry(MBpotionInit.ACCELERANT_POTION)
            );
        });

    }
    public static Identifier id(String path){
        return Identifier.of(MODID,path);
    }
}
