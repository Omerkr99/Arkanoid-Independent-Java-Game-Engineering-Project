package Blocks;
import Game.Rectangle;
import Game.*;
import Entities.Ball;
import Engine.DrawSurface;

public class InvisibleDeathBlock extends Block {

    public InvisibleDeathBlock(Rectangle rect) {
        super(rect, 0,6,false);

    }
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {

        notifyHitListeners(hitter);;
        return currentVelocity;
    }
    @Override
    public void drawOn(DrawSurface d) {

    }

}