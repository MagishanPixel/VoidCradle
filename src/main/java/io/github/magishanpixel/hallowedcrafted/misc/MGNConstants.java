package io.github.magishanpixel.hallowedcrafted.misc;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MGNConstants {
    public static final String MOD_ID = "hallowedcrafted";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static ResourceLocation newId(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }
}
