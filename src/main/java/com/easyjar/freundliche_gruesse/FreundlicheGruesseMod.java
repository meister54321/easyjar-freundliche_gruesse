package com.easyjar.freundliche_gruesse;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FreundlicheGruesseMod implements ModInitializer {
    public static final String MOD_ID = "freundliche_gruesse";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Freundliche Grüße wurde erfolgreich geladen.");
    }
}
