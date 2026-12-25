package Blocks;
import Entities.*;
import Game.*;
import Levels.*;
import Engine.DrawSurface;
import java.util.ArrayList;
import java.util.List;
import PowerUps.*;
import javafx.scene.paint.Color;
public class Block implements Collidable, Sprite, HitNotifier {
    private boolean objective = false;
    private boolean inGame = true;
    private Rectangle rect;
    protected Color color;
    private int type;
    private int hitPoints;
    // ⭐ רשימת מאזינים — הגדרה נכונה
    private List<HitListen> hitListeners = new ArrayList<>();
    // כדי שבונוסים/אפקטים יוכלו לעבוד
    protected GameLevel game;
    public Block(Rectangle rect, int hitPoints, int type, boolean affectsLevel) {
        this.rect = rect;
        this.type = type;
        this.hitPoints = hitPoints;
        this.objective = affectsLevel;
        // ⭐ מחזיר את הצבעים לתקינות
        setColorByType(type);
    }
    private boolean laserTransparent = false;
    public boolean affectsLevelCompletion() {
        return this.objective;
    }

    public boolean isObjective() {
        return objective;
    }
    private boolean laserDestructible = false;

    public boolean isLaserDestructible() {
        return laserDestructible;
    }

    public void setLaserDestructible(boolean value) {
        this.laserDestructible = value;
    }

    public boolean isLaserTransparent() {
        return this.laserTransparent;
    }

    public void setLaserTransparent(boolean laserTransparent) {
        this.laserTransparent = laserTransparent;
    }

    public void setObjective(boolean objective) {
        this.objective = objective;
    }

    public void setGame(GameLevel g) {
        this.game = g;
    }

    // -----------------------------------------------------
    //  Hit Listeners
    // -----------------------------------------------------
    public void setRect(Rectangle rect) {
        this.rect = rect;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    @Override
    public void addHitListener(HitListen hl) {
        hitListeners.add(hl);
    }


    public void removeHitListener(HitListen hl) {
        hitListeners.remove(hl);
    }

    public void move(double dx, double dy) {
        Point old = this.rect.getUpperLeft();
        Point moved = new Point(old.getX() + dx, old.getY() + dy);
        this.rect = new Rectangle(moved, this.rect.getWidth(), this.rect.getHeight());
    }
    protected void notifyHitListeners(Ball hitter) {
        List<HitListen> listeners = new ArrayList<>(hitListeners);
        for (HitListen hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }
    public void setType(int type) {
        this.type = type;
    }
    // -----------------------------------------------------
    //  Collision Logic
    // -----------------------------------------------------
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {

        if (this.type == 0) {
            return currentVelocity;
        }

        // =========================
        // 1️⃣ הורדת חיים לבלוק
        // =========================
        if (this.type == BlockType.UNBREAKABLE.getId()) {
            if (hitPoints > 0) {
                hitPoints--;   // נשבר בהדרגה
            }
        } else if (this.type == BlockType.DEATH.getId()) {
            // DEATH – לא נשבר מכדור
            // לא עושים כלום
        } else {
            // כל בלוק רגיל – נשבר מיד
            hitPoints = 0;
        }

        // =========================
        // 2️⃣ חישוב ריקושט (כמו שהיה)
        // =========================
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        double left = rect.getUpperLeft().getX();
        double right = left + rect.getWidth();
        double top = rect.getUpperLeft().getY();
        double bottom = top + rect.getHeight();

        double x = collisionPoint.getX();
        double y = collisionPoint.getY();

        final double EPS = 0.1;

        if (Math.abs(x - left) < EPS || Math.abs(x - right) < EPS) {
            dx = -dx;
        }
        if (Math.abs(y - top) < EPS || Math.abs(y - bottom) < EPS) {
            dy = -dy;
        }

        // =========================
        // 3️⃣ הפעלת listeners (קריטי!)
        // =========================
        notifyHitListeners(hitter);

        return new Velocity(dx, dy);
    }

    // -----------------------------------------------------
    //  Drawing
    // -----------------------------------------------------
    @Override
    public void drawOn(DrawSurface surface) {
        if (this.type == 0) return; // ← לא מצייר!
        int x = (int) rect.getUpperLeft().getX();
        int y = (int) rect.getUpperLeft().getY();
        int w = (int) rect.getWidth();
        int h = (int) rect.getHeight();

        // --- מילוי צבע ---
        surface.setColor(color);
        surface.fillRectangle(x, y, w, h);

        // --- מסגרת עבה ומודגשת בסגנון רטרו (3 פיקסלים) ---
        surface.setColor(Color.BLACK);
        for (int i = 0; i < 3; i++) {
            surface.drawRectangle(x + i, y + i, w - 2 * i, h - 2 * i);
        }
    }
    @Override
    public void timePassed() {
    }
    public void addToGame(GameLevel gameLevel) {
        gameLevel.addSprite(this);
        gameLevel.addCollidable(this);
        setGame(gameLevel);
    }
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
        game.removeCollidable(this);
        inGame = false;
    }
    // -----------------------------------------------------
    //  Colors
    // -----------------------------------------------------
    public void setColorByType(int type) {
        switch (type) {
            case 0:
                break;
            case 1:
                this.color = Color.rgb(230, 230, 230);
                break;
            case 2:
                this.color = Color.rgb(50, 50, 50);
                break;
            case 3:
                this.color = Color.rgb(255, 200, 0);
                break;
            case 4:
                this.color = Color.rgb(100, 200, 255);
                break;
            case 5:
                this.color = Color.rgb(255, 60, 60);
                break;
            case 6:
                this.color = Color.rgb(150, 0, 180);
                break;
            case 7:
                this.color = Color.rgb(255, 255, 255, 40 / 255.0);
                break; // שקוף
            case 8:
                this.color = Color.BLACK;
                break;
            default:
                this.color = Color.GRAY;
        }
    }
    // -----------------------------------------------------
    // Getters
    // -----------------------------------------------------
    public int getHitPoints() {
        return hitPoints;
    }

    public int getType() {
        return type;
    }

    public int scoreForHit() {
        return 5; // ניקוד בסיסי לבלוק רגיל
    }

    public Color getColor() {
        return this.color;
    }

    public void drawCustom(DrawSurface d, Color override) {
        d.setColor(override);
        d.fillRectangle((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(), (int) rect.getWidth(), (int) rect.getHeight());
        d.setColor(Color.BLACK);
        d.drawRectangle((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(), (int) rect.getWidth(), (int) rect.getHeight());
    }
    @Override
    public Block asBlock() {
        return this;
    }
    public void hitByLaser(GameLevel game) {

        // בלוק ריק – לייזר עובר
        if (this.type == 0) return;

        // UNBREAKABLE – מוריד HP
        if (this.type == BlockType.UNBREAKABLE.getId()) {
            if (hitPoints > 0) {
                hitPoints--;
            }
        } else {
            // כל השאר – נשבר מיד
            hitPoints = 0;
        }
        game.getScoreListener().blockHitByLaser(this);

        // 🔴 קריטי: לא להפעיל FireBlockEffectListener עם hitter=null
        notifyLaserHit();
    }


    private void notifyLaserHit() {
        List<HitListen> listeners = new ArrayList<>(hitListeners);
        for (HitListen hl : listeners) {
            if (hl instanceof FireBlockEffectListener) {
                continue; // ❌ לא מפעילים Fire עם לייזר
            }
            hl.hitEvent(this, null); // hitter=null מותר כאן
        }
    }

    public boolean isInGame() {
        return inGame;
    }

    public void removeCollisionOnly(GameLevel gameLevel) {
        gameLevel.removeCollidable(this);
    }
    public void convertToEmpty() {
        this.type = 0;
        this.hitPoints = 0;
        this.color = Color.TRANSPARENT; // שקוף לחלוטין
        this.laserTransparent = true;
    }
    private void notifyHit(Entities.Ball hitter) {
        java.util.List<HitListen> listeners = new java.util.ArrayList<>(this.hitListeners);
        for (HitListen hl : listeners) {
            hl.hitEvent(this, hitter);   // hitter יכול להיות null בלייזר
        }
    }


}

