package Effects;

import Game.GameLevel;
import Game.Sprite;

public class ScreenShakeEffect implements Sprite {

    private final GameLevel game;
    private int timer = 30;   // כמה פריימים
    private int strength = 6;

    public ScreenShakeEffect(GameLevel game) {
        this.game = game;
    }

    @Override
    public void timePassed() {
        timer--;

        int dx = (int)(Math.random() * strength * 2 - strength);
        int dy = (int)(Math.random() * strength * 2 - strength);

        game.setGlobalOffset(dx, dy);

        if (timer <= 0) {
            game.setGlobalOffset(0, 0); // 🔒 חובה!
            game.removeSprite(this);
        }
    }

    @Override
    public void drawOn(Engine.DrawSurface d) {
        // לא מצייר כלום – רק מזיז
    }
}
