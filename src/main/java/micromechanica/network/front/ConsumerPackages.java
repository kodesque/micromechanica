package micromechanica.network.front;

import micromechanica.root.Main;
import micromechanica.util.PropertyUtils;
import net.minecraft.advancements.Advancement;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.Random;
import java.util.function.BiConsumer;

public enum ConsumerPackages {

    /* methods that should be executed on the opposite side */
    /* keep in mind that these should only require values that are serializable */

    ROLL_PROPERTIES_MAGNIFIER((ctx, args) -> {
        int index = (int) args[0];
        ItemStack stack = ctx.getServerHandler().player.inventory.getStackInSlot(index);

        PropertyUtils.rollAndWriteProperties(stack, new Random());

    }),

    GRANT_BEGINNER_ADVANCEMENT((ctx, args) -> {
       EntityPlayerMP player = ctx.getServerHandler().player;

        ResourceLocation id = new ResourceLocation(Main.MODID, "first_diamond");

        Advancement advancement = player.server.getAdvancementManager().getAdvancement(id);

        if (advancement != null) {
            player.getAdvancements().grantCriterion(advancement, "unlock");
        }
    });

    private final BiConsumer<MessageContext, Object[]> function;

    ConsumerPackages(BiConsumer<MessageContext, Object[]> function) {
        this.function = function;
    }

    public void execute(MessageContext context, Object[] args) {
        function.accept(context, args);
    }
}


