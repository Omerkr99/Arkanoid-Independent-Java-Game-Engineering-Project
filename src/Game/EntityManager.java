package Game;

import Entities.*;
import Blocks.*;
import PowerUps.*;
import java.util.ArrayList;
import java.util.List;

/**
 * EntityManager — מנהל ישויות מרכזי
 * מכיל רשימות לפי סוגי ה־Entities ומאפשר גישה ללא instanceof.
 */
public class EntityManager {

    // ====== רשימות ישויות ======
    private List<Ball> balls = new ArrayList<>();
    private List<Block> blocks = new ArrayList<>();
    private List<PowerUp> powerUps = new ArrayList<>();

    // ====== ישות יחידה ======
    private Paddle paddle;

    // ====== פעולות הוספה ======
    public void addBall(Ball b) {
        balls.add(b);
    }

    public void addBlock(Block b) {
        blocks.add(b);
    }

    public void addPowerUp(PowerUp p) {
        powerUps.add(p);
    }

    public void setPaddle(Paddle p) {
        this.paddle = p;
    }

    // ====== פעולות הסרה ======
    public void removeBall(Ball b) {
        balls.remove(b);
    }

    public void removeBlock(Block b) {
        blocks.remove(b);
    }

    public void removePowerUp(PowerUp p) {
        powerUps.remove(p);
    }

    // ====== Getters ======
    public List<Ball> getBalls() {
        return balls;
    }

    public List<Block> getBlocks() {
        return blocks;
    }

    public List<PowerUp> getPowerUps() {
        return powerUps;
    }

    public Paddle getPaddle() {
        return paddle;
    }

    // ====== ניהול כולל (ניקיון, איפוס) ======
    public void clearAll() {
        balls.clear();
        blocks.clear();
        powerUps.clear();
        paddle = null;
    }
    public void replaceBlock(Block oldB, Block newB) {
        int i = blocks.indexOf(oldB);
        if (i != -1) {
            blocks.set(i, newB);
        }
    }


}
