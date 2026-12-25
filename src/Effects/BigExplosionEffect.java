package Effects;

import Game.Point;
import Game.Sprite;
import Engine.DrawSurface;
import Engine.Colors;
import javafx.scene.paint.Color;


public class BigExplosionEffect implements Sprite {

    private int timer = 40;
    private int x, y;

    public BigExplosionEffect(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void timePassed() {
        timer--;
    }

    @Override
    public void drawOn(DrawSurface d) {
        if (timer <= 0) return;
        int radius = (40 - timer) * 4;
        d.setColor(Colors.ORANGE);
        d.fillCircle(this.x, this.y, radius);
        d.setColor(Color.RED);
        d.drawCircle(this.x, this.y, radius);
    }
}
