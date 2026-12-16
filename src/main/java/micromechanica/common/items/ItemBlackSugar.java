package micromechanica.common.items;

import micromechanica.common.init.ModItems;
import micromechanica.common.init.ModPotions;
import micromechanica.common.init.ModSounds;
import micromechanica.util.underlay.templates.ModItemBase;
import micromechanica.util.underlay.world.WorldDataUniform;
import micromechanica.root.ModConfig;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.*;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class ItemBlackSugar extends ModItemBase {
    public ItemBlackSugar(String name) {
        super(name);

        this.setMaxStackSize(1);
    }

    public ItemStack onItemUseFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving)
    {
        EntityPlayer entityplayer = entityLiving instanceof EntityPlayer ? (EntityPlayer)entityLiving : null;

        if (entityplayer == null) return stack;

        WorldDataUniform data = WorldDataUniform.get(worldIn);
        ArrayList<UUID> beginners = (ArrayList<UUID>) data.getValue(WorldDataUniform.DataKey.BEGINNERS);

        if (ModConfig.ignoreLimitations || !beginners.contains(entityplayer.getUniqueID())) {
            beginners.add(entityplayer.getUniqueID());

            entityplayer.addPotionEffect(new PotionEffect(ModPotions.HAYWIRE, 300));
            entityplayer.addPotionEffect(new PotionEffect(MobEffects.NAUSEA, 300));
            entityplayer.playSound(ModSounds.INITIATION, 2, 1);

        } else {
            entityplayer.addPotionEffect(new PotionEffect(MobEffects.BLINDNESS, 200));
            entityplayer.addPotionEffect(new PotionEffect(MobEffects.POISON, 200));
            entityplayer.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 200));
        }

        if (!entityplayer.capabilities.isCreativeMode)
        {
            stack.shrink(1);

            if (stack.isEmpty())
            {
                return new ItemStack(Items.GLASS_BOTTLE);
            }

            entityplayer.inventory.addItemStackToInventory(new ItemStack(Items.GLASS_BOTTLE));
        }

        return stack;
    }

    public int getMaxItemUseDuration(ItemStack stack)
    {
        return 32;
    }

    public EnumAction getItemUseAction(ItemStack stack)
    {
        return EnumAction.EAT;
    }

    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn)
    {
        playerIn.setActiveHand(handIn);
        return new ActionResult<>(EnumActionResult.SUCCESS, playerIn.getHeldItem(handIn));
    }

    public String getItemStackDisplayName(ItemStack stack)
    {
        return "";
    }

    public static void modifyTooltip(ItemTooltipEvent event) {

        List<String> tooltip = event.getToolTip();
        Item item = event.getItemStack().getItem();

        if (item.equals(ModItems.BLACK_SUGAR)) {
            ResourceLocation rl = item.getRegistryName();
            int position = 0;

            for (int i = 0; i < tooltip.size(); i++) {
                if (tooltip.get(i).contains(rl.getPath())) {
                    position = i;
                }
            }

            if (position != 0) {
                tooltip.remove(position);
            }
        }
    }

    public static void tryFish(ItemFishedEvent event) {
        NonNullList<ItemStack> drops = event.getDrops();
        EntityPlayer player = event.getEntityPlayer();
        Random rand = player.world.rand;

        WorldDataUniform data = WorldDataUniform.get(player.world);
        ArrayList<UUID> beginners = (ArrayList<UUID>) data.getValue(WorldDataUniform.DataKey.BEGINNERS);

        if (ModConfig.ignoreLimitations || !beginners.contains(player.getUniqueID())) {
            if (rand.nextInt(100) == 1) {
                drops.add(new ItemStack(ModItems.BLACK_SUGAR));
            }
        }
    }

}
