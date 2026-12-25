package Effects;
import Game.*;
import Game.Rectangle;
import Sounds.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class BlockBurnEffect extends TemporalEffect {
    private final Rectangle rect;
    public BlockBurnEffect(Rectangle rect) {
        super(20); // ~⅓ שניה
        this.rect = rect;
    }

    @Override
    public void drawOn(DrawSurface d) {
        // הבהוב
        if (getLife() % 4 < 2) {
            d.setColor(Color.RED);
            d.fillRectangle((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(), (int) rect.getWidth(), (int) rect.getHeight());
        }
    }
}
