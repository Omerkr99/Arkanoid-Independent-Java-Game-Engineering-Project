package PowerUps;

import Game.*;
import Entities.*;
import javafx.scene.paint.Color;

public class PowerUp_MultiBall extends PowerUp {
    public PowerUp_MultiBall(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/multi_ball_icon.png");
        this.duration = 0; // אין אפקט מתמשך — מיידי
    }
    @Override
    public void applyStartEffect(GameLevel game) {
        if(game.getEntities().getBalls()==null)
        {
            return;
        }
        Ball original = game.getEntities().getBalls().get(0);
        for (int i = 0; i < 2; i++) {
            Ball b = new Ball(original.getCenter(), 7, Color.WHITE);
            b.setVelocity(original.getVelocity().shiftAngle((i == 0) ? -20 : 20));
            b.setEnvironment(game.getEnvironment());
            game.addSprite(b);
            game.getEntities().addBall(b);
        }
    }
    @Override
    public void applyEndEffect(GameLevel game) {
        // אין מה להחזיר — זה אפקט מיידי
    }
}
