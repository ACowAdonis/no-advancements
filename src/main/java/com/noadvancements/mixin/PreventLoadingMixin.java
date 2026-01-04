package com.noadvancements.mixin;

import com.google.gson.JsonElement;
import com.noadvancements.NoAdvancements;
import com.noadvancements.NoAdvancementsConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.ServerAdvancementManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Phase 2: Prevent advancements from loading entirely.
 * This saves memory and startup time by filtering the advancement map before processing.
 * Supports namespace-based exceptions for mod compatibility (e.g., Patchouli).
 */
@Mixin(ServerAdvancementManager.class)
public class PreventLoadingMixin {

    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At("HEAD"))
    private void filterAdvancements(Map<ResourceLocation, JsonElement> map,
                                    ResourceManager resourceManager,
                                    ProfilerFiller profiler,
                                    CallbackInfo ci) {
        if (!NoAdvancementsConfig.preventLoading.get()) {
            return;
        }

        int totalCount = map.size();
        List<? extends String> allowedList = NoAdvancementsConfig.allowedNamespaces.get();
        Set<String> allowedSet = new HashSet<>(allowedList);

        if (allowedSet.isEmpty()) {
            // No exceptions - clear everything (original behavior)
            map.clear();
            NoAdvancements.LOGGER.info("Advancement loading disabled - {} advancements blocked", totalCount);
        } else {
            // Filter: keep only allowed namespaces
            int beforeSize = map.size();
            map.keySet().removeIf(id -> !allowedSet.contains(id.getNamespace()));
            int allowedCount = map.size();
            int blockedCount = beforeSize - allowedCount;

            NoAdvancements.LOGGER.info("Advancement loading filtered - {} blocked, {} allowed (namespaces: {})",
                    blockedCount, allowedCount, String.join(", ", allowedList));
        }
    }
}
