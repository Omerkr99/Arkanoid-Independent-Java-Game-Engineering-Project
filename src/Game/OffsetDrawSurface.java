package Game;

import Engine.DrawSurface;
import Engine.Polygon;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class OffsetDrawSurface implements DrawSurface {
    private final DrawSurface base;
    private final int ox, oy;

    public OffsetDrawSurface(DrawSurface base, int ox, int oy) {
        this.base = base;
        this.ox = ox;
        this.oy = oy;
    }

    @Override public int getWidth() { return base.getWidth(); }
    @Override public int getHeight() { return base.getHeight(); }

    @Override public void setColor(Color c) { base.setColor(c); }

    @Override public void drawLine(int x1, int y1, int x2, int y2) { base.drawLine(x1 + ox, y1 + oy, x2 + ox, y2 + oy); }
    @Override public void drawOval(int x, int y, int w, int h) { base.drawOval(x + ox, y + oy, w, h); }
    @Override public void fillOval(int x, int y, int w, int h) { base.fillOval(x + ox, y + oy, w, h); }
    @Override public void drawRectangle(int x, int y, int w, int h) { base.drawRectangle(x + ox, y + oy, w, h); }
    @Override public void fillRectangle(int x, int y, int w, int h) { base.fillRectangle(x + ox, y + oy, w, h); }
    @Override public void drawImage(int x, int y, Image img) { base.drawImage(x + ox, y + oy, img); }
    @Override public void drawCircle(int x, int y, int r) { base.drawCircle(x + ox, y + oy, r); }
    @Override public void fillCircle(int x, int y, int r) { base.fillCircle(x + ox, y + oy, r); }
    @Override public void drawText(int x, int y, String text, int fontSize) { base.drawText(x + ox, y + oy, text, fontSize); }
    @Override public void drawPolygon(Polygon p) { base.drawPolygon(p.translated(ox, oy)); }
    @Override public void fillPolygon(Polygon p) { base.fillPolygon(p.translated(ox, oy)); }
}
