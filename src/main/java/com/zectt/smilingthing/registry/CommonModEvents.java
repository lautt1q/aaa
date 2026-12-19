package com.zectt.smilingthing.registry;

import com.zectt.smilingthing.SmilingThingMod;
import com.zectt.smilingthing.entity.SmilingThingEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SmilingThingMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonModEvents {
    @SubscribeEvent public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SMILING_THING.get(), SmilingThingEntity.createAttributes().build());
    }
}
