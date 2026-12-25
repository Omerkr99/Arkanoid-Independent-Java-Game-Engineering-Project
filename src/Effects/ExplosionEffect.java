package Effects;

import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class ExplosionEffect extends TemporalEffect {

    private double x, y;
    private int size;

    public ExplosionEffect(double x, double y) {
        super(20); // רץ 20 פריימים
        this.x = x;
        this.y = y;
        this.size = 10;
    }

    @Override
    public void timePassed() {
        super.timePassed();
        size += 2;   // גדילה הדרגתית
    }

    @Override
    public void drawOn(DrawSurface d) {
        // צבע "אש" חזק
        d.setColor(Color.rgb(255, 120, 20));
        d.fillCircle((int)x, (int)y, size);

        d.setColor(Color.rgb(255, 200, 40));
        d.fillCircle((int)x, (int)y, (int)(size * 0.7));
    }
}
