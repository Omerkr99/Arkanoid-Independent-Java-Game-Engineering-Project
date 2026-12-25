package Engine;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

/** משטח ציור של פריים אחד. */
public interface DrawSurface {

    int getWidth();

    int getHeight();

    void setColor(Color color);

    void drawLine(int x1, int y1, int x2, int y2);

    void drawOval(int x, int y, int width, int height);

    void fillOval(int x, int y, int width, int height);

    void drawRectangle(int x, int y, int width, int height);

    void fillRectangle(int x, int y, int width, int height);

    void drawImage(int x, int y, Image image);

    void drawCircle(int x, int y, int r);

    void fillCircle(int x, int y, int r);

    void drawText(int x, int y, String text, int fontSize);

    void drawPolygon(Polygon p);

    void fillPolygon(Polygon p);
}
