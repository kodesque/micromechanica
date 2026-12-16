package micromechanica.util.underlay.templates;

import micromechanica.common.init.ModPotions;
import micromechanica.root.Main;
import net.minecraft.potion.Potion;

public class ModPotionBase extends Potion {
    protected ModPotionBase(boolean isBadEffectIn, int liquidColorIn, String name) {
        super(isBadEffectIn, liquidColorIn);

        this.setRegistryName(Main.MODID, name);
        this.setPotionName("effect." + Main.MODID + name);

        ModPotions.POTIONS.add(this);
    }

    //for potions without a corresponding item
    protected ModPotionBase(String name, boolean isBadEffectIn) {
        super(isBadEffectIn, 0);

        this.setRegistryName(Main.MODID, name);
        this.setPotionName("effect." + Main.MODID + name);

        ModPotions.POTIONS.add(this);
    }
}
