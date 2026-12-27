package com.yungnickyoung.minecraft.travelerstitles.module;

import com.yungnickyoung.minecraft.travelerstitles.TravelersTitlesClient;
import com.yungnickyoung.minecraft.travelerstitles.TravelersTitlesCommon;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;

public class RenderGuiNeoForge {
    public static void init(IEventBus eventBus) {
        eventBus.addListener(RenderGuiNeoForge::onRegisterHudLayers);
    }

    @SubscribeEvent
    public static void onRegisterHudLayers(RegisterHudLayersEvent event) {
        event.registerAboveAll(TravelersTitlesCommon.id("overlay"), RenderGuiNeoForge::render);
    }

    private static void render(GuiGraphicsExtractor guiGraphics) {
        TravelersTitlesClient.TITLE_MANAGER.renderTitles(
            guiGraphics,
            Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false)
        );
    }
}
