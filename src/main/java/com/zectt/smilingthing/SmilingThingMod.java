package com.zectt.smilingthing;

import com.zectt.smilingthing.registry.ModEntities;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SmilingThingMod.MODID)
public class SmilingThingMod {
    public static final String MODID = "smilingthing";
    public SmilingThingMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITY_TYPES.register(bus);
        ModEntities.ITEMS.register(bus);
    }
}
