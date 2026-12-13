package micromechanica.util.foundation.eyecandy;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.event.entity.player.AdvancementEvent;

import java.util.Random;

public class AdvancementFirework {

    // task - 1-2 rockets, no explosion
    // goal - 2-3 rockets, white explosion
    // challenge - 3-4 rockets, colorful explosion

    public static void calculateAndLaunch(AdvancementEvent event) {

        Advancement advancement = event.getAdvancement();
        FrameType type;

        if (advancement.getDisplay() == null) return;

        type = event.getAdvancement().getDisplay().getFrame();
        EntityPlayer player = event.getEntityPlayer();

        int baseAmount = 0;
        boolean explosion = false;
        boolean color = false;

        if (type == FrameType.TASK) {
            baseAmount = 1;
        } else if (type == FrameType.GOAL) {
            baseAmount = 2;
            explosion = true;
        } else if (type == FrameType.CHALLENGE) {
            baseAmount = 3;
            explosion = true;
            color = true;
        }

        for (int i = 0; i < baseAmount + player.world.rand.nextInt(2) + 1; i++) {

            ItemStack itemFirework = new ItemStack(Items.FIREWORKS);

            if (explosion && !color) {
                NBTTagCompound expl = new NBTTagCompound();

                expl.setByte("Type", (byte) 1);

                NBTTagList explosions = new NBTTagList();
                explosions.appendTag(expl);

                NBTTagCompound fireworksData = new NBTTagCompound();
                fireworksData.setTag("Explosions", explosions);

                itemFirework.setTagInfo("Fireworks", fireworksData);
            } else if (explosion) {
                NBTTagCompound expl = new NBTTagCompound();

                Random rand = player.world.rand;

                expl.setByte("Type", (byte) rand.nextInt(5));
                expl.setIntArray("Colors", new int[]{randomColor(rand), randomColor(rand), randomColor(rand)});
                expl.setBoolean("Trail", rand.nextBoolean());
                expl.setBoolean("Flicker", rand.nextBoolean());

                NBTTagList explosions = new NBTTagList();
                explosions.appendTag(expl);

                NBTTagCompound fireworksData = new NBTTagCompound();
//                fireworksData.setByte("Flight", (byte) 1);
                fireworksData.setTag("Explosions", explosions);

                itemFirework.setTagInfo("Fireworks", fireworksData);
            }

            int plus = player.world.rand.nextInt(2);

            EntityFireworkRocket rocket = new EntityFireworkRocket(player.world, player.posX + plus, player.posY + plus, player.posZ + plus, itemFirework);

            player.world.spawnEntity(rocket);
        }

    }

    public static int randomColor(Random rand) {
        return ItemDye.DYE_COLORS[rand.nextInt(16)];
    }
}
