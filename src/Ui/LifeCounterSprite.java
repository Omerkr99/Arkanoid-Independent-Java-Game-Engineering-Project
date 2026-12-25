package Ui;
import Fonts.PixelFont;
import Game.Counter;
import Game.GameLevel;
import Game.Rectangle;
import Game.Sprite;
import Engine.DrawSurface;
import Sounds.*;
import Sounds.Sounds;
import javafx.scene.paint.Color;

public class LifeCounterSprite implements Sprite {

    private boolean panicSoundPlaying = false;
    private Counter lives;
    private Rectangle rect;
    private int pulseFrames = 0;
    private static final int PULSE_DURATION = 36; // יותר ארוך וחלק

    // =========================
    // Pixel Heart Matrix
    // 0 = transparent
    // 1 = red fill
    // 2 = black outline
    // =========================
    private static final int[][] HEART_MATRIX = {
            {0,2,2,0,0,2,2,0},
            {2,1,1,2,2,1,1,2},
            {2,1,1,1,1,1,1,2},
            {0,2,1,1,1,1,2,0},
            {0,0,2,1,1,2,0,0},
            {0,0,0,2,2,0,0,0}
    };

    public LifeCounterSprite(Counter lives, Rectangle rect) {
        this.lives = lives;
        this.rect = rect;
    }

    @Override
    public void drawOn(DrawSurface d) {

        int x = (int) rect.getUpperLeft().getX();
        int y = (int) rect.getUpperLeft().getY();
        int width  = (int) rect.getWidth();
        int height = (int) rect.getHeight();

        d.setColor(Color.RED);
        for (int i = 0; i < width; i += 6) {
            d.drawLine(x + i, y, x + i + 3, y);
            d.drawLine(x + i, y + height, x + i + 3, y + height);
        }
        for (int i = 0; i < height; i += 6) {
            d.drawLine(x, y + i, x, y + i + 3);
            d.drawLine(x + width, y + i, x + width, y + i + 3);
        }

        d.setColor(Color.WHITE);
        d.fillRectangle(x + 1, y + 1, width - 1, height - 1);

        Color labelColor = Color.BLACK;
        if (lives.getValue() == 1 && (System.currentTimeMillis() / 150) % 2 == 0) {
            labelColor = Color.RED;
        }
        PixelFont.drawText(d, x + 10, y + height / 2 - 8, "LIVES", 2, labelColor);

        double pulseScale = 1.0;

        if (pulseFrames > 0) {
            double t = pulseFrames / (double) PULSE_DURATION;
            pulseScale += 0.35 * Math.sin(t * Math.PI);
        }

        if (lives.getValue() == 1) {
            pulseScale += 0.25 * Math.sin(System.currentTimeMillis() / 120.0) + 0.08 * Math.sin(System.currentTimeMillis() / 40.0);
        }

        // גודל הלב 3>
        int basePixelSize = 4;
        int pixelSize = Math.max(1, (int)(basePixelSize * pulseScale));

        int heartPixelWidth  = HEART_MATRIX[0].length * pixelSize;
        int heartPixelHeight = HEART_MATRIX.length * pixelSize;

        //===========מקבע הלב...ליטרלי=============
        int heartCenterY = y + height / 2;
        int heartCenterX = x + width - 35;

        int spacing = heartPixelWidth + 10;

        for (int i = 0; i < lives.getValue(); i++) {

            int cx = heartCenterX - i * spacing;

            // חישוב פינה עליונה־שמאלית מתוך מרכז
            int drawX = cx - heartPixelWidth / 2;
            int drawY = heartCenterY - heartPixelHeight / 2;

            drawPixelHeart(d, drawX, drawY, pixelSize);
        }

    }
    @Override
    public void timePassed() {
        if (pulseFrames > 0) {
            pulseFrames--;
        }
        if (lives.getValue() == 1 && !panicSoundPlaying) {
            SoundSystem.loop(Sounds.HEARTBEAT_PANIC);
            panicSoundPlaying = true;
        }
        if (lives.getValue() > 1 && panicSoundPlaying || lives.getValue()==0) {
            SoundSystem.stop(Sounds.HEARTBEAT_PANIC);
            panicSoundPlaying = false;
        }
        if (lives.getValue()==0)
        {
            SoundSystem.stop(Sounds.HEARTBEAT_PANIC);
        }
    }

    // נקרא כשחיים יורדים
    public void pulse() {
        SoundSystem.play(Sounds.HEARTBEAT_NORMAL);
        pulseFrames = PULSE_DURATION;
    }

    //Heart
    private void drawPixelHeart(DrawSurface d, int x, int y, int pixelSize) {

        for (int row = 0; row < HEART_MATRIX.length; row++) {
            for (int col = 0; col < HEART_MATRIX[row].length; col++) {

                int cell = HEART_MATRIX[row][col];
                if (cell == 0) continue;

                if (cell == 1) {
                    d.setColor(Color.RED);
                } else {
                    d.setColor(Color.BLACK);
                }
                d.fillRectangle(x + col * pixelSize, y + row * pixelSize, pixelSize, pixelSize);
            }
        }
    }

    public void addToGameLevel(GameLevel g) {
        g.addSprite(this);
    }
}
