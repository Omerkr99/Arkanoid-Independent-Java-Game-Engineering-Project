package Engine;

import java.util.Arrays;

/** מצולע בקואורדינטות שלמות. */
public class Polygon {

    private int[] xs = new int[4];
    private int[] ys = new int[4];
    private int size = 0;

    public void reset() {
        size = 0;
    }

    public void addPoint(int x, int y) {
        if (size == xs.length) {
            xs = Arrays.copyOf(xs, size * 2);
            ys = Arrays.copyOf(ys, size * 2);
        }
        xs[size] = x;
        ys[size] = y;
        size++;
    }

    /** מחזיר עותק מוזז. */
    public Polygon translated(int dx, int dy) {
        Polygon p = new Polygon();
        for (int i = 0; i < size; i++) {
            p.addPoint(xs[i] + dx, ys[i] + dy);
        }
        return p;
    }


    /** עותק של קואורדינטות ה-X, מוזזות ב-offset. */
    double[] xPoints(double offset) {
        return toDoubles(xs, offset);
    }

    /** עותק של קואורדינטות ה-Y, מוזזות ב-offset. */
    double[] yPoints(double offset) {
        return toDoubles(ys, offset);
    }

    private double[] toDoubles(int[] values, double offset) {
        double[] result = new double[size];
        for (int i = 0; i < size; i++) {
            result[i] = values[i] + offset;
        }
        return result;
    }
}
