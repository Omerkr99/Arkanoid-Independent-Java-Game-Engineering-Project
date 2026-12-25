package PowerUps;

import Boss.DamageSource;
import Game.*;
import Entities.*;
import Sounds.SoundSystem;
import Sounds.Sounds;

public class PowerUp_FireBall extends PowerUp {

    private static final int FIRE_DURATION_SECONDS = 8;

    public PowerUp_FireBall(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/fire_powerup.png");
    }

    @Override
    public void applyStartEffect(GameLevel game) {
        int frames = FIRE_DURATION_SECONDS * 60;
        SoundSystem.play(Sounds.Fire);
        for (Ball ball : game.getEntities().getBalls()) {
            ball.setDamageSource(DamageSource.FIRE);
            game.applyFireEffect(ball, frames);
        }
    }

    @Override
    public void applyEndEffect(GameLevel game) {
        for (Ball ball : game.getEntities().getBalls()) {
            ball.setDamageSource(DamageSource.NORMAL);
        }
    }
}
