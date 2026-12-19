package com.zectt.smilingthing.client;

import com.zectt.smilingthing.SmilingThingMod;
import com.zectt.smilingthing.entity.SmilingThingEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SmilingThingRenderer extends MobRenderer<SmilingThingEntity, SmilingThingModel> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(SmilingThingMod.MODID, "textures/entity/smiling_thing.png");
    public SmilingThingRenderer(EntityRendererProvider.Context context) {
        super(context, new SmilingThingModel(context.bakeLayer(SmilingThingModel.LAYER)), 0.55F);
    }
    @Override public ResourceLocation getTextureLocation(SmilingThingEntity entity) { return TEXTURE; }
}
