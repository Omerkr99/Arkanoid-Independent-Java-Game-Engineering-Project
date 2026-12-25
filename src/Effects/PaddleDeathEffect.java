package Effects;

import Entities.Paddle;
import Engine.DrawSurface;

public abstract class PaddleDeathEffect extends TemporalEffect {

    protected Paddle paddle;

    public PaddleDeathEffect(int life, Paddle paddle) {
        super(life);
        this.paddle = paddle;
    }

    public abstract void drawOn(DrawSurface d);
}
