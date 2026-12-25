package Blocks;
import Entities.Ball;
import Game.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import Sounds.*;
import Engine.Colors;
import javafx.scene.paint.Color;
public class BonusBlock extends Block {
    public BonusBlock(Rectangle rect) {
        super(rect, 20,3,false);
    }
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        playSound();
        return super.hit(hitter,collisionPoint,currentVelocity);
    }
    @Override
    public void drawOn(DrawSurface d) {
        this.color=Color.YELLOW;
        super.drawOn(d);
        Rectangle r = getCollisionRectangle();
        int x = (int) r.getUpperLeft().getX();
        int y = (int) r.getUpperLeft().getY();
        int w = (int) r.getWidth();
        int h = (int) r.getHeight();
        d.setColor(Colors.ORANGE);
        d.drawLine(x + w/2, y + 5, x + w/2, y + h - 5);
        d.drawLine(x + 5, y + h/2, x + w - 5, y + h/2);
    }
    @Override
    public int scoreForHit() {
        return this.getHitPoints();
    }

    public void playSound()
    {
        SoundSystem.play(Sounds.POWERUP);
    }
}
