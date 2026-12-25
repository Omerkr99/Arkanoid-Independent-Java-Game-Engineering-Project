package PowerUps;

import Game.*;
import Entities.*;

public class PowerUp_FastBall extends PowerUp {

    private static final int FAST_DURATION_SECONDS = 8;
    private static final double SPEED_FACTOR = 1.4;

    public PowerUp_FastBall(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/fast_ball_icon.png");
        this.duration = FAST_DURATION_SECONDS;
    }

    @Override
    public void applyStartEffect(GameLevel game) {
        for (Ball ball : game.getEntities().getBalls()) {
            //להשאיר לעתיד
        }
    }

    @Override
    public void applyEndEffect(GameLevel game) {
        // ❌ לא עושים כלום
        // הדקורטור מסתיים לבד
    }
}
