package micromechanica.util.foundation.eyecandy;

/* if you are an external viewer, ignore this.
This class doesn't actually influence anything, it's just an eye candy for me. */

import net.minecraft.block.Block;
import net.minecraft.item.Item;

import java.util.LinkedHashMap;

public class OldNamesManager {

    private static LinkedHashMap<Item, String> itemNames = new LinkedHashMap();
    private static LinkedHashMap<Block, String> blockNames = new LinkedHashMap<>();

    public static void tryAddName(Object object, String newName) {

        StringBuilder oldName = new StringBuilder(newName);

        for (int i = 0; i < oldName.length() - 1; i++) {
            if (oldName.charAt(i) == '_') {

                char letterAfter = oldName.charAt(i + 1);

                oldName.deleteCharAt(i);
                oldName.deleteCharAt(i);

                oldName.insert(i, Character.toUpperCase(letterAfter));

            }
        }

        if (object instanceof Item) {
            oldName.insert(0, "item.");

            String result = oldName.toString();

            if (!itemNames.containsKey((Item)object)) {
                itemNames.put((Item)object, result);
            }
        } else if (object instanceof Block) {
            oldName.insert(0, "tile.");

            String result = oldName.toString();

            if (!blockNames.containsValue((Block)object)) {
                blockNames.put((Block)object, result);
            }
        }
    }

    public static String getName(Object object) {

        if (object instanceof Item) {

            tryAddName(object, ((Item) object).getRegistryName().getPath());

            return itemNames.get((Item)object);
        } else if (object instanceof Block) {

            tryAddName(object, ((Block) object).getRegistryName().getPath());

            return blockNames.get((Block)object);
        }

        return null;
    }

}
