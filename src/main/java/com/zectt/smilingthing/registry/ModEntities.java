package com.zectt.smilingthing.registry;

import com.zectt.smilingthing.SmilingThingMod;
import com.zectt.smilingthing.entity.SmilingThingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SmilingThingMod.MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SmilingThingMod.MODID);

    public static final RegistryObject<EntityType<SmilingThingEntity>> SMILING_THING = ENTITY_TYPES.register("smiling_thing",
            () -> EntityType.Builder.of(SmilingThingEntity::new, MobCategory.MONSTER)
                    .sized(0.95F, 2.85F).clientTrackingRange(10).updateInterval(2).build("smilingthing:smiling_thing"));

    public static final RegistryObject<Item> SMILING_THING_SPAWN_EGG = ITEMS.register("smiling_thing_spawn_egg",
            () -> new ForgeSpawnEggItem(SMILING_THING, 0x171313, 0xD8D0CC, new Item.Properties()));
}
