package com.noadvancements.mixin;

import com.noadvancements.NoAdvancementsConfig;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Predicate;

/**
 * Phase 1: Disable advancement trigger checks.
 * This eliminates the ~9% CPU cost from trigger iteration.
 * Advancements still exist in the registry but cannot be earned through gameplay.
 */
@Mixin(SimpleCriterionTrigger.class)
public abstract class DisableTriggersMixin {

    @Inject(method = "trigger", at = @At("HEAD"), cancellable = true)
    private void noTriggers(ServerPlayer player, Predicate<?> test, CallbackInfo ci) {
        if (NoAdvancementsConfig.disableTriggers.get()) {
            ci.cancel();
        }
    }
}
