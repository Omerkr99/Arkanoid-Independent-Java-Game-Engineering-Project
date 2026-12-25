package PowerUps;
import Game.*;
import Blocks.*;

public class PowerUp_Shield extends PowerUp {

    private Block shield;

    public PowerUp_Shield(Rectangle rect, GameLevel game) {
        super(rect, game, "/PowerUps/shield_icon.png");
        this.duration = 10;
    }

    @Override
    public void applyStartEffect(GameLevel game) {
        shield = new Block(new Rectangle(new Point(0, 580), 800, 10), 1, 9,false);
        shield.setColorByType(9);
        shield.addToGame(game);
        game.getEntities().addBlock(shield);
    }

    @Override
    public void applyEndEffect(GameLevel game) {
        if (shield != null) {
            game.removeCollidable(shield);
            game.removeSprite(shield);
            game.getEntities().removeBlock(shield);
        }
    }
}
