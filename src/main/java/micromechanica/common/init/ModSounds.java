package micromechanica.common.init;

import micromechanica.util.underlay.templates.ModSoundBase;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class ModSounds {

    public static SoundEvent INITIATION;

    public static void initSounds() {

        registerSound(INITIATION = new ModSoundBase("initiation"));

    }

    private static SoundEvent registerSound(SoundEvent sound) {
        ForgeRegistries.SOUND_EVENTS.register(sound);

        return sound;
    }

}
