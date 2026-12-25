package Effects;

import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class SlowEndEffect extends TemporalEffect {

    private final int x;
    private final int y;

    public SlowEndEffect(int x, int y) {
        super(30); // ~0.5 שניה ב־60FPS
        this.x = x;
        this.y = y;
    }

    @Override
    public void drawOn(DrawSurface d) {

        // רדיוס גדל עם הזמן → תחושת "שחרור"
        int radius = 4 + getLife() / 2;

        d.setColor(Color.CYAN);
        d.drawCircle(x, y, radius);
    }
}
