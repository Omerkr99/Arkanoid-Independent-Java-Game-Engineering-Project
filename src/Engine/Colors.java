package Engine;

import javafx.scene.paint.Color;

/**
 * צבעים שערכם ב-JavaFX שונה מהצבע בעל אותו שם ב-AWT.
 * כאן נשמרים הגוונים המקוריים של המשחק.
 */
public final class Colors {

    public static final Color ORANGE = Color.rgb(255, 200, 0);
    public static final Color GREEN = Color.rgb(0, 255, 0);
    public static final Color DARK_GRAY = Color.rgb(64, 64, 64);
    public static final Color LIGHT_GRAY = Color.rgb(192, 192, 192);

    private Colors() {}

    /** ממיר רכיב צבע של JavaFX ‏(0..1) לערך שלם 0..255. */
    public static int toByte(double component) {
        return (int) Math.round(component * 255);
    }
}
