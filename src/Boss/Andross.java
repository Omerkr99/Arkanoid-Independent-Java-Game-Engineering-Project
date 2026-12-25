package Boss;

import Effects.BigExplosionEffect;
import Game.*;
import Game.Point;
import Game.Rectangle;
import Engine.DrawSurface;
import Engine.Polygon;
import javafx.scene.paint.Color;


public class Andross implements Sprite, BossEntity {
    private double baseX;
    private double baseY;

    private boolean defeated = false;
    private boolean deathFinished = false;

    private int currentPhase = 0; // 0 = לפני פאזה, 1 = פאזה 1, 2 = פאזה 2
    private int attackCooldown = 0;

    private int animTimer = 0;
    // ================= Laser firing visuals =================
    private boolean isFiringLaser = false;
    private int shakeTimer = 0;

    // פתיחת פה
    private double mouthOpenFactor = 0.0; // 0 = סגור, 1 = פתוח

    // שיקשוק
    private static final int SHAKE_INTENSITY = 4;


    private GameLevel game;
    private BossEye leftEye;
    private BossEye rightEye;

    private Polygon face, mouth;
    private Rectangle hitBox;

    private final int maxHp = 20;
    private int hp = maxHp;

    // ✅ נשאיר alive לציור/התנהגות כללית, אבל לא נשתמש בו ל-isDefeated
    private boolean alive = true;

    private double dx = 1.5;
    private double minX, maxX;

    //==============Phases===================
    private AndrossBossState state = AndrossBossState.NORMAL;

    private int attackTimer = 0;
    private int attackCount = 0;

    private boolean phase1Triggered = false;
    private boolean phase2Triggered = false;

    private double rotation = 0;
    private boolean exploded = false;

    // ✅ חדש: טיימר לסיקוונס מוות
    private int dyingTimer = 200;
    private static final int DYING_TIME = 180; // 3 שניות ב-60fps

    //=============Phases==================
    public Andross(int x, int y, int size, double minX, double maxX, GameLevel game) {
        this.game = game;
        this.minX = minX;
        this.maxX = maxX;

        hitBox = new Rectangle(new Point(x, y), size, size);

        this.baseX = x;
        this.baseY = y;

        face = new Polygon();
        mouth = new Polygon();

        leftEye  = new BossEye(this);
        rightEye = new BossEye(this);

        syncGraphics();
    }

    public void setGame(GameLevel game) {
        this.game = game;
    }
    public GameLevel getGame() {
        return game;
    }

    @Override
    public void timePassed() {

        if (!alive && state != AndrossBossState.DYING) return;

       //====PHASE FOR LIFE=======
        if (hp <= maxHp / 3) {
            currentPhase = 2;
        } else if (hp <= maxHp * 2 / 3) {
            currentPhase = 1;
        } else {
            currentPhase = 0;
        }

        //attack cycle
        if (state == AndrossBossState.NORMAL) {

            attackCooldown++;

            int interval =
                    (currentPhase == 1) ? 7 * 60 :
                            (currentPhase == 2) ? 5 * 60 :
                                    Integer.MAX_VALUE;

            if (attackCooldown >= interval) {

                if (currentPhase == 1) {
                    startMouthAttack(1); // קו אחד
                }

                if (currentPhase == 2) {
                    startMouthAttack(3); // שלושה קווים
                }

                attackCooldown = 0;
            }
        }


        //State Machine

        switch (state) {

            case NORMAL -> moveNormally();

            case CHARGING -> {
                attackTimer--;
                if (attackTimer <= 0) {
                    fireMouthBeams();
                    state = AndrossBossState.FIRING;
                    attackTimer = 90;
                }
            }

            case FIRING -> {
                attackTimer--;
                mouthOpenFactor = Math.min(1.0, mouthOpenFactor + 0.08);
                applyShake();
                syncGraphics();
                if (attackTimer <= 0) {
                    endMouthAttack();
                    state = AndrossBossState.COOLDOWN;
                    attackTimer = 120;
                }
            }
            case COOLDOWN -> {
                attackTimer--;
                if (attackTimer <= 0) {
                    state = AndrossBossState.NORMAL;
                }
            }

            case DYING -> {

                leftEye.hide();
                rightEye.hide();
                hitBox = hitBox.translate(-4, 3);
                rotation += 0.05;
                syncGraphics();
                if (!exploded) {
                    game.startBossDeathSequence();
                    game.addSprite(new BigExplosionEffect((int) getCenter().getX(), (int) getCenter().getY()));
                    exploded = true;
                }
                dyingTimer--;
                System.out.println("DYING frame: " + dyingTimer);
                if (dyingTimer <= 0) {
                    finishDeath();
                }
            }
        }
    }

    public Point getCenter() {
        return hitBox.getCenter();
    }

    private void syncGraphics() {
        double x = hitBox.getUpperLeft().getX();
        double y = hitBox.getUpperLeft().getY();
        int size = (int) hitBox.getWidth();

        face.reset();
        face.addPoint((int) x, (int) y);
        face.addPoint((int) x + size, (int) y);
        face.addPoint((int) x + size, (int) y + size);
        face.addPoint((int) x, (int) y + size);
        double mouthHeight = 15 + 30 * mouthOpenFactor;
        mouth.reset();
        mouth.addPoint((int) x + 40, (int) y + 100);
        mouth.addPoint((int) x + 100, (int) y + 100);
        mouth.addPoint((int) x + 100, (int) y + 100 + (int) mouthHeight);
        mouth.addPoint((int) x + 40, (int) y + 100 + (int) mouthHeight);

        leftEye.updatePosition(x + size * 0.3, y + size * 0.3);
        rightEye.updatePosition(x + size * 0.7, y + size * 0.3);
    }

    @Override
    public void drawOn(DrawSurface d) {

        if (!alive && state != AndrossBossState.DYING) return;
        d.setColor(Color.GRAY);
        d.fillPolygon(face);

        d.setColor(Color.BLACK);
        d.fillPolygon(mouth);
        if (isFiringLaser) {
            drawAngryEyebrows(d);
        }
        d.setColor(Color.RED);
        int barWidth = (int) ((hp / (double) maxHp) * hitBox.getWidth());
        d.fillRectangle((int) hitBox.getUpperLeft().getX(), (int) hitBox.getUpperLeft().getY() - 10, barWidth, 6);}

    public void damage(int amount, Point hitPoint) {

        if (defeated) return;
        hp -= amount;
        if (hp > 0) {
            game.onBossDamaged(this, hitPoint);
            return;
        }
        hp = 0;
        defeated = true;
        state = AndrossBossState.DYING;
        dyingTimer = DYING_TIME;

    }

    @Override
    public void addPartsToGame() {
        game.addSprite(leftEye);
        game.addCollidable(leftEye);

        game.addSprite(rightEye);
        game.addCollidable(rightEye);
    }

    private void moveNormally() {
        baseX += dx;
        if (baseX <= minX) dx = Math.abs(dx);
        if (baseX + hitBox.getWidth() >= maxX) dx = -Math.abs(dx);
        hitBox = new Rectangle(new Point(baseX, baseY), hitBox.getWidth(), hitBox.getHeight());
        syncGraphics();
    }


    private void startMouthAttack(int beams) {
        state = AndrossBossState.CHARGING;
        attackTimer = 60;
        attackCount = beams;

        leftEye.hide();
        rightEye.hide();
    }

    private void fireMouthBeams() {

        isFiringLaser = true;
        shakeTimer = 0;

        Point mouth = getMouthCenter();

        game.addSprite(new BossMouthBeam(mouth.getX(), mouth.getY(), false, game));

        if (currentPhase == 2) {
            game.addSprite(new BossMouthBeam(mouth.getX(), mouth.getY(), true, game));
        }

    }
    private void finishDeath() {

        leftEye.removeFromGame();
        rightEye.removeFromGame();
        deathFinished = true;
        state = AndrossBossState.Dead;
        game.removeSprite(this);

    }


    @Override
    public boolean isDeathAnimationFinished() {
        return deathFinished;
    }
    @Override
    public boolean isDefeated() {
        return defeated;
    }
    private static final double SHAKE_AMPLITUDE_Y = 8;   // כמה למעלה/למטה
    private static final double SHAKE_AMPLITUDE_X = 3;   // רעד קל לצדדים
    private static final double SHAKE_SPEED = 0.35;      // קצב אחיד (הקאה)

    private void applyShake() {
        shakeTimer++;
        double offsetY = Math.sin(shakeTimer * SHAKE_SPEED) * SHAKE_AMPLITUDE_Y;
        hitBox = new Rectangle(new Point(baseX , baseY + offsetY), hitBox.getWidth(), hitBox.getHeight());
    }

    private void endMouthAttack() {
        isFiringLaser = false;
        mouthOpenFactor = 0;
        shakeTimer = 0;
        hitBox = new Rectangle(new Point(baseX, baseY), hitBox.getWidth(), hitBox.getHeight());
        leftEye.show();
        rightEye.show();
        state = AndrossBossState.NORMAL;
    }

    private void drawAngryEyebrows(DrawSurface d) {
        d.setColor(Color.BLACK);

        // גבה שמאל
        d.drawLine((int)(leftEye.getX() - 10), (int)(leftEye.getY() - 15), (int)(leftEye.getX() + 10), (int)(leftEye.getY() - 5));
        // גבה ימין
        d.drawLine((int)(rightEye.getX() + 10), (int)(rightEye.getY() - 15), (int)(rightEye.getX() - 10), (int)(rightEye.getY() - 5));
    }
    private Point getMouthCenter() {
        double x = hitBox.getUpperLeft().getX();
        double y = hitBox.getUpperLeft().getY();

        double mouthX = x + hitBox.getWidth() / 2;
        double mouthY = y + 100 + (15 + 30 * mouthOpenFactor) * 0.8;

        return new Point(mouthX, mouthY);
    }

}
