package com.zectt.smilingthing.item;

import com.zectt.smilingthing.entity.SmilingThingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class RosaryItem extends Item {
    public RosaryItem(Properties properties) { super(properties); }
    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            for (SmilingThingEntity monster : level.getEntitiesOfClass(SmilingThingEntity.class, player.getBoundingBox().inflate(9.0D))) {
                monster.setTarget(null);
                monster.getNavigation().stop();
                monster.knockback(1.6D, player.getX() - monster.getX(), player.getZ() - monster.getZ());
                monster.getPersistentData().putInt("RosaryStun", 100);
            }
            player.getCooldowns().addCooldown(this, 240);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
