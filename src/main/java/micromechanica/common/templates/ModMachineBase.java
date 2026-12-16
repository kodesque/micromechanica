package micromechanica.common.templates;

import micromechanica.util.other.StorageTypes;
import net.minecraft.item.Item;

public abstract class ModMachineBase extends ModItemCapableBase {

    //items used for slot backgrounds, if defined
    private Item[] slotLayout;
    boolean clickWith;
    boolean specialCase;

            /*
                true -> the recipe is initiated when the player clicks on the machine with this item. Item is never consumed.
                used for virtual items, such as flywheel for spindle and pestle for mortar

                false -> on this item with a machine. Item is always consumed.
                used for actual items, such as when stitching a piece of leather or welding iron plates
            */

    public ModMachineBase(String name, boolean clickWith) {
        super(name);

        this.clickWith = clickWith;
        this.setMaxStackSize(1);
    }

    public boolean isClickWith() {
        return clickWith;
    }

    public void setSpecialCase() {
        specialCase = true;
    }

    public boolean isSpecialCase() {
        return specialCase;
    }

//    public void conductClickedSelf(ItemStack self, ItemStack other) {
//
//    }
//
//    public void conductClickedExternal(ItemStack self, ItemStack other) {
//
//    }

    public void addSlots(ModMachineBase machine, int size) {

        this.addStorage(machine, StorageTypes.ITEMS, size);
    }

    public void addSlotsWithBackground(ModMachineBase machine, Item... slots) {

        this.addStorage(machine, StorageTypes.ITEMS, slots.length);

        this.slotLayout = slots;
    }

    public void addTanks(ModMachineBase machine, int amount, int size) {

        for (int i = 0; i < amount; i++) {
            this.addStorage(machine, StorageTypes.FLUID, size);
        }
    }

    public void addBattery(ModMachineBase machine, int capacity) {
        this.addStorage(machine, StorageTypes.ENERGY, capacity);
    }

    public Item[] getSlotLayout() {
        return slotLayout;
    }
}
