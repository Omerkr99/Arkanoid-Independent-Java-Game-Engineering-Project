package PowerUps;

import Game.*;

public class ExpandPaddlePowerUp extends PowerUp {

    public ExpandPaddlePowerUp(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/expand_paddle_icon.png");
        this.duration = 10;
    }

    @Override
    public void applyStartEffect(GameLevel game) {
        game.getEntities().getPaddle().expand(1.4);
    }

    @Override
    public void applyEndEffect(GameLevel game) {
        game.getEntities().getPaddle().restoreSize();
    }
}
