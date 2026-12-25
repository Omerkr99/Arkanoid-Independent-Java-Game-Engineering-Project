package Game;
import Effects.LaserEffect;
import Sounds.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import Entities.*;
import Blocks.*;
import Boss.*;
import javafx.scene.paint.Color;
public class LaserShot implements Sprite, Collidable {
    private boolean destroyed = false;

    private double traveled = 4;     // כמה הלייזר התקדם
    private static final double MAX_RANGE = 500; // טווח מקסימלי בפיקסלים
    private Rectangle rect;
    private final Velocity vel = new Velocity(0, -12);
    private GameLevel game;

    public LaserShot(Point start, GameLevel game) {
        this.rect = new Rectangle(start, 4, 12);
        this.game = game;
        SoundSystem.play(Sounds.LASER_SHOT);
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.RED);
        d.fillRectangle((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(), (int) rect.getWidth(), (int) rect.getHeight());
    }

    @Override
    public void timePassed() {

        // אם כבר הוסר/נהרס
        if (rect == null) return;

        // ==========================
        // 1) חישוב תנועת הפריים
        // ==========================
        double fromY = rect.getUpperLeft().getY();
        double toY   = fromY + vel.getDy();

        double centerX = rect.getUpperLeft().getX() + rect.getWidth() / 2.0;

        // נקודת פגיעה משוערת (קדמת הלייזר)
        Point hitPoint = new Point(centerX, toY);

        // ==========================
        // 2) בדיקת פגיעות
        // ==========================
        for (Collidable c : new java.util.ArrayList<>(game.getEnvironment().getCollidables())) {

            if (c == null || c == this) continue;

            // -------- Block --------
            if (c instanceof Block block) {

                Rectangle r = block.getCollisionRectangle();
                if (r == null) continue;

                if (crossesRectangle(r, fromY, toY)) {
                    // אם אצלך החתימה היא hitByLaser(GameLevel) תשאיר ככה.
                    // אם יש לך hitByLaser(GameLevel, Point) עדיף להעביר hitPoint.
                    block.hitByLaser(game);
                    destroy(hitPoint);
                    return;
                }
            }

            // -------- BossEye --------
            if (c instanceof BossEye eye) {

                Rectangle r = eye.getCollisionRectangle();
                if (r == null) continue;

                if (crossesRectangle(r, fromY, toY)) {
                    eye.hitByLaser(hitPoint);

                    destroy(hitPoint);
                    return;
                }
            }
        }
        move();
    }
    private void move() {

        if (isDestroyed()) return;

        rect = rect.translate(0, vel.getDy());
        traveled += Math.abs(vel.getDy());

        if (traveled >= MAX_RANGE || rect.getUpperLeft().getY() < 0) {
            Point p = new Point(
                    rect.getUpperLeft().getX() + rect.getWidth() / 2.0,
                    rect.getUpperLeft().getY()
            );
            destroy(p);
        }
    }


    private void destroy(Point p) {

        if (isDestroyed()) return;
        destroyed = true;
        int fx = (int) p.getX();
        int fy = (int) p.getY();
        game.getAnimations().addEffect(new LaserEffect(fx, fy));
        game.removeSprite(this);
        game.removeCollidable(this);
        rect = null;
    }
    @Override
    public Rectangle getCollisionRectangle() {
        return rect;
    }

    @Override
    public Velocity hit(Ball hitter, Point p, Velocity v) {
        return v;
    }
    private boolean crossesBlock(Block b, double fromY, double toY) {

        Rectangle r = b.getCollisionRectangle();

        double bx1 = r.getUpperLeft().getX();
        double bx2 = bx1 + r.getWidth();
        double by1 = r.getUpperLeft().getY();
        double by2 = by1 + r.getHeight();

        double laserX = rect.getUpperLeft().getX() + rect.getWidth() / 2;

        // האם ה־X של הלייזר בתוך הבלוק
        if (laserX < bx1 || laserX > bx2) {
            return false;
        }
        // האם הקו האנכי חוצה את ה־Y של הבלוק
        boolean crossesY = (fromY >= by1 && fromY <= by2) || (toY   >= by1 && toY   <= by2) || (fromY >= by2 && toY <= by1);
        return crossesY;
    }
    private boolean crossesRectangle(Rectangle r, double fromY, double toY) {

        double rx1 = r.getUpperLeft().getX();
        double rx2 = rx1 + r.getWidth();
        double ry1 = r.getUpperLeft().getY();
        double ry2 = ry1 + r.getHeight();

        double laserX = rect.getUpperLeft().getX() + rect.getWidth() / 2;
        if (laserX < rx1 || laserX > rx2) {
            return false;
        }
        return (fromY >= ry1 && fromY <= ry2) || (toY   >= ry1 && toY   <= ry2) || (fromY >= ry2 && toY   <= ry1);
    }
    private boolean isDestroyed() {
        return destroyed || rect == null;
    }


}
