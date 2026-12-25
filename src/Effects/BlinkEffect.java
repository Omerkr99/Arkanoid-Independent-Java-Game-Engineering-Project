package Effects;

import Game.GameLevel;
import Engine.DrawSurface;
import Blocks.Block;
import javafx.scene.paint.Color;


public class BlinkEffect extends TemporalEffect {

    private final Block block;
    private final GameLevel game;
    private boolean visible = true;

    public BlinkEffect(Block block, GameLevel game) {
        super(45); // 45 פריימים ≈ 1.5 שניות ב־30FPS
        this.block = block;
        this.game = game;
    }

    @Override
    public void timePassed() {
        super.timePassed();

        // הפיכת ON/OFF מהירה כמו Minecraft
        if (getLife() % 4 == 0) {
            visible = !visible;
        }
    }

    @Override
    public void drawOn(DrawSurface d) {
        if (block == null) return;

        var r = block.getCollisionRectangle();
        int x = (int) r.getUpperLeft().getX();
        int y = (int) r.getUpperLeft().getY();
        int w = (int) r.getWidth();
        int h = (int) r.getHeight();

        // ציור בלוק רגיל
        block.drawOn(d);

        if (visible) {
            // --- FLASH לבן כמו Minecraft ---
            d.setColor(Color.WHITE);
            d.fillRectangle(x, y, w, h);

            // Outline שחור מודגש
            d.setColor(Color.BLACK);
            d.drawRectangle(x, y, w, h);
            d.drawRectangle(x - 1, y - 1, w + 2, h + 2);
        }
    }

}
