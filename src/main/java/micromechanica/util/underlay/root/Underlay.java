package micromechanica.util.underlay.root;

import micromechanica.common.init.special.ModTooltips;
import micromechanica.util.underlay.network.Network;
import micromechanica.root.Main;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public class Underlay {
    public static final String VERSION = "1.0";
    public static final String BASEMOD_ID = Main.MODID;

    public static void preInit(FMLPreInitializationEvent event) {
        Network.registerPackets();
    }

    public static void init(FMLInitializationEvent event) {}

    public static void postInit(FMLPostInitializationEvent event) {
        ModTooltips.initTooltips();
    }

    public static void serverLoad(FMLServerStartingEvent event) {}
}
