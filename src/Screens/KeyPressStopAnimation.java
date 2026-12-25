package Screens;

import Game.Animation;
import Engine.DrawSurface;
import Engine.KeyboardSensor;

public class KeyPressStopAnimation implements Animation {

    private KeyboardSensor keyboard;
    private String key;
    private Animation animation;
    private boolean stop = false;
    private boolean alreadyPressed = true;

    public KeyPressStopAnimation(KeyboardSensor keyboard, String key, Animation animation) {
        this.keyboard = keyboard;
        this.key = key;
        this.animation = animation;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        animation.doOneFrame(d);

        if (keyboard.isPressed(key)) {
            if (!alreadyPressed) {
                stop = true;
            }
        } else {
            alreadyPressed = false;
        }
    }
    @Override
    public boolean shouldStop() {
        return stop;
    }
}
