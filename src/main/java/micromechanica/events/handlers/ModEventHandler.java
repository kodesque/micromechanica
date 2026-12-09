package micromechanica.events.handlers;

import micromechanica.common.items.ItemRedPotion;
import micromechanica.common.potions.EffectHaywire;
import micromechanica.events.ExtendedTooltipEvents;
import micromechanica.events.MachineEvents;
import micromechanica.events.PropertyEvents;
import micromechanica.root.ModConfig;
import micromechanica.util.RenderMachineInfo;
import micromechanica.util.eyecandy.AdvancementFirework;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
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
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onRenderTick(TickEvent.RenderTickEvent event) {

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

        ItemRedPotion.modifyTooltip(event);
    }

    @SubscribeEvent
    public static void onAdvancement(AdvancementEvent event) {

        Advancement advancement = event.getAdvancement();
        FrameType type;

        if (advancement.getDisplay() != null) {
            type = event.getAdvancement().getDisplay().getFrame();

            EntityPlayer player = event.getEntityPlayer();

            if (ModConfig.enableAdvancementFireworks) {
                AdvancementFirework.execute(player, type);
            }
        }
    }

}
