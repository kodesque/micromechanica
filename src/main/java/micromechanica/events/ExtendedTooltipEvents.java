package micromechanica.events;

import micromechanica.util.foundation.eyecandy.OldNamesManager;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.oredict.OreDictionary;
import org.lwjgl.input.Keyboard;

import java.util.List;

public class ExtendedTooltipEvents {

    public static void drawOldName(ItemTooltipEvent event) {

        ItemStack stack = event.getItemStack();
        Item item = stack.getItem();
        List<String> tooltip = event.getToolTip();
        String name = null;

        if (item instanceof ItemBlock) {
            name = OldNamesManager.getName(Block.getBlockFromItem(item));
        } else if (item instanceof Item) {
            name = OldNamesManager.getName(item);
        }

        if (name != null) {
            ResourceLocation rl = item.getRegistryName();
            int position = 0;

            for (int i = 0; i < tooltip.size(); i++) {
                if (tooltip.get(i).contains(rl.getPath())) {
                    position = i;
                }
            }

            if (position != 0) {
                tooltip.remove(position);
                tooltip.add(position, new TextComponentString(name).setStyle(new Style().setColor(TextFormatting.DARK_GRAY)).getFormattedText());
            }
        }
    }

    public static void drawExtendedTooltip(ItemTooltipEvent event) {

        ItemStack stack = event.getItemStack();
        Item item = stack.getItem();
        List<String> tooltip = event.getToolTip();

        if (Keyboard.isKeyDown(Keyboard.KEY_LSHIFT)) {
            tooltip.add(new TextComponentString("Resource location: ").setStyle(
                    new Style()
                            .setColor(TextFormatting.YELLOW))
                    .getFormattedText() + item.getRegistryName());
            tooltip.add(new TextComponentString("Item class name: ").setStyle(
                            new Style()
                                    .setColor(TextFormatting.DARK_PURPLE))
                    .getFormattedText() + item.getClass());
            if (item instanceof ItemBlock) {
                tooltip.add(new TextComponentString("Block registry name: ").setStyle(
                                new Style()
                                        .setColor(TextFormatting.DARK_PURPLE))
                        .getFormattedText() + Block.getBlockFromItem(item).getClass());
            }

            int[] oreIDs = OreDictionary.getOreIDs(stack);

            if (oreIDs.length > 0) {
                tooltip.add(new TextComponentString("OreDictionary names: ")
                        .setStyle(new Style().setColor(TextFormatting.GREEN))
                        .getFormattedText());

                for (int id : oreIDs) {
                    tooltip.add("- " + OreDictionary.getOreName(id));
                }
            }

        } else {
            tooltip.add("Hold Shift for more info");
        }

    }

}
