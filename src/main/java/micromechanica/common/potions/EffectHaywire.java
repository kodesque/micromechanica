package micromechanica.common.potions;

import micromechanica.common.init.ModPotions;
import micromechanica.common.templates.ModPotionBase;
import micromechanica.network.front.ConsumerPackages;
import micromechanica.util.DefaultShaderManager;
import micromechanica.util.foundation.DefaultShaders;
import micromechanica.util.foundation.back.network.Network;
import micromechanica.util.foundation.back.network.packets.PacketUniformServer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderManager;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class EffectHaywire extends ModPotionBase {

    public EffectHaywire(String name) {
        super(name, false);
    }

    @Override
    public void performEffect(EntityLivingBase entityLivingBaseIn, int amplifier) {

        if (entityLivingBaseIn instanceof EntityPlayer) {

            EntityPlayer player = (EntityPlayer)entityLivingBaseIn;

            if (player.world.isRemote) {

                DefaultShaderManager.enableShader(DefaultShaders.GOOGLES_3D);
                amplifyDeconverge(20);

            }
        }
    }

    public static void amplifyDeconverge(float intensity) {
        Minecraft mc = Minecraft.getMinecraft();

        if (!mc.entityRenderer.isShaderActive()) {
            return;
        }

        ShaderGroup group = mc.entityRenderer.getShaderGroup();

        List<Shader> shaderList;

        try {
            Field fieldShaders = group.getClass().getDeclaredField("listShaders");
            fieldShaders.setAccessible(true);

            shaderList = (ArrayList<Shader>) fieldShaders.get(group);
        } catch (NoSuchFieldException e) {
            return;
        } catch (IllegalAccessException e) {
            return;
        }

        for (Shader shader : shaderList) {
            ShaderManager manager = shader.getShaderManager();

            ShaderUniform convergeX = manager.getShaderUniform("ConvergeX");
            ShaderUniform convergeY = manager.getShaderUniform("ConvergeY");

            if (convergeX != null)
                convergeX.set(-intensity, 0.0F, intensity * 0.5F);

            if (convergeY != null)
                convergeY.set(0.0F, -intensity, intensity * 0.5F);
        }
    }

    @Override
    public boolean isReady(int duration, int amplifier) {
        return true;
    }

    public static void onEffectEnd(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END)
            return;

        Minecraft mc = Minecraft.getMinecraft();

        if (mc.player == null || mc.world == null)
            return;

        if (!mc.player.isPotionActive(ModPotions.HAYWIRE)) {
            DefaultShaderManager.disableShader();

            Network.sendPacket(new PacketUniformServer(ConsumerPackages.GRANT_BEGINNER_ADVANCEMENT), null);

        }

    }

}
