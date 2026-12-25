package Screens;

import Sounds.*;
import Engine.DrawSurface;
import Engine.KeyboardSensor;
import Engine.GUI;
import Engine.Sleeper;
import javafx.scene.paint.Color;


public class NameInputScreen {

    private final GUI gui;
    private final KeyboardSensor keyboard;
    private StringBuilder name = new StringBuilder();
    private static final int MAX_LEN = 10;

    public NameInputScreen(GUI gui) {
        this.gui = gui;
        this.keyboard = gui.getKeyboardSensor();
        SoundIcon.loadIcons();
    }

    public String showAndGetName() {

        Sleeper sleeper = new Sleeper();
        boolean enterPrev = false;
        boolean backPrev = false;

        while (true) {
            DrawSurface d = gui.getDrawSurface();

            d.setColor(Color.BLACK);
            d.fillRectangle(0, 0, d.getWidth(), d.getHeight());

            d.setColor(Color.WHITE);
            d.drawText(180, 180, "ENTER YOUR NAME", 36);

            d.setColor(Color.YELLOW);
            d.drawText(200, 260, name.toString() + "_", 32);
            d.setColor(Color.GRAY);
            d.drawText(160, 340, "A-Z 0-9 | BACKSPACE | ENTER", 20);
            gui.show(d);

            //==============typing=================
            for (char c = 'A'; c <= 'Z'; c++) {
                if (keyboard.isPressed(String.valueOf(c)) && name.length() < MAX_LEN) {
                    SoundSystem.play(Sounds.TYPE_HARD);
                    appendOnce(c);
                }
            }
            for (char c = '0'; c <= '9'; c++) {
                if (keyboard.isPressed(String.valueOf(c)) && name.length() < MAX_LEN) {
                    SoundSystem.play(Sounds.TYPE_SOFT);
                    appendOnce(c);
                }
            }
            // BACKSPACE
            boolean back = keyboard.isPressed(KeyboardSensor.LEFT_KEY);
            if (back && !backPrev && name.length() > 0) {
                SoundSystem.play(Sounds.BACKSPACE_SOFT);
                name.deleteCharAt(name.length() - 1);
            }
            // ENTER
            boolean enter = keyboard.isPressed(KeyboardSensor.ENTER_KEY);
            if (enter && !enterPrev && name.length() > 0) {
                SoundSystem.play(Sounds.ENTER_HARD);
                return name.toString();
            }
            backPrev = back;
            enterPrev = enter;
            sleeper.sleepFor(1000 / 60);
        }
    }

    // מונע ריפיט מהיר
    private long lastTypeTime = 0;

    private void appendOnce(char c) {
        long now = System.currentTimeMillis();
        if (now - lastTypeTime > 150) {
            name.append(c);
            lastTypeTime = now;
        }
    }
}
