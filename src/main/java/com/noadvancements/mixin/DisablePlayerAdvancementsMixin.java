package com.noadvancements.mixin;

import com.noadvancements.NoAdvancementsConfig;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.server.PlayerAdvancements;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Phase 3: Disable per-player advancement tracking.
 * When advancement loading is prevented, there is nothing to save.
 * Also provides null-safety for mods that try to grant non-existent advancements.
 */
@Mixin(PlayerAdvancements.class)
public class DisablePlayerAdvancementsMixin {

    @Inject(method = "save", at = @At("HEAD"), cancellable = true)
    private void skipSave(CallbackInfo ci) {
        if (NoAdvancementsConfig.preventLoading.get()) {
            ci.cancel();
        }
    }

    /**
     * Skip loading player advancement progress from disk.
     * With no advancements loaded, there's nothing meaningful to read.
     * Saves disk I/O on player join.
     */
    @Inject(method = "load", at = @At("HEAD"), cancellable = true)
    private void skipLoad(CallbackInfo ci) {
        if (NoAdvancementsConfig.preventLoading.get()) {
            ci.cancel();
        }
    }

    /**
     * Skip syncing advancement data to clients.
     * flushDirty() sends ClientboundUpdateAdvancementsPacket to players.
     * With no advancements, this is empty data - skip to save network bandwidth.
     */
    @Inject(method = "flushDirty", at = @At("HEAD"), cancellable = true)
    private void skipSync(CallbackInfo ci) {
        if (NoAdvancementsConfig.preventLoading.get()) {
            ci.cancel();
        }
    }

    /**
     * Prevent NPE when mods try to award advancements that don't exist.
     * Returns true (success) to satisfy mods that gate content behind advancements.
     */
    @Inject(method = "award", at = @At("HEAD"), cancellable = true)
    private void safeAward(Advancement advancement, String criterionName, CallbackInfoReturnable<Boolean> cir) {
        if (advancement == null) {
            cir.setReturnValue(true);
        }
    }

    /**
     * Prevent NPE when mods try to revoke advancements that don't exist.
     * Returns true (success) for consistency with award behavior.
     */
    @Inject(method = "revoke", at = @At("HEAD"), cancellable = true)
    private void safeRevoke(Advancement advancement, String criterionName, CallbackInfoReturnable<Boolean> cir) {
        if (advancement == null) {
            cir.setReturnValue(true);
        }
    }

    /**
     * Prevent NPE in getOrStartProgress when advancement is null.
     * This is the actual method where the NPE occurs (m_135985_).
     * Returns a new empty AdvancementProgress to prevent crashes.
     */
    @Inject(method = "getOrStartProgress", at = @At("HEAD"), cancellable = true)
    private void safeGetOrStartProgress(Advancement advancement, CallbackInfoReturnable<AdvancementProgress> cir) {
        if (advancement == null) {
            cir.setReturnValue(new AdvancementProgress());
        }
    }
}
