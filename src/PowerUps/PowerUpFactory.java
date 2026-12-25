package PowerUps;

import Game.*;
import Game.Point;

public class PowerUpFactory {

    public static PowerUp create(PowerUpType type, Point position, GameLevel game) {

        Rectangle rect = new Rectangle(position, 30, 30);

        switch (type) {

            case EXPAND_PADDLE:
                return new ExpandPaddlePowerUp(rect, game);

            case SHRINK_PADDLE:
                return new PowerUp_ShrinkPaddle(rect, game);

            case LASER:
                return new PowerUp_LaserPaddle(rect, game);

            case MULTIBALL:
                return new PowerUp_MultiBall(rect, game);

            case FASTBALL:
                return new PowerUp_FastBall(rect,game);

            case EXTRA_LIFE:
                return new PowerUp_ExtraLife(rect, game);

            case FIREBALL:
                return new PowerUp_FireBall(rect, game);
            case SHIELD:
                return new PowerUp_Shield(rect,game);
            default:
                return null;
        }
    }

    // יצירה לפי מספר מזהה
    public static PowerUp create(int id, Point position, GameLevel game) {
        PowerUpType type = PowerUpType.fromId(id);
        if (type == null) return null;
        return create(type, position, game);
    }
}
