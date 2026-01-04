package com.noadvancements.mixin;

import com.noadvancements.NoAdvancements;
import com.noadvancements.NoAdvancementsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Patchouli compatibility mixin.
 * When advancements are disabled, tell Patchouli all advancements are "done"
 * so that book entries don't appear locked.
 *
 * Uses @Pseudo to make this mixin optional - it won't crash if Patchouli isn't installed.
 */
@Pseudo
@Mixin(targets = "vazkii.patchouli.client.base.ClientAdvancements", remap = false)
public class PatchouliCompatMixin {

    static {
        System.out.println("[NoAdvancements] PatchouliCompatMixin class loaded");
    }

    private static boolean logged = false;

    @Inject(method = "hasDone(Ljava/lang/String;)Z", at = @At("HEAD"), cancellable = true, require = 0)
    private static void alwaysUnlocked(String advancement, CallbackInfoReturnable<Boolean> cir) {
        if (!logged) {
            NoAdvancements.LOGGER.info("[Patchouli Compat] hasDone() mixin active, disableTriggers={}, preventLoading={}",
                NoAdvancementsConfig.disableTriggers.get(), NoAdvancementsConfig.preventLoading.get());
            logged = true;
        }
        // If triggers are disabled or loading is prevented, pretend all advancements are done
        if (NoAdvancementsConfig.disableTriggers.get() || NoAdvancementsConfig.preventLoading.get()) {
            cir.setReturnValue(true);
        }
    }
}
