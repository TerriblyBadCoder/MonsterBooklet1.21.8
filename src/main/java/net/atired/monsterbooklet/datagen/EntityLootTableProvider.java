package net.atired.monsterbooklet.datagen;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.init.MBblockInit;
import net.atired.monsterbooklet.init.MBitemInit;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class EntityLootTableProvider extends SimpleFabricLootTableProvider {



    public static final RegistryKey<LootTable> TEST_CHEST = RegistryKey.of(RegistryKeys.LOOT_TABLE, MonsterBooklet.id("entities/yipper"));
    public static final RegistryKey<LootTable> TEST_CHEST2 = RegistryKey.of(RegistryKeys.LOOT_TABLE, MonsterBooklet.id("entities/fiend"));
    public static final RegistryKey<LootTable> TEST_CHEST3 = RegistryKey.of(RegistryKeys.LOOT_TABLE, MonsterBooklet.id("entities/inferno"));
    public static final RegistryKey<LootTable> TEST_CHEST4 = RegistryKey.of(RegistryKeys.LOOT_TABLE, MonsterBooklet.id("entities/buckethead"));
    public static final RegistryKey<LootTable> TEST_CHEST5 = RegistryKey.of(RegistryKeys.LOOT_TABLE, MonsterBooklet.id("entities/snipper"));


    public EntityLootTableProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(output, registryLookup, LootContextTypes.ENTITY);
    }

    @Override
    public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
        lootTableBiConsumer.accept(TEST_CHEST, LootTable.builder()
                .pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(2.0F))
                        .with(ItemEntry.builder(Items.SUGAR).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,2)))
                                )
                        .with(ItemEntry.builder(MBitemInit.AROMATIC_POWDER).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,3)))
                        ))
        );
        lootTableBiConsumer.accept(TEST_CHEST2, LootTable.builder()
                .pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.RAW_COPPER).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,4))))
                        .with(ItemEntry.builder(Items.RAW_IRON).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,3))))
                        .with(ItemEntry.builder(Items.RAW_GOLD).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,2)))))

        );
        lootTableBiConsumer.accept(TEST_CHEST3, LootTable.builder()
                .pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.MAGMA_BLOCK).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,2)))
                        ).rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(MBitemInit.SMOULDERING_POWDER).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.3f,1.3f)))
                        ))
        );
        lootTableBiConsumer.accept(TEST_CHEST4, LootTable.builder()
                .pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.ROTTEN_FLESH).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,3)))
                        ).with(ItemEntry.builder(Items.BUCKET)))
        );
        lootTableBiConsumer.accept(TEST_CHEST5, LootTable.builder()
                .pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.SNOWBALL).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(0.5f,3)))
                        ))
        );
    }
}
