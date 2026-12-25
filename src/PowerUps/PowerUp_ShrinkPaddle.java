package PowerUps;
import Game.*;
import Game.Rectangle;
import Entities.Paddle;
public class PowerUp_ShrinkPaddle extends PowerUp {
    public PowerUp_ShrinkPaddle(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/shrink_paddle_icon.png");
        this.duration = 10;  // כמה זמן האפקט יחזיק
    }
    @Override
    public void applyStartEffect(GameLevel game) {
        Paddle pad = game.getEntities().getPaddle();
        pad.shrink();    // פעולה חדשה שאתה תוסיף בפדל
    }
    @Override
    public void applyEndEffect(GameLevel game) {
        Paddle pad = game.getEntities().getPaddle();
        pad.restoreSize();   // מחזיר לגודל המקורי
    }
}
