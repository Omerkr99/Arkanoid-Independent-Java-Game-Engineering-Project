package Effects;

import Engine.DrawSurface;
import Game.Velocity;
import Engine.Colors;
import javafx.scene.paint.Color;

public class TrailEffect extends TemporalEffect {

    private final double baseX, baseY;
    private final double dx, dy;
    private final int startRadius;
    private final Color baseColor;

    public TrailEffect(int x, int y, int r, Color color, Velocity v) {
        super(18);

        this.baseX = x;
        this.baseY = y;

        // נורמליזציה של הווקטור
        double len = Math.sqrt(v.getDx()*v.getDx() + v.getDy()*v.getDy());
        if (len == 0) {
            this.dx = 0;
            this.dy = 0;
        } else {
            this.dx = v.getDx() / len;
            this.dy = v.getDy() / len;
        }

        this.startRadius = r;
        this.baseColor = color;
    }

    @Override
    public void drawOn(DrawSurface d) {

        double t = 1.0 - (double) getLife() / getMaxLife(); // 0 → 1

        // כמה רחוק למשוך אחורה (פיקסלים)
        double distance = t * 12;

        double x = baseX - dx * distance;
        double y = baseY - dy * distance;

        int radius = Math.max(1, (int)(startRadius * (1.0 - t)));

        int fade = Math.max(0, 255 - (int)(220 * t));

        Color faded = Color.rgb(
                Math.min(Colors.toByte(baseColor.getRed()), fade),
                Math.min(Colors.toByte(baseColor.getGreen()), fade),
                Math.min(Colors.toByte(baseColor.getBlue()), fade)
        );

        d.setColor(faded);
        d.fillCircle((int)x, (int)y, radius);
    }
}
