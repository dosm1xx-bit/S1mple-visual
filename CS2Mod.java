package com.cs2mod;

import com.cs2mod.items.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CS2Mod implements ModInitializer {
    public static final String MOD_ID = "cs2mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("CS2 Mod is loading...");
        ModItems.register();
        LOGGER.info("CS2 Mod loaded!");
    }
}
