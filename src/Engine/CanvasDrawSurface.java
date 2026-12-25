package Engine;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.text.Font;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * מקליט את פקודות הציור של פריים אחד ב-thread של המשחק,
 * ומבצע אותן על ה-Canvas ב-thread של JavaFX.
 */
class CanvasDrawSurface implements DrawSurface {

    private static final Color BACKGROUND = Color.rgb(238, 238, 238);
    private static final Color DEFAULT_COLOR = Color.rgb(51, 51, 51);
    private static final String FONT_FAMILY = "Arial";

    /** ב-JavaFX מרכז הפיקסל הוא בחצי, ולכן קווים מוזזים כדי לצאת חדים. */
    private static final double PIXEL_CENTER = 0.5;

    private final int width;
    private final int height;
    private final List<Consumer<GraphicsContext>> commands = new ArrayList<>();
    private boolean shown = false;

    CanvasDrawSurface(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /** נועל את הפריים: מרגע זה הוא שייך ל-thread של JavaFX. */
    void markShown() {
        checkNotShown();
        shown = true;
    }

    /** חייב לרוץ ב-thread של JavaFX. */
    void renderTo(GraphicsContext gc) {
        gc.clearRect(0, 0, width, height);
        gc.setFill(BACKGROUND);
        gc.fillRect(0, 0, width, height);

        gc.setFill(DEFAULT_COLOR);
        gc.setStroke(DEFAULT_COLOR);
        gc.setLineWidth(1);
        gc.setLineCap(StrokeLineCap.SQUARE);

        for (Consumer<GraphicsContext> command : commands) {
            command.accept(gc);
        }
    }

    private void checkNotShown() {
        if (shown) {
            throw new IllegalStateException(
                    "This surface was already shown, request a new one using getDrawSurface()");
        }
    }

    private void record(Consumer<GraphicsContext> command) {
        checkNotShown();
        commands.add(command);
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void setColor(Color color) {
        record(gc -> {
            gc.setFill(color);
            gc.setStroke(color);
        });
    }

    @Override
    public void drawLine(int x1, int y1, int x2, int y2) {
        record(gc -> gc.strokeLine(x1 + PIXEL_CENTER, y1 + PIXEL_CENTER, x2 + PIXEL_CENTER, y2 + PIXEL_CENTER));
    }

    @Override
    public void drawOval(int x, int y, int w, int h) {
        if (w < 0 || h < 0) return;
        record(gc -> gc.strokeOval(x + PIXEL_CENTER, y + PIXEL_CENTER, w, h));
    }

    @Override
    public void fillOval(int x, int y, int w, int h) {
        if (w <= 0 || h <= 0) return;
        record(gc -> gc.fillOval(x, y, w, h));
    }

    @Override
    public void drawRectangle(int x, int y, int w, int h) {
        if (w < 0 || h < 0) return;
        record(gc -> gc.strokeRect(x + PIXEL_CENTER, y + PIXEL_CENTER, w, h));
    }

    @Override
    public void fillRectangle(int x, int y, int w, int h) {
        if (w <= 0 || h <= 0) return;
        record(gc -> gc.fillRect(x, y, w, h));
    }

    @Override
    public void drawImage(int x, int y, Image image) {
        record(gc -> gc.drawImage(image, x, y));
    }

    @Override
    public void drawCircle(int x, int y, int r) {
        drawOval(x - r, y - r, r * 2, r * 2);
    }

    @Override
    public void fillCircle(int x, int y, int r) {
        fillOval(x - r, y - r, r * 2, r * 2);
    }

    @Override
    public void drawText(int x, int y, String text, int fontSize) {
        record(gc -> {
            gc.setFont(Font.font(FONT_FAMILY, fontSize));
            gc.fillText(text, x, y);
        });
    }

    @Override
    public void drawPolygon(Polygon p) {
        double[] xs = p.xPoints(PIXEL_CENTER);
        double[] ys = p.yPoints(PIXEL_CENTER);
        record(gc -> gc.strokePolygon(xs, ys, xs.length));
    }

    @Override
    public void fillPolygon(Polygon p) {
        double[] xs = p.xPoints(0);
        double[] ys = p.yPoints(0);
        record(gc -> gc.fillPolygon(xs, ys, xs.length));
    }
}
