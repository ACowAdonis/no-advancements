package com.noadvancements.mixin;

import com.noadvancements.NoAdvancementsConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Optional: Hide the advancement GUI screen.
 * When opened, the screen is immediately closed.
 * This is purely cosmetic - prevents players from seeing the empty advancement UI.
 */
@Mixin(AdvancementsScreen.class)
public class HideAdvancementScreenMixin {

    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void hideScreen(CallbackInfo ci) {
        if (NoAdvancementsConfig.hideGui.get()) {
            Minecraft.getInstance().setScreen(null);
            ci.cancel();
        }
    }
}
