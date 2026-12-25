package Game;

import Engine.GUI;
import Engine.KeyboardSensor;
import Engine.Sleeper;

public final class ScreenUtil {

    private ScreenUtil() {}

    public static void sleepFrame(Sleeper sleeper, long startTimeMs, int fps) {
        int msPerFrame = 1000 / fps;
        long used = System.currentTimeMillis() - startTimeMs;
        long left = msPerFrame - used;
        if (left > 0) sleeper.sleepFor(left);
    }

    /** מחכה ש־Space יהיה משוחרר (כדי שלא ידלג ישר). */
    public static void waitForSpaceRelease(KeyboardSensor k, Sleeper sleeper) {
        while (k.isPressed(KeyboardSensor.SPACE_KEY)) {
            sleeper.sleepFor(1000 / 60);
        }
    }

    /** מחכה ללחיצה “חד פעמית” של Space: release -> press */
    public static void waitForSpacePress(KeyboardSensor k, Sleeper sleeper) {
        waitForSpaceRelease(k, sleeper);
        while (!k.isPressed(KeyboardSensor.SPACE_KEY)) {
            sleeper.sleepFor(1000 / 60);
        }
        // תן פריים קטן כדי לא “לגרור” את הלחיצה למסך הבא
        sleeper.sleepFor(1000 / 60);
    }

    /** “Just pressed” כללי — אם אתה רוצה תפריטים עם חצים */
    public static boolean justPressed(boolean now, boolean prev) {
        return now && !prev;
    }
}
