package Blocks;
import Game.Rectangle;
import Game.*;
import Entities.Ball;
import Sounds.Sounds;
import Engine.DrawSurface;
import Sounds.*;
import javafx.scene.paint.Color;
public class DeathBlock extends Block {

    public DeathBlock(Rectangle rect) {
        super(rect, 0,6,false);
    }
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        notifyHitListeners(hitter);
        playSound();
      return currentVelocity;
    }

    @Override
    public void drawOn(DrawSurface d) {
            super.drawOn(d);
            Rectangle r = getCollisionRectangle();

            int x = (int) r.getUpperLeft().getX();
            int y = (int) r.getUpperLeft().getY();
            int w = (int) r.getWidth();
            int h = (int) r.getHeight();

            int cx = x + w / 2;
            int cy = y + h / 2;

            d.setColor(Color.WHITE);
            d.fillCircle(cx, cy, h / 5);

            d.setColor(Color.BLACK);
            d.fillCircle(cx - h / 10, cy - h / 15, h / 20);
            d.fillCircle(cx + h / 10, cy - h / 15, h / 20);

            d.drawLine(cx - h / 10, cy + h / 10, cx + h / 10, cy + h / 10);

    }
    @Override
    public int scoreForHit()//explosion effect
    {
        return 10;
    }
    public void playSound()
    {
        SoundSystem.play(Sounds.LIFE_LOST);
    }
}