package com.yungnickyoung.minecraft.travelerstitles.mixin;

import com.yungnickyoung.minecraft.travelerstitles.TravelersTitlesClient;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class LocalPlayerTickMixin {
    @Inject(method = "tick", at = @At(value = "TAIL"))
    private void onPostPlayerTick(CallbackInfo ci) {
        TravelersTitlesClient.TITLE_MANAGER.playerTick((LocalPlayer) (Object) this);
    }
}
