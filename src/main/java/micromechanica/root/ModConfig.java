package micromechanica.root;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class ModConfig {

    private static Configuration config;

    public static boolean enableExtendedTooltips;
    public static boolean enableAdvancementFireworks;
    public static boolean ignoreLimitations;

    public static void init(File configFile) {
        config = new Configuration(configFile);

        loadConfig();
    }

    public static void loadConfig() {

        String category = "developer's";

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
                "Launch fireworks upon an advancement completion"
        );

        config.addCustomCategoryComment(
                category,
                "DEBUGGING"
        );

        ignoreLimitations = config.getBoolean(
                "ignoreLimitations",
                category,
                false,
                "Allows performing certain scripted actions more than once"
        );

        if (config.hasChanged()) {
            config.save();
        }
    }

}
