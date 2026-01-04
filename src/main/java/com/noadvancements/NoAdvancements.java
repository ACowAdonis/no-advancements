package com.noadvancements;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

@Mod(NoAdvancements.MODID)
public class NoAdvancements {

    public static final String MODID = "noadvancements";
    public static final Logger LOGGER = LogManager.getLogger();

    public NoAdvancements() {
        NoAdvancementsConfig.register();

        LOGGER.info("NoAdvancements initialized");
        LOGGER.info("  Trigger checks disabled: {}", NoAdvancementsConfig.disableTriggers.get());
        LOGGER.info("  Prevent loading: {}", NoAdvancementsConfig.preventLoading.get());
        LOGGER.info("  Hide GUI: {}", NoAdvancementsConfig.hideGui.get());

        List<? extends String> allowed = NoAdvancementsConfig.allowedNamespaces.get();
        if (!allowed.isEmpty()) {
            LOGGER.info("  Allowed namespaces: {}", String.join(", ", allowed));
        }
    }
}
