package PowerUps;

import Game.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PowerUpManager {

    private final GameLevel game;
    private final List<ActivePowerUp> activePowerUps = new ArrayList<>();

    public PowerUpManager(GameLevel game) {
        this.game = game;
    }

    // מייצג PowerUp פעיל + הטיימר שלו
    private static class ActivePowerUp {
        PowerUp powerUp;
        double timeLeft;

        ActivePowerUp(PowerUp p) {
            this.powerUp = p;
            this.timeLeft = p.getDuration();
        }
    }

    /** הפעלה של פאוואראפ */
    public void activate(PowerUp p) {
        p.applyStartEffect(game);
        activePowerUps.add(new ActivePowerUp(p));
    }

    /** עדכון כל פאוואראפים בכל frame */
    public void update(double dt) {
        Iterator<ActivePowerUp> it = activePowerUps.iterator();

        while (it.hasNext()) {
            ActivePowerUp ap = it.next();
            ap.timeLeft -= dt;

            if (ap.timeLeft <= 0) {
                ap.powerUp.applyEndEffect(game);
                it.remove();
            }
        }
    }
    public PowerUp createRandomBossPowerUp(double x, double y) {

        double r = Math.random();
        if (r < 0.33) {return new PowerUp_FireBall(new Rectangle(new Point(x, y), 30, 30), game);
        }
        if (r < 0.66) {
            return new PowerUp_LaserPaddle(new Rectangle(new Point(x, y), 30, 30), game);
        }
        return new PowerUp_MultiBall(new Rectangle(new Point(x, y), 30, 30), game);
    }

}
