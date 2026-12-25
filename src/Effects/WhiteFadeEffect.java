package Effects;

import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class WhiteFadeEffect extends TemporalEffect {

    private int height = 0;
    private final int screenHeight;

    public WhiteFadeEffect(int screenHeight) {
        super(screenHeight); // ⬅️ life = מספר הפריימים
        this.screenHeight = screenHeight;
    }


    protected void update() {
        height++;
        if (height > screenHeight) {
            height = screenHeight;
        }
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.WHITE);
        d.fillRectangle(0, 0, d.getWidth(), height);
    }
}
