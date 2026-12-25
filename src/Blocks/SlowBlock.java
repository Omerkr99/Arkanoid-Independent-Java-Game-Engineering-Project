package Blocks;

import Game.*;
import Entities.Ball;
import Sounds.*;
import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class SlowBlock extends Block {

    private static final int SLOW_DURATION_SECONDS = 10;
    private static final double SLOW_FACTOR = 0.5;

    public SlowBlock(Rectangle rect) {
        super(rect, 0, 4, false);
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        playSound();
            hitter.applySlow(10 * 60, 0.5); // 10 שניות
            return super.hit(hitter, collisionPoint, currentVelocity);
    }


    @Override
    public void drawOn(DrawSurface d) {
        super.drawOn(d);

        Rectangle r = getCollisionRectangle();
        int x = (int) r.getUpperLeft().getX();
        int y = (int) r.getUpperLeft().getY();
        int w = (int) r.getWidth();
        int h = (int) r.getHeight();

        d.setColor(Color.WHITE);
        d.drawLine(x + 5, y + h / 2, x + w / 2, y + h / 2);
        d.drawLine(x + 5, y + h / 2, x + 15, y + h / 2 - 5);
        d.drawLine(x + 5, y + h / 2, x + 15, y + h / 2 + 5);
    }

    @Override
    public int scoreForHit() {
        return getHitPoints();
    }
    public void playSound()
    {
        SoundSystem.play(Sounds.FREEZE);
    }
}
