package net.atired.monsterbooklet.init;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.blocks.BoosterPadBlock;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class MBblockInit {
    public static final Block BOOSTER_PAD = register("booster_pad",BoosterPadBlock::new,(Block.Settings.copy(Blocks.STONE).luminance((state) -> {
        return 9;
    })));
    public static final Block BLACK_MOLD = register("black_mold",MyceliumBlock::new,(AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).strength(0.5F).sounds(BlockSoundGroup.GRAVEL)));
    public static final Block SHORT_MOLD = register("short_mold", ShortPlantBlock::new,(AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)));
    private static Block register(String path, Function<AbstractBlock.Settings, Block> factory, AbstractBlock.Settings settings) {
        Identifier identifier = MonsterBooklet.id(path);
        RegistryKey<Block> registryKey = RegistryKey.of(RegistryKeys.BLOCK, identifier);
        Block block = Blocks.register(registryKey, factory, settings);
        MBitemInit.registerItem(path,(b)->{return new BlockItem(block,b);},new Item.Settings());
        return block;
    }
    private static void registerBlockItems(String name, Block block, Item.Settings settings){
        Registry.register(Registries.ITEM, MonsterBooklet.id(name),new BlockItem(block,settings));
    }
    public static void init(){

    }
}
