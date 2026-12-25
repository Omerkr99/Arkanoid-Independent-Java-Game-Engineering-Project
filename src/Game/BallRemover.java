package Game;

import Blocks.*;
import Entities.Ball;

public class BallRemover implements HitListen {

    private GameLevel game;

    public BallRemover(GameLevel game) {
        this.game = game;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {

        // הסרה בלבד – בלי לוגיקה נוספת
        hitter.removeFromGame(game);
        game.getEntities().removeBall(hitter);
    }
}
