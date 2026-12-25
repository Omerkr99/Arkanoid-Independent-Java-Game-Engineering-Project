package Effects;

import Engine.DrawSurface;
import javafx.scene.paint.Color;

/**
 * Laser hit visual effect.
 * Sharp impact + glow + fade.
 */
public class LaserEffect extends TemporalEffect {

    private final int x;
    private final int y;

    private static final int MAX_RADIUS = 12;

    public LaserEffect(int x, int y) {
        super(14); // ~0.23s ב־60FPS
        this.x = x;
        this.y = y;
    }

    @Override
    public void drawOn(DrawSurface d) {

        // =========================
        // 1️⃣ חישוב דעיכה טבעית
        // =========================
        double lifeRatio = (double) getLife() / getMaxLife(); // 1 → 0
        double t = 1.0 - lifeRatio;

        // Grow → Peak → Fade
        double intensity = Math.sin(Math.PI * t);

        int r = (int) (MAX_RADIUS * intensity);
        if (r <= 0) return;

        // =========================
        // 2️⃣ Glow חיצוני (שכבות)
        // =========================
        d.setColor(Color.rgb(255, 80, 80));
        for (int i = 3; i >= 1; i--) {
            d.drawCircle(x, y, r + i * 2);
        }

        // =========================
        // 3️⃣ צלב לייזר (Impact lines)
        // =========================
        d.drawLine(x - r, y, x + r, y);
        d.drawLine(x, y - r, x, y + r);

        // =========================
        // 4️⃣ ליבה לבנה (שיא אנרגיה)
        // =========================
        d.setColor(Color.WHITE);
        d.fillCircle(x, y, Math.max(2, r / 3));
    }
}
