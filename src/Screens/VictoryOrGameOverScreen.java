package Screens;

import Engine.DrawSurface;
import Engine.GUI;
import Engine.KeyboardSensor;
import Engine.Sleeper;
import javafx.scene.paint.Color;


public class VictoryOrGameOverScreen {

    private final GUI gui;
    private final int score;
    private final boolean victory;

    public enum Choice {
        RESTART,
        EXIT
    }

    public VictoryOrGameOverScreen(GUI gui, int score, boolean victory) {
        this.gui = gui;
        this.score = score;
        this.victory = victory;
    }

    /**
     * מציג את המסך ומחזיר בחירת שחקן.
     * Victory  -> SPACE (ממשיך)
     * GameOver -> R (Restart) / Q (Exit)
     */
    public Choice show() {

        KeyboardSensor k = gui.getKeyboardSensor();
        Sleeper sleeper = new Sleeper();

        // =========================
        // Wipe ללבן
        // =========================
        int h = gui.getDrawSurface().getHeight();
        int w = gui.getDrawSurface().getWidth();

        for (int cover = 0; cover <= h; cover += 20) {
            DrawSurface d = gui.getDrawSurface();
            d.setColor(Color.WHITE);
            d.fillRectangle(0, 0, w, cover);
            gui.show(d);
            sleeper.sleepFor(1000 / 60);
        }

        // =========================
        // לולאת מסך
        // =========================
        while (true) {
            DrawSurface d = gui.getDrawSurface();

            d.setColor(Color.WHITE);
            d.fillRectangle(0, 0, w, h);

            d.setColor(Color.BLACK);
            d.drawText(180, 260, victory ? "YOU WIN!" : "GAME OVER", 60);
            d.drawText(220, 340, "Score: " + score, 40);

            if (victory) {
                d.drawText(140, 520, "Press SPACE to continue", 26);
            } else {
                d.drawText(160, 500, "Press R to Restart", 26);
                d.drawText(180, 540, "Press Q to Exit", 26);
            }

            gui.show(d);

            // =========================
            // קלט
            // =========================
            if (victory) {
                if (k.isPressed(KeyboardSensor.SPACE_KEY)) {
                    waitForRelease(k, KeyboardSensor.SPACE_KEY);
                    return Choice.RESTART; // Victory: פשוט ממשיכים
                }
            } else {
                if (k.isPressed("r")||k.isPressed("ר"))
                {
                    waitForRelease(k, "r");
                    waitForRelease(k, "ר");
                    return Choice.RESTART;
                }
                if (k.isPressed("q")||k.isPressed("/")) {
                    waitForRelease(k, "q");
                    waitForRelease(k, "/");
                    return Choice.EXIT;
                }
            }

            sleeper.sleepFor(1000 / 60);
        }
    }

    // =========================
    // מניעת לחיצה כפולה
    // =========================
    private void waitForRelease(KeyboardSensor k, String key) {
        Sleeper sleeper = new Sleeper();
        while (k.isPressed(key)) {
            sleeper.sleepFor(30);
        }
    }
}
