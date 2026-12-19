package com.zectt.smilingthing.client;

import com.zectt.smilingthing.SmilingThingMod;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SmilingThingMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class DeathScreenOverlay {
    private DeathScreenOverlay() {}

    @SubscribeEvent
    public static void onOverlay(RenderGuiOverlayEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || !mc.player.isDeadOrDying() || mc.level == null) return;
        int w = event.getWindow().getGuiScaledWidth();
        int h = event.getWindow().getGuiScaledHeight();
        int pulse = (int)(Math.sin(mc.player.deathTime * 0.55D) * 22.0D + 36.0D);
        event.getGuiGraphics().fill(0, 0, w, h, 0xE9000000);
        event.getGuiGraphics().fill(0, h / 2 - 34, w, h / 2 + 35, (pulse << 24) | 0x240000);
        event.getGuiGraphics().drawCenteredString(mc.font, Component.literal("THE SMILING THING FOUND YOU"), w / 2, h / 2 - 20, 0xFFE6E0DC);
        event.getGuiGraphics().drawCenteredString(mc.font, Component.literal("DON'T LOOK BEHIND YOU"), w / 2, h / 2 + 1, 0xFF9E2525);
        event.getGuiGraphics().drawCenteredString(mc.font, Component.literal("SIGNAL LOST //  NO ONE IS COMING"), w / 2, h / 2 + 22, 0xFF77716D);
    }
}
