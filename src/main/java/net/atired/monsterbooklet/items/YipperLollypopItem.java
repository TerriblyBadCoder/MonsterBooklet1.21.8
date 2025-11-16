package net.atired.monsterbooklet.items;

import net.atired.monsterbooklet.init.MBitemInit;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class YipperLollypopItem extends Item implements LickableItem {
    public YipperLollypopItem(Settings settings) {
        super(settings);
    }


    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        FoodComponent foodComponent = (FoodComponent)stack.get(DataComponentTypes.FOOD);
        super.finishUsing(stack,world,user);
        if(!user.isInCreativeMode())
            stack.increment(1);
        stack.damage(1, Items.STICK,user, EquipmentSlot.MAINHAND);
        if(stack.isEmpty()){
            stack = new ItemStack(Items.STICK);
        }
        return stack;
    }

    

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.DRINK;
    }
}
