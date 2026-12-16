package micromechanica.util.guidebook;

import micromechanica.common.init.ModBlocks;
import micromechanica.util.underlay.Reflector;
import micromechanica.util.underlay.shaders.DefaultShaders;
import micromechanica.util.underlay.shaders.ShaderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

public class LibraryRenderer {

    public static final String PATH = "/assets/micromechanica/structures/library_visual.nbt";
    public static final BlockPos SHIFT = new BlockPos(-7, -5, -7);

    public static LinkedHashMap<UUID, Long> holding = new LinkedHashMap<>();
    public static ArrayList<UUID> seeing = new ArrayList<>();
    public static LinkedHashMap<UUID, Long> blinded = new LinkedHashMap<>();

    public static List<Template.BlockInfo> blockList;
    public static List<BlockPos> markedList;
    public static BlockAccessLibrary access;
//    public static int overlayMessageTime;

    public static void load() {
        try (InputStream stream = LibraryRenderer.class.getResourceAsStream(PATH)) {

            Template template = new Template();
            template.read(CompressedStreamTools.readCompressed(stream));
            blockList = (List<Template.BlockInfo>) Reflector.getPrivate(template, "blocks");

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

//        try {
//            overlayMessageTime = (Integer) Reflector.getPrivate(Minecraft.getMinecraft().ingameGUI, "overlayMessageTime");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return;
//        }

        for (int i = 0; i < blockList.size(); i++) {
            if (blockList.get(i).blockState.getBlock().equals(ModBlocks.ENTRY_MARKER)) {
                blockList.set(i, new Template.BlockInfo(blockList.get(i).pos, ModBlocks.IMAGINARY_BOOKSHELF.getDefaultState(), null));
            }
        }
    }

    public static void drawLibrary() {

        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayer player = mc.player;

        if (player == null || player.world == null) return;
        if (!seeing.contains(player.getUniqueID())) return;
        if (blockList == null) return;

        if (access == null) {
            access = new BlockAccessLibrary(mc.world, blockList);
        }

        BlockRendererDispatcher dispatcher = mc.getBlockRendererDispatcher();

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();

        GlStateManager.enableBlend();
        GlStateManager.blendFunc(
                GL11.GL_SRC_ALPHA,
                GL11.GL_ONE_MINUS_SRC_ALPHA
        );

        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.enableFog();
        GlStateManager.setFogEnd(10.0F);

        mc.getTextureManager().bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);

        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.BLOCK);

        for (Template.BlockInfo info : blockList) {

            dispatcher.renderBlock(
                    info.blockState,
                    info.pos.add(SHIFT),
                    access,
                    buffer
            );
        }

        tessellator.draw();

        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.disableBlend();
        GlStateManager.disableFog();

        if (!player.getHeldItemMainhand().isEmpty()) {
            blind();
            player.sendStatusMessage(new TextComponentString(""), true);
        }

    }

    public static void drawContemplateBar(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) return;

        EntityPlayer player = Minecraft.getMinecraft().player;

        if (player == null || player.world == null) return;

        if (!player.getHeldItemMainhand().isEmpty()) return;

        GlStateManager.enableFog();

        UUID id = player.getUniqueID();

        if (!Mouse.isButtonDown(1) || !Keyboard.isKeyDown(Keyboard.KEY_LCONTROL) || seeing.contains(id)) {
            if (holding.containsKey(id)) {
                player.sendStatusMessage(new TextComponentString(""), true);
                holding.remove(id);
            }
            return;
        }

        long currentTime = System.currentTimeMillis();

        long startTime = holding.computeIfAbsent(id, k -> currentTime);

        long drawTime = currentTime - startTime;

        //1 second = 100 millis
        int fillAmount = Math.min(10, (int) (drawTime / 100));

        StringBuilder builderMessage = new StringBuilder();

        for (int i = 0; i < fillAmount; i++) {
            builderMessage.append("●");
        }

        if (fillAmount < 10) {
            for (int i = 0; i < 10 - fillAmount; i++) {
                builderMessage.append("○");
            }
        }

        String message = builderMessage.toString();
        player.sendStatusMessage(new TextComponentString(message), true);

        if (fillAmount == 10) {
            holding.remove(id);
            seeing.add(id);
            player.sendStatusMessage(new TextComponentString(""), true);
        }

        GlStateManager.disableFog();

    }

    public static void drawApproachingMist(EntityViewRenderEvent.RenderFogEvent event) {
        if (!(event.getEntity() instanceof EntityPlayer)) return;

        EntityPlayer player = (EntityPlayer) event.getEntity();
        UUID id = player.getUniqueID();

        Long startTime = LibraryRenderer.holding.get(id);

        float progress;

        if (LibraryRenderer.seeing.contains(id)) {
            progress = 1.0F;
        } else if (startTime != null) {
            long drawTime = System.currentTimeMillis() - startTime;
            progress = Math.min(drawTime / 1000.0F, 1.0F);
        } else {
            return;
        }

        float normalFogEnd = event.getFarPlaneDistance();
        float minFogEnd = 4.0F;

        float fogEnd = normalFogEnd + (minFogEnd - normalFogEnd) * progress;

        GlStateManager.setFog(GlStateManager.FogMode.LINEAR);
        GlStateManager.setFogStart(1.0F);
        GlStateManager.setFogEnd(fogEnd);
    }

    public static void blind() {

        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayer player = mc.player;

        if (player == null || player.world == null) return;

        UUID id = player.getUniqueID();

        long currentTime = System.currentTimeMillis();

        long startTime = blinded.computeIfAbsent(id, k -> currentTime);

        float progress = Math.min((currentTime - startTime) / (float) 500L, 1.0F);

        float intensity = (float) Math.sin(progress * Math.PI);

        float radius = 1.0F + (8.0F - 1.0F) * intensity;

        if (progress >= 1.0F) {
            ShaderHelper.disableShader();
            blinded.remove(id);
            LibraryRenderer.seeing.remove(id);
        } else {
            ShaderHelper.enableShader(DefaultShaders.LESSER_ASTIGMATISM);
            ShaderHelper.amplify(radius, "Radius");
        }
    }

}
