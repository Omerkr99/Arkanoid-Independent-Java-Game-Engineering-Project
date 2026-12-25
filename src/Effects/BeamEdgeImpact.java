package Effects;

import Game.Sprite;
import Engine.DrawSurface;

import java.util.Random;
import Engine.Colors;
import Engine.Polygon;
import javafx.scene.paint.Color;

public class BeamEdgeImpact implements Sprite {

    // ===============================
    // מיקום בסיס (מתעדכן ע"י ה-Beam)
    // ===============================
    private int baseX;
    private int baseY;

    // ===============================
    // אנימציה פנימית
    // ===============================
    private int frame = 0;
    private static final double SWAY_AMPLITUDE = 6;   // תזוזה קלה בציר X
    private static final double SWAY_SPEED = 0.25;

    private final Random rand = new Random();

    // ===============================
    // קונסטרקטור
    // ===============================
    public BeamEdgeImpact(int x, int y) {
        this.baseX = x;
        this.baseY = y;
    }

    // ===============================
    // עדכון פריים (אין חיים – ה-Beam שולט!)
    // ===============================
    @Override
    public void timePassed() {
        frame++;
    }

    // ===============================
    // ציור בלבד
    // ===============================
    @Override
    public void drawOn(DrawSurface d) {

        // תזוזה קלה סביב אותו ציר X
        int swayX = (int)(Math.sin(frame * SWAY_SPEED) * SWAY_AMPLITUDE);
        int x = baseX + swayX;
        int y = baseY;

        // צבעים מתחלפים – תחושת אנרגיה
        d.setColor(frame % 2 == 0 ? Colors.ORANGE : Color.RED);

        // 🔺 רסיסי אנרגיה (משולשים)
        for (int i = 0; i < 8; i++) {

            int len = 12 + rand.nextInt(12);
            double ang = rand.nextDouble() * Math.PI * 2;

            int x1 = x;
            int y1 = y;

            int x2 = x + (int)(Math.cos(ang) * len);
            int y2 = y + (int)(Math.sin(ang) * len);

            int x3 = x + (int)(Math.cos(ang + 0.5) * (len / 2));
            int y3 = y + (int)(Math.sin(ang + 0.5) * (len / 2));

            Polygon tri = new Polygon();
            tri.addPoint(x1, y1);
            tri.addPoint(x2, y2);
            tri.addPoint(x3, y3);

            d.fillPolygon(tri);
        }

        // ✖ חיתוך אנרגטי חזק במרכז (נקודת הפגיעה)
        d.setColor(Color.YELLOW);
        d.drawLine(x - 14, y, x + 14, y);
        d.drawLine(x, y - 14, x, y + 14);
    }

    // ===============================
    // הזזה ע"י ה-Beam (שובל)
    // ===============================
    public void updatePosition(int x, int y) {
        this.baseX = x;
        this.baseY = y;
    }
}
