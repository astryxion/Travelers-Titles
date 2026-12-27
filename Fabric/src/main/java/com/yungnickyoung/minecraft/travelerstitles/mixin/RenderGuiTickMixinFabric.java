package com.yungnickyoung.minecraft.travelerstitles.mixin;

import com.yungnickyoung.minecraft.travelerstitles.TravelersTitlesClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class RenderGuiTickMixinFabric {
    @Inject(method = "extractRenderState", at = @At(value = "TAIL"))
    private void travelerstitles_onRenderHud(GuiGraphicsExtractor guiGraphics, CallbackInfo ci) {
        TravelersTitlesClient.TITLE_MANAGER.renderTitles(
            guiGraphics,
            Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false)
        );
    }
}
