package micromechanica.events.handlers;

import micromechanica.common.items.ItemBlackSugar;
import micromechanica.common.potions.EffectHaywire;
import micromechanica.events.ExtendedTooltipEvents;
import micromechanica.events.MachineEvents;
import micromechanica.events.PropertyEvents;
import micromechanica.root.ModConfig;
import micromechanica.util.guidebook.LibraryRenderer;
import micromechanica.util.RenderMachineInfo;
import micromechanica.util.foundation.eyecandy.AdvancementFirework;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber
public class ModEventHandler {

    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        PropertyEvents.modifyCraftingResult(event);
    }

    @SubscribeEvent
    public static void onPlayerDestroyItem(PlayerDestroyItemEvent event) {
        PropertyEvents.useSpareDurability(event);
    }

    @SubscribeEvent
    public static void onPlayerBreak(net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed event) {
        PropertyEvents.addMiningSpeed(event);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onMouseInput(GuiScreenEvent.MouseInputEvent event) {
        MachineEvents.handleMouseClick(event);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        MachineEvents.handleMouseHold(event);

        EffectHaywire.onEffectEnd(event);

        LibraryRenderer.drawContemplateBar(event);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onRenderTick(TickEvent.RenderTickEvent event) {}

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
//        ShaderBlind.blind();
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onTextRender(GuiScreenEvent.DrawScreenEvent.Post event) {
        RenderMachineInfo.drawRevealBar(event);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onTooltipDraw(ItemTooltipEvent event) {
        PropertyEvents.renderPropertiesTooltip(event);

        if (ModConfig.enableExtendedTooltips) {
            ExtendedTooltipEvents.drawOldName(event);
            ExtendedTooltipEvents.drawExtendedTooltip(event);
        }

        ItemBlackSugar.modifyTooltip(event);
    }

    @SubscribeEvent
    public static void onAdvancement(AdvancementEvent event) {

        if (ModConfig.enableAdvancementFireworks) {
            AdvancementFirework.calculateAndLaunch(event);
        }
    }

    @SubscribeEvent
    public static void onItemFished(ItemFishedEvent event) {

        ItemBlackSugar.tryFish(event);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onWorldRenderLast(RenderWorldLastEvent event) {

//        ShaderBlind.blind();

        LibraryRenderer.drawLibrary();
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onRenderFog(EntityViewRenderEvent.RenderFogEvent event) {
        LibraryRenderer.drawApproachingMist(event);
    }

}
