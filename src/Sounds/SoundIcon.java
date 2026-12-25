package Sounds;

import Engine.DrawSurface;
import Engine.ImageLoader;
import javafx.scene.image.Image;

import java.io.IOException;

public class SoundIcon {

    private static Image[] iconHigh;
    private static Image[] iconMedium;
    private static Image[] iconLow;
    private static Image[] iconMute;

    private static boolean pressed = false;
    private static long pressTime = 0;

    private static final int DRAW_SIZE = 48;
    private static final int PRESSED_SIZE = DRAW_SIZE - 6;
    private static final int MARGIN = 10;

    // =========================
    // LOAD (פעם אחת בתחילת המשחק)
    // =========================
    public static void loadIcons() {
        try {
            iconHigh   = loadIcon("/Icons/sound_high.png");
            iconMedium = loadIcon("/Icons/sound_on.png");
            iconLow    = loadIcon("/Icons/sound_low.png");
            iconMute   = loadIcon("/Icons/sound_off.png");
        } catch (Exception e) {
            System.out.println("Failed to load sound icons: " + e.getMessage());
        }
    }

    // כל אייקון נטען מראש בשני גדלים: [0] רגיל, [1] לחוץ
    private static Image[] loadIcon(String path) throws IOException {
        return new Image[] {
                ImageLoader.fromResource(path, DRAW_SIZE, DRAW_SIZE),
                ImageLoader.fromResource(path, PRESSED_SIZE, PRESSED_SIZE)
        };
    }

    public static void draw(DrawSurface d) {

        int size = DRAW_SIZE;

        // אנימציית לחיצה (120ms)
        if (pressed && System.currentTimeMillis() - pressTime < 120) {
            size = PRESSED_SIZE;
        } else {
            pressed = false;
        }

        int x = d.getWidth() - size - MARGIN;
        int y = d.getHeight() - size - MARGIN;

        Image[] img;
        switch (SoundSystem.getLevel()) {
            case HIGH -> img = iconHigh;
            case MEDIUM -> img = iconMedium;
            case LOW -> img = iconLow;
            case MUTE -> img = iconMute;
            default -> img = iconHigh;
        }

        if (img == null) return;

        d.drawImage(x, y, size == DRAW_SIZE ? img[0] : img[1]);
    }

    // =========================
    // TRIGGER ANIMATION
    // =========================
    public static void animatePress() {
        pressed = true;
        pressTime = System.currentTimeMillis();
    }
}
