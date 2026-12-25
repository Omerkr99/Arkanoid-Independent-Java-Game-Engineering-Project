package Ui;

import Engine.DrawSurface;
import Engine.GUI;
import Engine.KeyboardSensor;
import Engine.Sleeper;
import javafx.scene.paint.Color;


public class Menu {

    public static final int START = 0;
    public static final int LEVEL_SELECT = 1;
    public static final int INSTRUCTIONS = 3;
    public static final int EXIT = 4;
    public static final int LEADERBOARD =2;

    private final GUI gui;
    private final KeyboardSensor keyboard;

    public Menu(GUI gui) {
        this.gui = gui;
        this.keyboard = gui.getKeyboardSensor();
    }

    public int show() {

        Sleeper sleeper = new Sleeper();
        int selected = 0; // 0..3
        boolean upPrev = false, downPrev = false, enterPrev = false;

        while (true) {
            DrawSurface d = gui.getDrawSurface();

            d.setColor(Color.BLACK);
            d.fillRectangle(0, 0, d.getWidth(), d.getHeight());

            d.setColor(Color.WHITE);
            d.drawText(220, 160, "MY GAME", 60);

            d.setColor(selected == START ? Color.YELLOW : Color.WHITE);
            d.drawText(240, 270, "START CAMPAIGN", 36);

            d.setColor(selected == LEVEL_SELECT ? Color.YELLOW : Color.WHITE);
            d.drawText(240, 320, "LEVEL SELECT", 36);

            d.setColor(selected == LEADERBOARD ? Color.YELLOW : Color.WHITE);
            d.drawText(240, 370, "LEADERBOARD", 36);

            d.setColor(selected == INSTRUCTIONS ? Color.YELLOW : Color.WHITE);
            d.drawText(240, 420, "RULES / HELP", 36);

            d.setColor(selected == EXIT ? Color.YELLOW : Color.WHITE);
            d.drawText(240, 470, "EXIT", 36);

            d.setColor(Color.GRAY);
            d.drawText(140, 520, "Use UP/DOWN and ENTER", 24);

            gui.show(d);

            boolean up = keyboard.isPressed(KeyboardSensor.UP_KEY);
            boolean down = keyboard.isPressed(KeyboardSensor.DOWN_KEY);
            boolean enter = keyboard.isPressed(KeyboardSensor.ENTER_KEY);

            if (up && !upPrev) selected = (selected + 4) % 5;
            if (down && !downPrev) selected = (selected + 1) % 5;

            if (enter && !enterPrev) {
                return selected;
            }

            upPrev = up;
            downPrev = down;
            enterPrev = enter;

            sleeper.sleepFor(1000 / 60);
        }
    }
}
