package micromechanica.util.foundation.shaders;

import micromechanica.util.foundation.Reflector;
import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderManager;
import net.minecraft.client.shader.ShaderUniform;

import java.util.ArrayList;
import java.util.List;

public class ShaderHelper {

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

    public static void amplify(float intensity, String... fields) {
        Minecraft mc = Minecraft.getMinecraft();

        if (!mc.entityRenderer.isShaderActive()) {
            return;
        }

        ShaderGroup group = mc.entityRenderer.getShaderGroup();

        List<Shader> shaderList = (List<Shader>) Reflector.getPrivate(group, "listShaders");
        if (shaderList == null) return;

        for (Shader shader : shaderList) {

            ShaderManager manager = shader.getShaderManager();

            for (String name : fields) {
                ShaderUniform uniform = manager.getShaderUniform(name);

                //return -> continue
                if (uniform == null) continue;

                //for now this is manual because I didn't come up with a clean way to do it yet

                if (name.equals("ConvergeX")) {
                    uniform.set(-intensity, 0.0F, intensity * 0.5F);
                } else if (name.equals("ConvergeY")) {
                    uniform.set(0.0F, -intensity, intensity * 0.5F);
                } else if (name.equals("Radius")) {
                uniform.set(intensity);
            }
            }
        }
    }
}
