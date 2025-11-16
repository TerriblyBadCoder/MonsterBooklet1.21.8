package net.atired.monsterbooklet.init;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.items.SteelHatchetItem;
import net.atired.monsterbooklet.items.YipperLollypopItem;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.*;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.*;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Rarity;

import java.util.function.Function;

public class MBitemInit {
    public static final FoodComponent POP = (new FoodComponent.Builder()).nutrition(2).saturationModifier(0.5F).alwaysEdible().build();
    public static final ConsumableComponent POP_CONSUME = ConsumableComponent.builder().sound(SoundEvents.ITEM_HONEY_BOTTLE_DRINK).consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(MBstatusEffects.SUSTAINING_EFFECT,200,0),1.0f)).build();
    public static final Item YIPPER_SPAWN_EGG = registerItem("yipper_spawn_egg",(a)->{return new SpawnEggItem(MBentityTypeInit.YIPPER,a);}, new Item.Settings());
    public static final Item GLOW_MOSQO_SPAWN_EGG = registerItem("glow_mosqo_spawn_egg",(a)->{return new SpawnEggItem(MBentityTypeInit.MOSQO,a);}, new Item.Settings());
    public static final Item SNIPPER_SPAWN_EGG = registerItem("snipper_spawn_egg",(a)->{return new SpawnEggItem(MBentityTypeInit.SNIPPER,a);}, new Item.Settings());
    public static final Item FIEND_SPAWN_EGG = registerItem("fiend_spawn_egg",(a)->{return new SpawnEggItem(MBentityTypeInit.FIEND,a);}, new Item.Settings());
    public static final Item INFERNO_SPAWN_EGG = registerItem("inferno_spawn_egg",(a)->{return new SpawnEggItem(MBentityTypeInit.INFERNO,a);}, new Item.Settings());
    public static final Item BUCKETHEAD_SPAWN_EGG = registerItem("buckethead_spawn_egg",(a)->{return new SpawnEggItem(MBentityTypeInit.BUCKETHEAD,a);}, new Item.Settings());

    public static final Item BLACK_MOLD_SPAWN_EGG = registerItem("black_mold_spawn_egg",(a)->{return new SpawnEggItem(MBentityTypeInit.BLACK_MOLD,a);}, new Item.Settings());
    public static final Item YIPPER_LOLLYPOP = registerItem("yipper_lollypop",YipperLollypopItem::new,new Item.Settings().food(POP,POP_CONSUME).maxCount(1).maxDamage(3));
    public static final Item AROMATIC_POWDER = registerItem("aromatic_powder",Item::new, new Item.Settings());
    public static final Item SMOULDERING_POWDER = registerItem("smouldering_powder",Item::new, new Item.Settings());
    public static final Item STEEL_HATCHET = registerItem("steel_hatchet",SteelHatchetItem::new,new Item.Settings().maxDamage(1024));
    public static Item registerItem(String name, Item item) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, MonsterBooklet.id(name));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }
    public static Item registerItem(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, MonsterBooklet.id(name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }

    public static void init(){
    }
}
