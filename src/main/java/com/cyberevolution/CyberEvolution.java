package com.cyberevolution;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CyberEvolution implements ModInitializer {

    public static final String MOD_ID = "cyber_evolution";
    public static final Logger LOGGER =
        LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Cyber Evolution initialized!");
    }
}
