package Effects;

import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class BallSpawnEffect extends TemporalEffect {

    private final int cx, cy;
    private final int shellRadius;

    // ===== צבע חי בקצב אחיד =====
    private int r, g, b;
    private int dirR = 1, dirG = 1, dirB = 1;
    private static final int COLOR_SPEED = 6;

    public BallSpawnEffect(int x, int y) {
        super(90); // משך כל האנימציה

        this.cx = x;
        this.cy = y;
        this.shellRadius = 7;

        // צבע התחלה חזק
        r = 255;
        g = 0;
        b = 128;
    }

    @Override
    public void drawOn(DrawSurface d) {

        // =========================
        // זמן מנורמל (0 → 1)
        // =========================
        double t = 1.0 - (double) getLife() / getMaxLife();

        // =========================
        // הבהוב בתחילת הספאון
        // =========================
        boolean blinkingPhase = t < 0.25;
        boolean visible = true;

        if (blinkingPhase) {
            double blink = Math.sin(t * Math.PI * 16);
            visible = blink > 0;
        }

        if (!visible) {
            return; // פריים ריק → הבהוב
        }

        // =========================
        // צבע – שינוי אחיד ומהיר
        // =========================
        r += COLOR_SPEED * dirR;
        g += COLOR_SPEED * dirG;
        b += COLOR_SPEED * dirB;

        if (r <= 0 || r >= 255) dirR *= -1;
        if (g <= 0 || g >= 255) dirG *= -1;
        if (b <= 0 || b >= 255) dirB *= -1;

        r = clamp(r);
        g = clamp(g);
        b = clamp(b);

        Color liveColor = Color.rgb(r, g, b);

        // =========================
        // מעטפת הכדור (מהבהבת יחד)
        // =========================
        d.setColor(Color.WHITE);
        d.drawCircle(cx, cy, shellRadius);

        // =========================
        // סטרים אלכסוני אינסופי
        // =========================
        d.setColor(liveColor);

        int spacing = 2;
        int reach = shellRadius * 3;
        int speed = 4;

        int time = getMaxLife() - getLife();
        int phase = (time * speed) % spacing;

        for (int i = -reach; i <= reach; i += spacing) {
            // היסט בניצב לאלכסון
            int ox = i;
            int oy = i;
            // אלכסון קבוע: \ (1,-1)
            int x1 = cx - reach + phase + ox;
            int y1 = cy + reach + oy;
            int x2 = cx + reach + phase + ox;
            int y2 = cy - reach + oy;
            drawClippedLineInCircle(d, x1, y1, x2, y2, cx, cy, shellRadius);
        }

    }

    // =========================
    // Clip ידני לתוך עיגול
    // =========================
    private void drawClippedLineInCircle(
            DrawSurface d,
            int x1, int y1,
            int x2, int y2,
            int cx, int cy,
            int r
    ) {
        int steps = 60;

        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            int x = (int) (x1 + (x2 - x1) * t);
            int y = (int) (y1 + (y2 - y1) * t);

            int dx = x - cx;
            int dy = y - cy;

            if (dx * dx + dy * dy <= r * r) {
                d.drawCircle(x, y, 1);
            }
        }
    }

    private int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }
}
