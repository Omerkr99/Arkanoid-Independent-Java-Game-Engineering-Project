package Effects;

import Entities.Paddle;
import Engine.DrawSurface;

public interface PaddleDeathAnimation {
    void start(Paddle paddle);
    void timePassed();
    void drawOn(DrawSurface d);
    boolean isFinished();
}
