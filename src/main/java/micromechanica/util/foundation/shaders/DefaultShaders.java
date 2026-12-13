package micromechanica.util.foundation.shaders;

import net.minecraft.util.ResourceLocation;

public enum DefaultShaders {

    ALMOST_NO_EFFECT(pointer("fxaa")),
    GREATER_ASTIGMATISM(pointer("art")),
    CRUSTY(pointer("bumpy")),
    LESSER_ASTIGMATISM(pointer("blobs2")),
    DRAWING(pointer("pencil")),
    SATURATION(pointer("color_convolve")),
    GOOGLES_3D(pointer("deconverge")),
    FLIPPED(pointer("flip")),
    ENDERMAN_VISION(pointer("invert")),
    GREATER_CRT(pointer("ntsc")),
    COMIX(pointer("outline")),
    SLAIF(pointer("phosphor")),
    LESSER_CRT(pointer("scan_pincushion")),
    OUTLINES(pointer("sobel")),
    EIGHT_BIT(pointer("bits")),
    DESATURATE(pointer("desaturate")),
    CRT_GREEN(pointer("green")),
    BLUR(pointer("blur")),
    LSD(pointer("wobble")),
    COLORFUL_DRAWING(pointer("blobs")),
    MINOR_BLUR(pointer("antialias")),
    CREEPER_VISION(pointer("creeper")),
    SPIDER_VISION(pointer("spider")),
    DITHERING(pointer("notch"));

    private final ResourceLocation location;

    DefaultShaders(ResourceLocation location) {
        this.location = location;
    }

    public ResourceLocation getValue() {
        return location;
    }

    private static ResourceLocation pointer(String name) {
        return new ResourceLocation("shaders/post/" + name + ".json");
    }

}
