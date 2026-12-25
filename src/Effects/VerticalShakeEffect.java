package Effects;
import Game.GameLevel;
import Game.Sprite;
import Engine.DrawSurface;

public class VerticalShakeEffect implements Sprite {

    private final GameLevel game;
    private int timer = 30;
    private int offset = 0;

    public VerticalShakeEffect(GameLevel game) {
        this.game = game;
    }

    @Override
    public void timePassed() {
        offset = (timer % 2 == 0) ? -6 : 6;
        game.setGlobalYOffset(offset);

        timer--;
        if (timer <= 0) {
            game.setGlobalYOffset(0);
            game.removeSprite(this);
        }
    }

    @Override
    public void drawOn(DrawSurface d) {
        // לא מצייר כלום – רק מזיז את העולם
    }
}

