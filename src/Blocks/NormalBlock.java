package Blocks;
import Entities.Ball;
import Game.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import Sounds.*;
import javafx.scene.paint.Color;
public class NormalBlock extends Block {
    public NormalBlock(Rectangle rect) {

        super(rect, 5,1,false);
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity)
    {
        playSound();
        return super.hit(hitter,collisionPoint,currentVelocity);
    }
    @Override
    public void drawOn(DrawSurface d) {
        this.color=Color.GRAY;
        super.drawOn(d);
    }
    public void playSound()
    {
        SoundSystem.play(Sounds.BALL_BOUNCE);
    }


}
