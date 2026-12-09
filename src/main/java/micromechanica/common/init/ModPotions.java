package micromechanica.common.init;

import micromechanica.common.potions.EffectHaywire;
import micromechanica.root.Main;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

import java.util.ArrayList;
import java.util.List;

public class ModPotions {

    public static Potion HAYWIRE;

    public static List<Potion> POTIONS = new ArrayList<Potion>();

    public static void initPotions() {

        registerPotion(HAYWIRE = new EffectHaywire("haywire"));
    }

    private static Potion registerPotion(Potion potion) {
        ForgeRegistries.POTIONS.register(potion);
        return potion;
    }


}
