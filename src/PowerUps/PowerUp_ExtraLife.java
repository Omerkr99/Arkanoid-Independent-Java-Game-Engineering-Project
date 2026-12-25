package PowerUps;

import Game.*;

public class PowerUp_ExtraLife extends PowerUp {

    public PowerUp_ExtraLife(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/extra_life_icon.png");
        this.duration = 0;
    }
    @Override
    public void applyStartEffect(GameLevel game) {
        game.getRemainingBalls().increase(1);
    }
    @Override
    public void applyEndEffect(GameLevel game) {
        // אין אפקט מתמשך
    }
}