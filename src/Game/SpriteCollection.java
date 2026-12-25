package Game;

import Engine.DrawSurface;
import java.util.ArrayList;
import java.util.List;

public class SpriteCollection {
    private final List<Sprite> sprites;

    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }

    public void removeSprite(Sprite s) {
        this.sprites.remove(s);
    }

    public void notifyAllTimePassed() {
        List<Sprite> copy = new ArrayList<>(sprites);
        for (Sprite s : copy) {
            s.timePassed();
        }
    }

    public void drawAllOn(DrawSurface d) {
        List<Sprite> copy = new ArrayList<>(sprites);
        for (Sprite s : copy) {
            s.drawOn(d);
        }
    }

    // ✅ ציור עם Offset “אמיתי” בלי לשנות את כל ה־Sprites שלך
    public void drawAllOn(DrawSurface d, int offsetX, int offsetY) {
        DrawSurface shifted = new OffsetDrawSurface(d, offsetX, offsetY);
        drawAllOn(shifted);
    }
}
