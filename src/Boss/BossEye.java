package Boss;

import Effects.LaserEffect;
import Entities.*;
import Game.*;
import Game.Point;
import Game.Rectangle;
import Sounds.*;
import Engine.DrawSurface;
import Engine.Polygon;
import javafx.scene.paint.Color;


public class BossEye implements Sprite, Collidable {

    // ===== גדלים =====
    private static final int EYE_SIZE   = 30;
    private static final int HIT_SIZE   = 20;
    private static final int PUPIL_SIZE = 8;
    private static final int PUPIL_OFFSET = 8;

    private static final int BLINK_DURATION = 10;

    private int blinkTimer = 0;
    private boolean hidden = false;

    private Andross boss;

    private double centerX;
    private double centerY;

    private Polygon eyeDiamond = new Polygon();
    private Rectangle hitBox;
    private Rectangle pupil;

    public BossEye(Andross boss) {
        this.boss = boss;
        this.hitBox = new Rectangle(new Point(0, 0), HIT_SIZE, HIT_SIZE);
        this.pupil = new Rectangle(new Point(0, 0), PUPIL_SIZE, PUPIL_SIZE);
    }
    public void updatePosition(double cx, double cy) {

        this.centerX = cx;
        this.centerY = cy;

        // ---- collision ----
        hitBox = new Rectangle(new Point(cx - HIT_SIZE / 2, cy - HIT_SIZE / 2), HIT_SIZE, HIT_SIZE);

        // ---- diamond ----
        eyeDiamond.reset();
        eyeDiamond.addPoint((int) cx,                 (int) (cy - EYE_SIZE / 2));
        eyeDiamond.addPoint((int) (cx + EYE_SIZE / 2),(int) cy);
        eyeDiamond.addPoint((int) cx,                 (int) (cy + EYE_SIZE / 2));
        eyeDiamond.addPoint((int) (cx - EYE_SIZE / 2),(int) cy);

        updatePupil();
    }
    private void updatePupil() {

        Paddle paddle = boss.getGame().getEntities().getPaddle();

        double dx;
        double dy;

        if (paddle != null) {
            // 👉 עוקב אחרי פאדל
            Rectangle p = paddle.getCollisionRectangle();
            double tx = p.getCenter().getX();
            double ty = p.getUpperLeft().getY();

            dx = tx - centerX;
            dy = ty - centerY;
        } else {
            double time = System.currentTimeMillis() * 0.002;

            dx = Math.sin(time);          // סריקה שמאל–ימין
            dy = 0.7 + Math.cos(time*0.7) * 0.3; // נטייה למטה
        }

        double len = Math.sqrt(dx * dx + dy * dy);
        if (len != 0) {
            dx /= len;
            dy /= len;
        }

        double px = centerX + dx * PUPIL_OFFSET - PUPIL_SIZE / 2;
        double py = centerY + dy * PUPIL_OFFSET - PUPIL_SIZE / 2;

        pupil = new Rectangle(new Point(px, py), PUPIL_SIZE, PUPIL_SIZE);
    }

    @Override
    public void drawOn(DrawSurface d) {

        if (hidden) {
            drawX(d);
            return;
        }

        if (blinkTimer > 0 && blinkTimer % 2 == 0) {
            return;
        }
        d.setColor(Color.RED);
        d.fillPolygon(eyeDiamond);
        d.setColor(Color.BLACK);
        d.fillRectangle((int) pupil.getUpperLeft().getX(), (int) pupil.getUpperLeft().getY(), (int) pupil.getWidth(), (int) pupil.getHeight());
    }

    @Override
    public void timePassed() {
        if (blinkTimer > 0) {
            blinkTimer--;
        }
    }
    private void drawX(DrawSurface d) {
        Rectangle r = hitBox;
        d.setColor(Color.RED);
        d.drawLine((int) r.getUpperLeft().getX(), (int) r.getUpperLeft().getY(), (int) (r.getUpperLeft().getX() + r.getWidth()), (int) (r.getUpperLeft().getY() + r.getHeight()));
        d.drawLine((int) (r.getUpperLeft().getX() + r.getWidth()), (int) r.getUpperLeft().getY(), (int) r.getUpperLeft().getX(), (int) (r.getUpperLeft().getY() + r.getHeight()));
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return hitBox;
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {

        if (hitter == null || hidden) {
            return currentVelocity;
        }

        int damage = switch (hitter.getDamageSource()) {
            case FIRE   -> 15;
            case NORMAL -> 10;
            default     -> 0;
        };

        boss.damage(damage, collisionPoint);
        blinkTimer = BLINK_DURATION;

        Rectangle r = hitBox;
        Point newCenter = new Point(hitter.getCenter().getX(), r.getUpperLeft().getY() - hitter.getR() - 1);
        hitter.setCenter(newCenter);

        return new Velocity(currentVelocity.getDx(), -Math.abs(currentVelocity.getDy()));
    }
    public void hitByLaser(Point hitPoint) {

        if (boss.isDefeated() || hidden) return;

        boss.damage(5, hitPoint);
        blinkTimer = BLINK_DURATION;

        boss.getGame().getAnimations()
                .addEffect(new LaserEffect((int) hitPoint.getX(), (int) hitPoint.getY()));

        SoundSystem.play(Sounds.Laser_Hit);
    }
    public void hide() { hidden = true; }
    public void show() { hidden = false; }

    public double getX() { return centerX; }
    public double getY() { return centerY; }

    public void removeFromGame() {
        boss.getGame().removeSprite(this);
        boss.getGame().removeCollidable(this);
    }
}
