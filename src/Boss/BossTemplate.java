package Boss;
import Game.*;
import Entities.Ball;
import Game.Point;
import Game.Rectangle;
import Engine.DrawSurface;
import Engine.Colors;
import javafx.scene.paint.Color;

public class BossTemplate implements Sprite, Collidable, BossEntity {

    private Rectangle rect;
    private int hp;
    private final int maxHp;

    private boolean alive = true;
    private GameLevel game;

    private double dx = 2;
    private double minX, maxX;

    public BossTemplate(int x, int y, int size, double minX, double maxX) {
        this.rect = new Rectangle(new Point(x, y), size, size);
        this.minX = minX;
        this.maxX = maxX;

        this.maxHp = 30;
        this.hp = maxHp;
    }

    public void setGame(GameLevel game) {
        this.game = game;
    }

    // ======= LOGIC =======
    @Override
    public void timePassed() {
        if (!alive) return;

        double x = rect.getUpperLeft().getX();
        if (x <= minX || x + rect.getWidth() >= maxX) {
            dx = -dx;
        }
        rect = rect.translate(dx, 0);
    }

    // ======= COLLISION =======
    @Override
    public Velocity hit(Ball hitter, Point p, Velocity v) {
        if (!alive) return v;

        hp--;

        if (hp <= 0) {
            hp = 0;
            die();
        }

        return new Velocity(v.getDx(), -v.getDy());
    }

    private void die() {
        alive = false;

        if (game != null) {
            game.removeSprite(this);
            game.removeCollidable(this);
        }
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return rect;
    }

    // ======= DRAW =======
    @Override
    public void drawOn(DrawSurface d) {
        if (!alive) return;

        int x = (int) rect.getUpperLeft().getX();
        int y = (int) rect.getUpperLeft().getY();
        int w = (int) rect.getWidth();
        int h = (int) rect.getHeight();

        // גוף הבוס
        d.setColor(Color.RED);
        d.fillRectangle(x, y, w, h);

        d.setColor(Color.BLACK);
        d.drawRectangle(x, y, w, h);

        // HP BAR
        d.setColor(Colors.GREEN);
        int barWidth = (int)((hp / (double) maxHp) * w);
        d.fillRectangle(x, y - 10, barWidth, 5);
    }
    @Override
    public void addPartsToGame()
    {

    }
    // ======= BOSS API =======
    @Override
    public boolean isDefeated() {
        return !alive;
    }
    @Override
    public boolean isDeathAnimationFinished()
    {
        return true;
    }
}
