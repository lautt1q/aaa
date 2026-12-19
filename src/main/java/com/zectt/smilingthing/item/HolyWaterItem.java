package com.zectt.smilingthing.item;

import com.zectt.smilingthing.entity.SmilingThingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class HolyWaterItem extends Item {
    public HolyWaterItem(Properties properties) { super(properties); }
    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            Vec3 look = player.getLookAngle();
            AABB area = player.getBoundingBox().inflate(7.0D);
            for (SmilingThingEntity monster : level.getEntitiesOfClass(SmilingThingEntity.class, area, e -> e.distanceToSqr(player) < 49.0D)) {
                Vec3 toward = monster.position().subtract(player.position()).normalize();
                if (toward.dot(look) > 0.15D) {
                    monster.hurt(level.damageSources().playerAttack(player), 16.0F);
                    monster.push(toward.x * 1.9D, 0.7D, toward.z * 1.9D);
                    monster.setSecondsOnFire(3);
                }
            }
            player.getCooldowns().addCooldown(this, 80);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
