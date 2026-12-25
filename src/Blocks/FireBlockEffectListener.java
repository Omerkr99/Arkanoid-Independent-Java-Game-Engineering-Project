package Blocks;
import Effects.BlockBurnEffect;
import Game.*;
import Entities.Ball;

public class FireBlockEffectListener implements HitListen {

    private final GameLevel game;

    public FireBlockEffectListener(GameLevel game) {
        this.game = game;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {

        // 🔥 רק אם הכדור באש
        if (!hitter.isFireActive()) {
            return;
        }

        // 🔴 רק אם זו הפגיעה האחרונה
        if (beingHit.getHitPoints() == 1) {
            game.getAnimations().addEffect(new BlockBurnEffect(beingHit.getCollisionRectangle()));
        }
    }
}
