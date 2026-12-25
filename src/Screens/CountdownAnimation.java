package Screens;

import Game.Animation;
import Game.SpriteCollection;
import Sounds.SoundSystem;
import Sounds.Sounds;
import Engine.DrawSurface;
import javafx.scene.paint.Color;


public class  CountdownAnimation implements Animation {

    private SpriteCollection gameScreen;
    private int countFrom;

    private int framesPassed = 0;
    private int framesPerNumber;
    private int totalFrames;

    private boolean stop = false;
    private int lastNumber = Integer.MIN_VALUE;

    private static final int FPS = 60;

    public CountdownAnimation(double numOfSeconds, int countFrom, SpriteCollection gameScreen) {
        this.gameScreen = gameScreen;
        this.countFrom = countFrom;
        this.framesPerNumber = (int) ((numOfSeconds * FPS) / countFrom);
        this.totalFrames = framesPerNumber * (countFrom + 1);
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        gameScreen.drawAllOn(d);
        d.setColor(Color.WHITE);
        int currentNumber = countFrom - (framesPassed / framesPerNumber);
        if (currentNumber != lastNumber) {
            if (currentNumber > 0) {
                SoundSystem.play(Sounds.Count);
            } else {
                SoundSystem.play(Sounds.GO);
            }
            lastNumber = currentNumber;
        }
        if (currentNumber > 0) {d.drawText(d.getWidth() / 2 - 20, d.getHeight() / 2, String.valueOf(currentNumber), 50);
        } else {
            d.drawText(d.getWidth() / 2 - 40, d.getHeight() / 2, "GO!", 50);
        }
        framesPassed++;
        if (framesPassed >= totalFrames) {
            stop = true;
        }
    }

    @Override
    public boolean shouldStop() {
        return stop;
    }
}
