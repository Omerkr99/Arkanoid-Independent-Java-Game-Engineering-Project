package PowerUps;

import Game.*;

public class PowerUp_LaserPaddle extends PowerUp {

    public PowerUp_LaserPaddle(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/laser_icon.png");
        this.duration = 3; // 10 שניות לייזר
    }

    @Override
    public void applyStartEffect(GameLevel game) {
        game.getEntities().getPaddle().enableLaserMode();
    }

    @Override
    public void applyEndEffect(GameLevel game) {
        game.getEntities().getPaddle().disableLaserMode();
    }
}
