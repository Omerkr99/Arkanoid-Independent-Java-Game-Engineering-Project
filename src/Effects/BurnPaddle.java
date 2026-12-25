package Effects;

import Entities.Paddle;
import Game.Rectangle;
import Sounds.SoundSystem;
import Sounds.Sounds;
import Engine.DrawSurface;
import javafx.scene.paint.Color;


public class BurnPaddle implements PaddleDeathAnimation {

    private Paddle paddle;
    private int frames = 45;

    @Override
    public void start(Paddle paddle) {
        this.paddle = paddle;
        SoundSystem.play(Sounds.BOSS_BEAM_FIRE);
    }

    @Override
    public void timePassed() {
        frames--;
    }

    @Override
    public void drawOn(DrawSurface d) {
        Rectangle r = paddle.getCollisionRectangle();

        int x = (int) r.getUpperLeft().getX();
        int y = (int) r.getUpperLeft().getY();
        int w = (int) r.getWidth();
        int h = (int) r.getHeight();

        d.setColor(Color.rgb(255, 100, 0));
        d.fillRectangle(x, y, w, h);

        // להבות / חלקיקים
        d.setColor(Color.YELLOW);
        d.drawLine(x, y, x + w, y + h);
    }

    @Override
    public boolean isFinished() {
        return frames <= 0;
    }
}
