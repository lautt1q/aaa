package com.zectt.smilingthing.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SmilingThingEntity extends Monster {
    private int ambientCooldown = 260;
    private int stareTicks = 0;

    public SmilingThingEntity(EntityType<? extends Monster> type, Level level) { super(type, level); this.xpReward = 18; }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 52.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.255D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.FOLLOW_RANGE, 34.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75D);
    }

    @Override protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.12D, true));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.72D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 18.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override public void tick() {
        super.tick();
        if (!level().isClientSide) {
            if (ambientCooldown-- <= 0) {
                Player player = level().getNearestPlayer(this, 20.0D);
                if (player != null) {
                    playWorldSound("minecraft:ambient.cave", 0.65F, 0.65F + random.nextFloat() * 0.18F);
                    if (random.nextFloat() < 0.34F) playWorldSound("minecraft:entity.enderman.scream", 0.55F, 0.65F);
                    else if (random.nextFloat() < 0.16F) playWorldSound("minecraft:music_disc.11", 0.42F, 0.8F);
                }
                ambientCooldown = 360 + random.nextInt(420);
            }
            Player watched = level().getNearestPlayer(this, 12.0D);
            if (watched != null && this.getTarget() == null && random.nextInt(80) == 0) {
                this.getLookControl().setLookAt(watched, 30.0F, 30.0F);
                stareTicks = 50;
            }
            if (stareTicks > 0) stareTicks--;
        }
    }

    private void playWorldSound(String id, float volume, float pitch) {
        SoundEvent sound = BuiltInRegistries.SOUND_EVENT.get(new ResourceLocation(id));
        if (sound != null) level().playSound(null, blockPosition(), sound, SoundSource.HOSTILE, volume, pitch);
    }

    @Override public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        if (!level().isClientSide && random.nextFloat() < 0.45F)
            playWorldSound("minecraft:entity.ghast.scream", 0.9F, 0.72F);
        return super.doHurtTarget(target);
    }

}
