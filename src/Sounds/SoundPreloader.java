package Sounds;

public class SoundPreloader {

    public static void preload() {
        try {
            // טוען את כל הסאונדים מראש
            SoundLoader.loadAllSounds();

            // מנגן את ה־silence כדי "לחמם" את ה־Clip
            SoundLoader.play(Sounds.SILENCE);

            System.out.println("Sound preload OK");
        } catch (Exception e) {
            System.out.println("Sound preload failed: " + e.getMessage());
        }
    }
}
