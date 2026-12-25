package Game;

import Blocks.*;
import Entities.Ball;
import PowerUps.*;

public class BlockRemover implements HitListen {

    private GameLevel game;

    public BlockRemover(GameLevel game) {
        this.game = game;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {

        if (!beingHit.isInGame()) return;

        // ✅ לא מוחקים אם עדיין יש HitPoints (כלומר UNBREAKABLE שעדיין לא נשבר)
        if (beingHit.getHitPoints() > 0) {
            return;
        }
        // 1) הסרה פיזית
        beingHit.removeFromGame(game);

        // 2) עדכון objective count בצורה בטוחה
        game.removeObjectiveBlock(beingHit);

        // 3) Drop רק אם באמת נשבר
        BlockDropConfig drops = game.getLevelInfo().getDropConfig();
        PowerUpType rolled = drops.rollFor(beingHit.getType());
        if (rolled != null && beingHit.getCollisionRectangle() != null) {
            PowerUp pu = PowerUpFactory.create(rolled, beingHit.getCollisionRectangle().getCenter(), game);
            game.spawnPowerUp(pu);
        }
    }

}
