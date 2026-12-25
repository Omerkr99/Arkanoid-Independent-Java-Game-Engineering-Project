package Blocks;
import Sounds.*;
import Entities.Ball;
import Game.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class WallBlock extends Block {

    public WallBlock(Rectangle rect, int hitPoints, int type) {
        super(rect, hitPoints, type,false);
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        SoundSystem.play(Sounds.WALL_HIT);
        return super.hit(hitter, collisionPoint, currentVelocity);
    }

    @Override
    public void drawOn(DrawSurface d) {
        this.color = Color.BLACK;
        super.drawOn(d);
    }
}
