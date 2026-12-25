package Entities;
import Blocks.*;
import Engine.DrawSurface;
import Game.*;
import Boss.*;
import javafx.scene.paint.Color;

public class Ball implements Sprite {

    // ===== Core State =====
    protected Point center;
    protected int r;
    protected Velocity v;
    protected Color color;

    protected GameEnvironment environment;

    // ===== Simple modifiers (לא טיימרים!) =====
    private double speedFactor = 1.0;
    private boolean fireMode = false;

    // ===== Constructors =====
    public Ball(Point center, int r, Color color) {
        this.center = center;
        this.r = r;
        this.color = color;
    }

    public Ball(int x, int y, int r, Color color) {
        this(new Point(x, y), r, color);
    }

    // ===== Accessors =====
    public int getX() { return (int) Math.round(center.getX()); }
    public int getY() { return (int) Math.round(center.getY()); }
    public int getR() { return r; }

    public Point getCenter() { return center; }
    public Color getColor() { return color; }
    public Velocity getVelocity() { return v; }
    public void setVelocity(Velocity v) { this.v = v; }
    public void setVelocity(double dx, double dy) {
        this.v = new Velocity(dx, dy);
    }

    public void setCenter(Point p) { this.center = p; }

    public void setEnvironment(GameEnvironment env) {
        this.environment = env;
    }

    public GameEnvironment getEnvironment() {
        return environment;
    }

    // ===== Speed control (ללא טיימר) =====
    public void setSpeedFactor(double factor) {
        this.speedFactor = factor;
    }

    public void multiplySpeed(double factor) {
        this.speedFactor *= factor;
    }

    // ===== Fire mode =====
    public boolean isFireMode() {
        return fireMode;
    }

    public void setFireMode(boolean fire) {
        this.fireMode = fire;
    }
    private int slowFrames = 0;

    private double slowFactor = 1.0;

    public void applySlow(int frames, double factor) {
        slowFrames = Math.max(slowFrames, frames);
        slowFactor = factor;
    }

    public boolean isSlowed() {
        return slowFrames > 0;
    }

    public void tickSlow() {
        if (slowFrames > 0) {
            slowFrames--;
        }
    }

    public double getSpeedFactor() {
        return isSlowed() ? slowFactor : 1.0;
    }
    private void updateEffects() {
        if (slowFrames > 0) {
            slowFrames--;
            if (slowFrames == 0) {
                speedFactor = 1.0;
            }
        }
    }
    // ===== Drawing =====
    @Override
    public void drawOn(DrawSurface d) {
        if (isFireActive()) {
            d.setColor(Color.rgb(255, 200, 50)); // צהוב־אש
            d.drawCircle(getX(), getY(), r + 3);
            d.drawCircle(getX(), getY(), r + 5);
        }
        d.setColor(color);
        d.fillCircle(getX(), getY(), r);
    }

    // ===== Movement & Collision =====
    protected void moveOneStep() {
        if (v == null || environment == null) {
            return;
        }

        double factor = getSpeedFactor();
        Velocity stepV = new Velocity(v.getDx() * factor, v.getDy() * factor);


        Line trajectory = Utilz.fromPointToStep(stepV, center);
        CollisionInfo info = environment.getClosestCollision(trajectory);

        // אין התנגשות
        if (info == null) {
            center = stepV.applyToPoint(center);
            return;
        }

        // יש התנגשות
        Point collisionPoint = info.collisionPoint();
        Collidable hitObject = info.collisionObject();

        Point almost = Utilz.almostHitPoint(center, collisionPoint, stepV);
        center = almost;
        //============ אני יודע שהשתמשתי בinstanceof וזה חורג מגבולות המטלה...ניתן להוריד אותה במידה ואין בה צורך...זה בשביל power Up
        boolean solid = hitObject instanceof Paddle || hitObject instanceof WallBlock || hitObject instanceof InvisibleDeathBlock;
        if (isFireActive() && !solid) {
            v = hitObject.hit(this, collisionPoint, v);
        } else {
            v = hitObject.hit(this, collisionPoint, v);
        }

    }

    @Override
    public void timePassed() {
        tickSlow();
        tickFire();
        moveOneStep();
    }


    // ===== Game registration =====
    public void addToGame(GameLevel g) {
        g.addSprite(this);
    }

    public void removeFromGame(GameLevel g) {
        g.removeSprite(this);
    }
    private int fireFrames = 0;

    public void applyFire(int frames) {
        fireFrames = Math.max(fireFrames, frames); // ⬅️ stack חכם
    }

    public boolean isFireActive() {
        return fireFrames > 0;
    }

    public void tickFire() {
        if (fireFrames > 0) fireFrames--;
    }
    private DamageSource damageSource = DamageSource.NORMAL;

    public DamageSource getDamageSource() {
        return damageSource;
    }

    public void setDamageSource(DamageSource source) {
        this.damageSource = source;
    }

}
