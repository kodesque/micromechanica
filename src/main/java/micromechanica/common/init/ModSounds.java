package micromechanica.common.init;

import micromechanica.common.templates.ModSoundBase;
import net.minecraft.potion.Potion;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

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
