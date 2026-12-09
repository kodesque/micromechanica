package micromechanica.root;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class ModConfig {

    private static Configuration config;

    public static boolean enableExtendedTooltips;
    public static boolean enableAdvancementFireworks;

    public static void init(File configFile) {
        config = new Configuration(configFile);

        loadConfig();
    }

    public static void loadConfig() {

        String category = "development";

        config.addCustomCategoryComment(
                category,
                "QUIRKS"
        );

        enableExtendedTooltips = config.getBoolean(
                "enableExtendedTooltips",
                category,
                false,
                "Display technical information (class, oreDict etc.) and old-style translation keys"
        );

        enableAdvancementFireworks = config.getBoolean(
                "enableAdvancementFireworks",
                category,
                false,
                "Launch fireworks upon advancement completion"
        );

        if (config.hasChanged()) {
            config.save();
        }
    }

}
