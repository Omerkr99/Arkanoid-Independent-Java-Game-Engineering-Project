package Effects;

import Engine.DrawSurface;
import Game.Velocity;
import javafx.scene.paint.Color;

public class FireParticle extends TemporalEffect {

    private final double baseX, baseY;
    private final double dx, dy;
    private final int startRadius;
    private final Color baseColor;

    public FireParticle(int x, int y, Velocity v) {
        super(20);

        this.baseX = x;
        this.baseY = y;

        // נורמליזציה של הווקטור (כיוון בלבד)
        double len = Math.sqrt(v.getDx() * v.getDx() + v.getDy() * v.getDy());
        if (len == 0) {
            this.dx = 0;
            this.dy = 0;
        } else {
            this.dx = v.getDx() / len;
            this.dy = v.getDy() / len;
        }

        this.startRadius = 4;
        this.baseColor = Color.rgb(255, 140, 0); // כתום־אש
    }

    @Override
    public void drawOn(DrawSurface d) {

        double t = 1.0 - (double) getLife() / getMaxLife(); // 0 → 1

        // אש נמשכת יותר משובל
        double distance = t * 16;

        // תזוזה אחורה + רעש קטן (אש לא יציבה)
        double jitterX = (Math.random() - 0.5) * 2;
        double jitterY = (Math.random() - 0.5) * 2;

        double x = baseX - dx * distance + jitterX;
        double y = baseY - dy * distance + jitterY;

        int radius = Math.max(1, (int)(startRadius * (1.0 - t)));

        int fade = Math.max(0, 255 - (int)(255 * t));

        Color faded = Color.rgb(Math.min(255, fade), Math.min(140, fade), 0);

        d.setColor(faded);
        d.fillCircle((int) x, (int) y, radius);
    }
}
