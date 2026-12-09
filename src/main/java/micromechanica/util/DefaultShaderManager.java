package micromechanica.util;

import micromechanica.util.foundation.DefaultShaders;
import net.minecraft.client.Minecraft;

public class DefaultShaderManager {

    public static void enableShader(DefaultShaders shader) {
        if (!Minecraft.getMinecraft().entityRenderer.isShaderActive()) {
            Minecraft.getMinecraft().entityRenderer.loadShader(shader.getValue());
        }
    }

    public static void disableShader() {
        if (Minecraft.getMinecraft().entityRenderer.isShaderActive()) {
            Minecraft.getMinecraft().entityRenderer.stopUseShader();
        }
    }
}
