package Sounds;

import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class SoundSystem {

    private static VolumeLevel level = VolumeLevel.HIGH;

    public static VolumeLevel getLevel() {
        return level;
    }

    public static void cycle() {
        level = level.next();
    }

    public static float getDbValue() {
        return switch (level) {
            case MUTE -> -80f;     // שקט מוחלט
            case LOW -> -20f;
            case MEDIUM -> -10f;
            case HIGH -> 0f;
        };
    }
    public static boolean isEnabled() {
        return level != VolumeLevel.MUTE;
    }
    /**
     * מנגן סאונד רק אם הסאונד פעיל.
     */
    public static void play(String name) {
        if (!isEnabled()) return;   // אם MUTE – לא מנגן

        SoundLoader.play(name);     // מי שמנגן בפועל הוא SoundLoader!
    }
    public static void loop(String name) {
        if (!isEnabled()) return;   // אם MUTE – לא מנגן
        SoundLoader.loop(name);
    }
    public static void stop(String name) {
        SoundLoader.stop(name);
    }
}
