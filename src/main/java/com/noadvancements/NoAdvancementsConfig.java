package com.noadvancements;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

import java.util.List;

public class NoAdvancementsConfig {

    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue disableTriggers;
    public static final ForgeConfigSpec.BooleanValue preventLoading;
    public static final ForgeConfigSpec.BooleanValue hideGui;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> allowedNamespaces;

    static {
        BUILDER.push("NoAdvancements Configuration");

        disableTriggers = BUILDER
            .comment("Disable advancement trigger checks (safe, ~9% CPU savings)")
            .comment("Advancements still exist but cannot be earned through gameplay")
            .define("disableTriggers", true);

        preventLoading = BUILDER
            .comment("Prevent advancements from loading entirely (aggressive)")
            .comment("Saves memory and startup time, but may break mods that query advancements")
            .comment("Requires server restart to take effect")
            .define("preventLoading", false);

        hideGui = BUILDER
            .comment("Hide the advancement GUI screen (client-side, cosmetic)")
            .comment("Closes the screen immediately when opened")
            .define("hideGui", false);

        allowedNamespaces = BUILDER
            .comment("Mod namespaces whose advancements should still load when preventLoading=true")
            .comment("This allows compatibility with mods that query advancement data (like Patchouli books)")
            .comment("Example: [\"patchouli\", \"alexscaves\", \"create\"]")
            .defineListAllowEmpty(List.of("allowedNamespaces"), List::of, obj -> obj instanceof String);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SPEC, "noadvancements.toml");
    }
}
