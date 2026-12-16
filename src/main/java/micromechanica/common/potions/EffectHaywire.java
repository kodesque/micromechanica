package micromechanica.common.potions;

import micromechanica.common.init.ModPotions;
import micromechanica.util.underlay.templates.ModPotionBase;
import micromechanica.util.underlay.network.ConsumerPackages;
import micromechanica.util.underlay.shaders.ShaderHelper;
import micromechanica.util.underlay.shaders.DefaultShaders;
import micromechanica.util.underlay.network.Network;
import micromechanica.util.underlay.network.packets.PacketUniformServer;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class EffectHaywire extends ModPotionBase {

    public EffectHaywire(String name) {
        super(name, false);
    }

    @Override
    public void performEffect(EntityLivingBase entityLivingBaseIn, int amplifier) {

        if (entityLivingBaseIn instanceof EntityPlayer) {

            EntityPlayer player = (EntityPlayer)entityLivingBaseIn;

            if (player.world.isRemote) {

                ShaderHelper.enableShader(DefaultShaders.GOOGLES_3D);
                ShaderHelper.amplify(20, "ConvergeX", "ConvergeY");

            }
        }
    }

    @Override
    public boolean isReady(int duration, int amplifier) {
        return true;
    }

    public static void onEffectEnd(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.START)
            return;

        Minecraft mc = Minecraft.getMinecraft();

        if (mc.player == null || mc.world == null)
            return;

        if (!mc.player.isPotionActive(ModPotions.HAYWIRE)) {
            ShaderHelper.disableShader();
        }

        if (mc.player.getActivePotionEffect(ModPotions.HAYWIRE) != null && mc.player.getActivePotionEffect(ModPotions.HAYWIRE).getDuration() <= 1) {
            Network.sendPacket(new PacketUniformServer(ConsumerPackages.GRANT_BEGINNER_ADVANCEMENT), null);
        }

    }

}
