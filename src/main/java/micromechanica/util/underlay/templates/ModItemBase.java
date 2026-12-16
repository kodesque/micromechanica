package micromechanica.util.underlay.templates;

import micromechanica.common.init.ModItems;
import micromechanica.root.Main;
import micromechanica.util.underlay.eyecandy.OldNamesManager;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class ModItemBase extends Item {

    private List<String> tooltipInfo = new ArrayList<>();
    private final String[] metaNames;

    public ModItemBase(String name, String... metaNames) {
        this.setRegistryName(name);
        this.setTranslationKey(Main.MODID + "." + name);

        if (metaNames.length > 0) this.setHasSubtypes(true);
        this.metaNames = metaNames;

        this.setCreativeTab(Main.tabMod);

        ModItems.ITEMS.add(this);

        OldNamesManager.tryAddName(this, name);
    }

    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        if (this.tooltipInfo != null && !tooltipInfo.isEmpty()) {
            tooltip.addAll(tooltipInfo);
        }
    }

    public void addInfoToTooltip(List<String> tooltipInfo) {
        this.tooltipInfo = tooltipInfo;
    }

    public String[] getMetaNames() {
        return metaNames;
    }
}
