package Screens;

import Levels.LevelInformation;
import Engine.DrawSurface;
import Engine.GUI;
import Engine.KeyboardSensor;
import Engine.Sleeper;

import java.util.List;
import Engine.Colors;
import javafx.scene.paint.Color;

public class LevelSelectScreen {

    private final GUI gui;
    private final KeyboardSensor keyboard;
    private final Sleeper sleeper = new Sleeper();
    private final List<LevelInformation> levels;

    private int selectedIndex = 0;
    private boolean done = false;
    private int result = -1;

    public LevelSelectScreen(GUI gui, List<LevelInformation> levels) {
        this.gui = gui;
        this.keyboard = gui.getKeyboardSensor();
        this.levels = levels;
    }

    public int showAndGetIndex() {

        // 🧹 ניקוי קלט בכניסה
        clearKeys();

        while (!done) {

            DrawSurface d = gui.getDrawSurface();
            int w = d.getWidth();
            int h = d.getHeight();

            // רקע
            d.setColor(Color.BLACK);
            d.fillRectangle(0, 0, w, h);

            // כותרת
            d.setColor(Color.WHITE);
            d.drawText(w / 2 - 80, 60, "SELECT LEVEL", 28);

            // רשימה
            for (int i = 0; i < levels.size(); i++) {
                int y = 120 + i * 40;

                if (i == selectedIndex) {
                    d.setColor(Color.YELLOW);
                    d.drawText(100, y, "> " + levels.get(i).levelName(), 22);
                } else {
                    d.setColor(Colors.LIGHT_GRAY);
                    d.drawText(100, y, levels.get(i).levelName(), 20);
                }
            }

            gui.show(d);
            sleeper.sleepFor(16);

            // קלט
            if (keyboard.isPressed(KeyboardSensor.UP_KEY)) {
                selectedIndex = Math.max(0, selectedIndex - 1);
                waitForRelease(KeyboardSensor.UP_KEY);
            }

            if (keyboard.isPressed(KeyboardSensor.DOWN_KEY)) {
                selectedIndex = Math.min(levels.size() - 1, selectedIndex + 1);
                waitForRelease(KeyboardSensor.DOWN_KEY);
            }

            if (keyboard.isPressed(KeyboardSensor.ENTER_KEY)
                    || keyboard.isPressed(KeyboardSensor.SPACE_KEY)) {

                waitForRelease(KeyboardSensor.ENTER_KEY);
                waitForRelease(KeyboardSensor.SPACE_KEY);

                result = selectedIndex;
                done = true;
            }

            if (keyboard.isPressed(KeyboardSensor.RETURN_KEY)) {
                waitForRelease(KeyboardSensor.RETURN_KEY);
                result = -1;
                done = true;
            }
        }

        return result;
    }

    private void waitForRelease(String key) {
        while (keyboard.isPressed(key)) {
            sleeper.sleepFor(10);
        }
    }

    private void clearKeys() {
        while (keyboard.isPressed(KeyboardSensor.ENTER_KEY)
                || keyboard.isPressed(KeyboardSensor.SPACE_KEY)
                || keyboard.isPressed(KeyboardSensor.UP_KEY)
                || keyboard.isPressed(KeyboardSensor.DOWN_KEY)) {
            sleeper.sleepFor(10);
        }
    }
}
