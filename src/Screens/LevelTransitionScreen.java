package Screens;

import Levels.Level;
import Engine.DrawSurface;
import Engine.GUI;
import Engine.KeyboardSensor;
import Engine.Sleeper;
import Engine.Colors;
import javafx.scene.paint.Color;


public class LevelTransitionScreen {

    private final GUI gui;
    private final KeyboardSensor keyboard;
    private final Level level;

    private static final int FPS = 60;
    private static final int FRAME_TIME = 1000 / FPS;

    private static final int CONFIRM_FLASH_FRAMES = 8;
    private static final int FADE_FRAMES = 45;

    public LevelTransitionScreen(GUI gui, Level level) {
        this.gui = gui;
        this.keyboard = gui.getKeyboardSensor();
        this.level = level;
    }

    public void show() {

        Sleeper sleeper = new Sleeper();

        int w = gui.getDrawSurface().getWidth();
        int h = gui.getDrawSurface().getHeight();

        // =================================================
        // PHASE 1 — READ MODE
        // =================================================
        boolean waiting = true;

        while (waiting) {

            long start = System.currentTimeMillis();
            DrawSurface d = gui.getDrawSurface();

            drawBaseScreen(d, w, h);

            d.setColor(Color.GRAY);
            d.drawText(w / 2 - 130, h - 40, "Press SPACE to continue", 16);

            gui.show(d);

            if (keyboard.isPressed(KeyboardSensor.SPACE_KEY)) {
                waiting = false;
            }

            sleepFrame(sleeper, start);
        }

        // =================================================
        // PHASE 2 — CONFIRM FLASH (אישור לחיצה!)
        // =================================================
        for (int i = 0; i < CONFIRM_FLASH_FRAMES; i++) {

            long start = System.currentTimeMillis();
            DrawSurface d = gui.getDrawSurface();

            // פלאש בהיר
            d.setColor(Color.rgb(230, 230, 230));
            d.fillRectangle(0, 0, w, h);

            // טקסט נשאר (נותן רציפות)
            d.setColor(Color.BLACK);
            d.drawText(w / 2 - level.getLevelName().length() * 10, h / 4, level.getLevelName(), 32);
            gui.show(d);
            sleepFrame(sleeper, start);
        }

        // =================================================
        // wait for SPACE release (Debounce)
        // =================================================
        while (keyboard.isPressed(KeyboardSensor.SPACE_KEY)) {
            sleeper.sleepFor(10);
        }

        // =================================================
        // PHASE 3 — FADE OUT
        // =================================================
        for (int frame = 0; frame < FADE_FRAMES; frame++) {

            long start = System.currentTimeMillis();
            DrawSurface d = gui.getDrawSurface();

            d.setColor(Color.BLACK);
            d.fillRectangle(0, 0, w, h);

            double progress = frame / (double) FADE_FRAMES;
            int coverHeight = (int) (progress * h);

            d.fillRectangle(0, h - coverHeight, w, coverHeight);

            gui.show(d);
            sleepFrame(sleeper, start);
        }
    }

    // =================================================
    // Helpers
    // =================================================
    private void drawBaseScreen(DrawSurface d, int w, int h) {

        d.setColor(Color.BLACK);
        d.fillRectangle(0, 0, w, h);

        d.setColor(Color.WHITE);
        d.drawText(w / 2 - level.getLevelName().length() * 10, h / 4, level.getLevelName(), 32);
        d.setColor(Colors.LIGHT_GRAY);
        d.drawText(w / 2 - level.getLevelObjective().length() * 6, h / 2 + h / 6, level.getLevelObjective(), 18);
    }
    private void sleepFrame(Sleeper sleeper, long startTime) {
        long used = System.currentTimeMillis() - startTime;
        if (used < FRAME_TIME) {
            sleeper.sleepFor(FRAME_TIME - used);
        }
    }
}

