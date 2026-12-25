package Entities;
import Sounds.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import Engine.KeyboardSensor;
import Game.Point;
import Game.Rectangle;
import Game.*;
import Blocks.Block;
import Engine.Colors;
import javafx.scene.paint.Color;

public class Paddle implements Sprite, Collidable
{
    // ===============================
// Knockback (פגיעת בוס)
// ===============================
    private Velocity knockbackVelocity = null;
    private int knockbackFrames = 0;
    private enum PaddleState {
        NORMAL,
        KNOCKBACK,
        DISABLED,
        DEAD
    }
    private PaddleState state = PaddleState.NORMAL;

    private KeyboardSensor keyboard;
    private Block paddleBlock;
    private int speed;
    private double originalWidth;     // רוחב מקורי לשחזור
    private boolean laserMode = false;
    private boolean isModified = false;
    private int laserCooldown = 0;
    private GameLevel game;
    private boolean disabled = false;
    private int disabledFrames = 0;


    public Paddle(KeyboardSensor keyboard,GameLevel game) {
        this.keyboard = keyboard;
        Rectangle rect = new Rectangle(new Point(350, 560), 100, 15);
        this.paddleBlock = new Block(rect, 0,7,false);
        this.speed = 5;
        this.originalWidth= rect.getWidth();
        this.game=game;
    }
    public Paddle(Rectangle rect,KeyboardSensor keyboard,GameLevel game,int speed) {
        this.keyboard = keyboard;
        this.paddleBlock = new Block(rect, 0,7,false);
        this.speed = speed;
        this.originalWidth= rect.getWidth();
        this.game=game;
    }

    public void moveLeft() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            double curX = paddleBlock.getCollisionRectangle().getUpperLeft().getX();
            int borderLeft = 20;

            if (curX > borderLeft) {
                double dx = -speed;

                if (curX + dx < borderLeft) {
                    dx = borderLeft - curX;
                }
                paddleBlock.move(dx, 0);
            }
        }
    }

    public void moveRight() {
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            double curX = paddleBlock.getCollisionRectangle().getUpperLeft().getX() + paddleBlock.getCollisionRectangle().getWidth();
            int borderRight = 780;
            if (curX < borderRight) {
                double dx = speed;
                if (curX + dx > borderRight) {
                    dx = borderRight - curX;
                }
                paddleBlock.move(dx, 0);
            }
        }
    }
    @Override
    public void timePassed() {

        switch (state) {

            case DEAD -> {
                return; // לא מצייר, לא זז
            }

            case DISABLED -> {
                disabledFrames--;
                if (disabledFrames <= 0) {
                    restore();
                }
                return;
            }

            case KNOCKBACK -> {
                paddleBlock.move(
                        knockbackVelocity.getDx(),
                        knockbackVelocity.getDy()
                );
                knockbackFrames--;

                if (knockbackFrames <= 0) {
                    knockbackVelocity = null;
                    state = PaddleState.NORMAL;
                }
                return;
            }

            case NORMAL -> {
                moveLeft();
                moveRight();
                handleLaser();
            }
        }
    }




    @Override
    public void drawOn(DrawSurface d) {
        Rectangle rect = paddleBlock.getCollisionRectangle();

        int x = (int) rect.getUpperLeft().getX();
        int y = (int) rect.getUpperLeft().getY();
        int width = (int) rect.getWidth();
        int height = (int) rect.getHeight();
        d.setColor(Color.BLUE);
        d.fillRectangle(x, y, width, height);
        d.setColor(Color.WHITE);
        d.drawRectangle(x, y, width, height);
    }
    @Override
    public Rectangle getCollisionRectangle() {
        return paddleBlock.getCollisionRectangle();
    }
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {

        Rectangle rect = this.paddleBlock.getCollisionRectangle();
        double x = collisionPoint.getX();
        double left = rect.getUpperLeft().getX();
        double width = rect.getWidth();

        // חישוב אזור אמיתי
        double normalized = (x - left) / width;
        int relativeHit = (int)(normalized * 5) + 1;

        // הגנה
        if (relativeHit < 1) relativeHit = 1;
        if (relativeHit > 5) relativeHit = 5;

        // מהירות נוכחית
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();
        double speed = Math.sqrt(dx*dx + dy*dy);
        // === DEBUG PRINTS ===
        System.out.println("=== PADDLE HIT DEBUG ===");
        System.out.println("collisionX: " + x);
        System.out.println("paddleLeft: " + left);
        System.out.println("normalized (0-1): " + normalized);
        System.out.println("relativeHit (1-5): " + relativeHit);
        System.out.println("originalSpeed: " + speed);
        System.out.println("originalVelocity: dx=" + dx + ", dy=" + dy);
        Velocity newVel;
        switch (relativeHit) {
            case 1:
                newVel = Velocity.fromAngleAndSpeed(Math.toRadians(240), speed);
                System.out.println("→ Zone 1: angle 240°");
                break;

            case 2:
                newVel = Velocity.fromAngleAndSpeed(Math.toRadians(210), speed);
                System.out.println("→ Zone 2: angle 210°");
                break;

            case 3:
                newVel = new Velocity(dx, -Math.abs(dy));
                System.out.println("→ Zone 3: straight up");
                break;

            case 4:
                newVel = Velocity.fromAngleAndSpeed(Math.toRadians(300), speed);
                System.out.println("→ Zone 4: angle 330°");
                break;

            case 5:
            default:
                newVel = Velocity.fromAngleAndSpeed(Math.toRadians(330), speed);
                System.out.println("→ Zone 5: angle 330°");
                break;
        }
        double safeY = rect.getUpperLeft().getY() - hitter.getR();
        hitter.setCenter(new Point(hitter.getX(), safeY));
        SoundSystem.play(Sounds.BLIP);
        return newVel;
    }
    public void expand(double factor) {
        Rectangle rect = this.getCollisionRectangle();
        if (!isModified) {
            originalWidth = rect.getWidth();
            isModified = true;
        }
        double newWidth = rect.getWidth() * factor;
        double centerX = rect.getUpperLeft().getX() + rect.getWidth() / 2;
        double y = rect.getUpperLeft().getY();
        double newUpperLeftX = centerX - (newWidth / 2);
        this.paddleBlock = new Block(new Rectangle(new Point(newUpperLeftX, y), newWidth, rect.getHeight()), 1, 7,false);
        this.paddleBlock.setColor(Colors.ORANGE);
    }
    public void restoreSize() {
        if (!isModified) return;
        Rectangle rect = this.getCollisionRectangle();
        double centerX = rect.getUpperLeft().getX() + rect.getWidth() / 2;
        double y = rect.getUpperLeft().getY();
        double newUpperLeftX = centerX - (originalWidth / 2);
        this.paddleBlock = new Block(new Rectangle(new Point(newUpperLeftX, y), originalWidth, rect.getHeight()), 1, 7,false);
        this.paddleBlock.setColor(Colors.ORANGE);
        isModified = false;
    }
    public void shrink() {
        Rectangle rect = this.getCollisionRectangle();
        if (!isModified) {
            originalWidth = rect.getWidth();
            isModified = true;
        }
        double newWidth = rect.getWidth() * 0.6;
        double centerX = rect.getUpperLeft().getX() + rect.getWidth() / 2;
        double y = rect.getUpperLeft().getY();
        double newUpperLeftX = centerX - (newWidth / 2);
        this.paddleBlock = new Block(new Rectangle(new Point(newUpperLeftX, y), newWidth, rect.getHeight()), 1, 7,false);
        this.paddleBlock.setColor(Color.RED);
    }
    public void addToGamelevel(GameLevel game) {
        game.addCollidable(this);
        game.addSprite(this);
    }
    public void enableLaserMode() {
        laserMode = true;
        laserCooldown = 0;
    }
    private void restore() {
        if (disabled && disabledFrames <= 0) {
            disabled = false;
            game.addSprite(this);
            game.addCollidable(this);
        }
    }
    private void handleLaser() {
        if (!laserMode) return;

        if (laserCooldown <= 0) {
            fireLasers();
            laserCooldown = 12;
        }
        laserCooldown--;
    }

    public void disableLaserMode() {
        laserMode = false;
    }
    private void fireLasers() {
        Rectangle rect = this.getCollisionRectangle();
        double centerX = rect.getUpperLeft().getX() + rect.getWidth() / 2;
        double laserX = centerX - 2;  // כי רוחב הלייזר הוא 4
        double laserY = rect.getUpperLeft().getY() - 12;
        LaserShot laser = new LaserShot(new Point(laserX, laserY), game);
        game.addSprite(laser);
        game.addCollidable(laser);
    }

}
