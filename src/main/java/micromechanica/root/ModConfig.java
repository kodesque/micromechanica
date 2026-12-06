package micromechanica.root;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class ModConfig {

    private static Configuration config;

    public static boolean enableExtendedTooltips;

    public static void init(File configFile) {
        config = new Configuration(configFile);

        loadConfig();
    }

    public static void loadConfig() {

        String category = "general";

        config.addCustomCategoryComment(
                category,
                "DEVELOPMENT"
        );

        enableExtendedTooltips = config.getBoolean(
                "enableExtendedTooltips",
                category,
                false,
                "For development purposes, ignore if running in a game environment."
        );

        if (config.hasChanged()) {
            config.save();
        }
    }

}
