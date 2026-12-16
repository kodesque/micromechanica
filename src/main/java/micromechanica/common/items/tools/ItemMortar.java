package micromechanica.common.items.tools;

import micromechanica.common.templates.ModMachineBase;

public class ItemMortar extends ModMachineBase {
    public ItemMortar(String name) {
        super(name, true);
        this.addSlots(this, 4);
    }
}
