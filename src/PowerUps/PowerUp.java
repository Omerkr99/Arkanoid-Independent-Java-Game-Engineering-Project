package PowerUps;

import Game.*;
import Sounds.SoundSystem;
import Sounds.Sounds;
import Engine.DrawSurface;
import Entities.*;
import Engine.ImageLoader;
import java.io.IOException;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;

public abstract class PowerUp implements Sprite, Collidable {

    protected Rectangle rect;
    protected Velocity velocity = new Velocity(0, 3);   // מהירות ירידה התחלתית (לפני הכפלה ב־dt)
    protected double duration = 10;
    protected boolean isCollected = false;
    protected GameLevel game;
    protected Image icon;

    public PowerUp(Rectangle rect, GameLevel game, String iconPath) {
        this.rect = rect;
        this.game = game;
        try {
            this.icon = ImageLoader.fromResource(iconPath, 30, 30);
        } catch (IOException e) {
            System.out.println("Error loading icon: " + iconPath);
            this.icon = null;
        }
    }
    @Override
    public void drawOn(DrawSurface d) {
        if (icon != null) {
            d.drawImage((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(), icon);
        } else {
            d.setColor(Color.YELLOW);
            d.fillRectangle((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(), 30, 30);
        }
    }
    // ---- תזוזת פאוואראפ לפי dt ----
    @Override
    public void timePassed() {
        if (isCollected) return;

        double dy = velocity.getDy();

        // תזוזת פאוואראפ — פיקסלים לפריים
        rect = rect.translate(0, dy);

        // הגיע לקו המוות
        if (rect.getUpperLeft().getY() > 580) {
            removeFromGame(game);
        }
    }
    @Override
    public Rectangle getCollisionRectangle() {
        return rect;
    }
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        // פאוואראפ לא מגיב לכדור — רק לפדל
        return currentVelocity;
    }
    public double getDuration() {
        return duration;
    }

    // ---- הפעלה ----
    public void onPaddleCollision() {
        isCollected = true;
        // מפעיל אפקט
        this.game.getPowerUpManager().activate(this);
        // מסיר מהלוח
        removeFromGame(this.game);
    }
    // ---- אפקטים ----
    public abstract void applyStartEffect(GameLevel game);
    public abstract void applyEndEffect(GameLevel game);
    // ---- הסרה מלאה מהמשחק ----
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
        game.removeCollidable(this);
        game.getEntities().removePowerUp(this);
    }
    // ---- בדיקת חפיפה עם פדל ----
    public boolean intersects(Rectangle other) {
        Rectangle r1 = this.rect;
        Rectangle r2 = other;
        return !(r1.getUpperLeft().getX() + r1.getWidth() < r2.getUpperLeft().getX() || r2.getUpperLeft().getX() + r2.getWidth() < r1.getUpperLeft().getX() || r1.getUpperLeft().getY() + r1.getHeight() < r2.getUpperLeft().getY() || r2.getUpperLeft().getY() + r2.getHeight() < r1.getUpperLeft().getY());
    }
}
