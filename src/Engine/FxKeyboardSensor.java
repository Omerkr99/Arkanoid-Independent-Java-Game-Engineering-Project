package Engine;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * מצב המקלדת. האירועים מגיעים מ-JavaFX, והשאילתות מ-thread המשחק.
 * מקשים מיוחדים מזוהים לפי שם, וכל השאר לפי התו שהוקלד
 * (תלוי בשפת המקלדת, Shift ו-Caps Lock).
 */
class FxKeyboardSensor implements KeyboardSensor {

    private static final Map<KeyCode, String> SPECIAL_KEYS = Map.of(
            KeyCode.LEFT, LEFT_KEY,
            KeyCode.RIGHT, RIGHT_KEY,
            KeyCode.UP, UP_KEY,
            KeyCode.DOWN, DOWN_KEY,
            KeyCode.SPACE, SPACE_KEY,
            KeyCode.ENTER, ENTER_KEY,
            KeyCode.BACK_SPACE, RETURN_KEY);

    /** מקש פיזי -> השם או התו שהוא מייצג כרגע. */
    private final Map<KeyCode, String> pressed = new ConcurrentHashMap<>();

    /** המקש האחרון שנלחץ; אירוע KEY_TYPED שמגיע אחריו נותן את התו שלו. */
    private KeyCode lastPressed = null;

    void attachTo(Scene scene) {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, this::onPressed);
        scene.addEventFilter(KeyEvent.KEY_TYPED, this::onTyped);
        scene.addEventFilter(KeyEvent.KEY_RELEASED, e -> pressed.remove(e.getCode()));
    }

    /** נקרא כשהחלון מאבד פוקוס, כי שחרור המקש כבר לא יגיע אלינו. */
    void releaseAll() {
        pressed.clear();
        lastPressed = null;
    }

    private void onPressed(KeyEvent e) {
        lastPressed = e.getCode();
        String name = SPECIAL_KEYS.get(e.getCode());
        if (name != null) {
            pressed.put(e.getCode(), name);
        }
    }

    private void onTyped(KeyEvent e) {
        if (lastPressed != null && !SPECIAL_KEYS.containsKey(lastPressed) && !e.getCharacter().isEmpty()) {
            pressed.put(lastPressed, e.getCharacter());
        }
    }

    @Override
    public boolean isPressed(String key) {
        return pressed.containsValue(key);
    }
}
