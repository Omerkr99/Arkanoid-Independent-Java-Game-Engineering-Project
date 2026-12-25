package Boss;

import Effects.PaddleDeathAnimation;
import Effects.PaddleDeathEffect;
import Effects.PaddleDustFadeEffect;
import Game.*;
import Game.Point;
import Game.Rectangle;
import Engine.DrawSurface;
import Entities.Paddle;
import Sounds.SoundSystem;
import Sounds.Sounds;
import Effects.BeamEdgeImpact;
import javafx.scene.paint.Color;


public class BossMouthBeam implements Sprite {

    // ===============================
    // מצבי ה־Beam
    // ===============================
    private enum BeamState {
        CHARGING,
        EXPANDING,
        TRACKING,
        END
    }
    // ===== שליטה בזמנים (בפריימים) =====
    private static final int CHARGE_TIME   = 45;   // זמן אזהרה
    private static final int EXPAND_TIME   = 120;   // זמן התרחבות
    private static final int TRACK_TIME    = 60;  // זמן עקיבה
    private static final int SCREEN_LEFT  = 100;
    private static final int SCREEN_RIGHT = 800 - 100;

    private static final double EDGE_ZONE = 50;      // כמה קרוב זה "קצה"
    private static final int EDGE_COOLDOWN_FRAMES = 20; // ~⅓ שנייה ב־60fps
    private static final double EDGE_PUSH_STRENGTH = 0.04;

    private int edgeCooldown = 0;

    private final GameLevel game;
    private BeamState state = BeamState.CHARGING;

    // ===============================
    // מקור וזווית
    // ===============================

    private static final double ATTRACTION_RANGE_FACTOR = 1.5; // כפול רוחב פאדל
    private static final double ATTRACTION_SPEED = 0.01;       // איטי = מפחיד
    private static final double WOBBLE_STRENGTH = 0.004;       // רעד קל

    private final double originX;
    private final double originY;
    private BeamEdgeImpact edgeImpact = null;
    private int lastImpactX = Integer.MIN_VALUE;
    private PaddleDeathAnimation deathAnimation = null;
    private boolean alive = true;

    private double angle = Math.PI / 2;        // מתחיל ישר למטה
    private double targetAngle = angle;

    // ===============================
    // מידות
    // ===============================
    private final int length = 700;
    private int halfWidth = 1;
    private static final int MAX_HALF_WIDTH = 6;

    // ===============================
    // שליטה בזמן
    // ===============================
    private int timer = 0;
    private final boolean tracking;

    // ===============================
    // Edge effect – פעם אחת בלבד
    // ===============================
    private boolean edgeEffectSpawned = false;

    // ===============================
    // קונסטרקטור
    // ===============================
    public BossMouthBeam(double centerX, double startY, boolean tracking, GameLevel game) {
        this.game = game;
        this.tracking = tracking;
        this.originX = centerX;
        this.originY = startY;
    }

    // ===============================
    // לוגיקה (ורק לוגיקה!)
    // ===============================
    @Override
    public void timePassed() {

        Paddle paddle = game.getEntities().getPaddle();
        if (paddle == null) return;

        timer++;

        switch (state) {

            case CHARGING -> {
                halfWidth = 1;
                SoundSystem.play(Sounds.BossBeamCharge);
                if (timer >= CHARGE_TIME) {
                    timer = 0;
                    state = BeamState.EXPANDING;
                }
            }

            case EXPANDING -> {

                double progress = Math.min(1.0, timer / (double) EXPAND_TIME);
                halfWidth = 1 + (int)(progress * (MAX_HALF_WIDTH - 1));
                SoundSystem.play(Sounds.BOSS_BEAM_FIRE);
                if (progress >= 1.0 && !edgeEffectSpawned) {
                    spawnEdgeImpact();
                }
                updateEdgeImpact();
                attractBeamTowardPaddle(paddle);
                if (timer >= EXPAND_TIME) {
                    timer = 0;
                    state = tracking ? BeamState.TRACKING : BeamState.END;
                }
                if (hitsPaddle(paddle)) {
                    PaddleDustFadeEffect effect = new PaddleDustFadeEffect(paddle);
                    game.onPaddleDestroyed(effect);
                    SoundSystem.play(Sounds.EXPLOSION);
                    if (edgeImpact != null) {
                        game.removeSprite(edgeImpact);
                        edgeImpact = null;
                    }
                    paddle.disableLaserMode();
                    game.removeSprite(this);

                }
            }

            case TRACKING -> {
                SoundSystem.loop(Sounds.BOSS_BEAM_FIRE);
                // =========================
                // 1. Edge cooldown – נותנים לשחקן אוויר
                // =========================
                if (edgeCooldown > 0) {
                    edgeCooldown--;
                    // בזמן cooldown לא עוקבים ולא נמשכים
                }

                // =========================
                // 2. זיהוי חנק בקצה → דחיפה נגדית
                // =========================
                else if (paddleNearEdge(paddle)) {
                    pushBeamAwayFromEdge(paddle);
                }

                // =========================
                // 3. מצב רגיל – רדיפה חכמה
                // =========================
                else {
                    trackToPaddle(paddle);
                    attractBeamTowardPaddle(paddle);
                }

                updateEdgeImpact();

                if (hitsPaddle(paddle)) {
                    PaddleDustFadeEffect effect = new PaddleDustFadeEffect(paddle);
                    game.onPaddleDestroyed(effect);
                    SoundSystem.play(Sounds.EXPLOSION);

                    if (edgeImpact != null) {
                        game.removeSprite(edgeImpact);
                        edgeImpact = null;
                    }

                    paddle.disableLaserMode();
                    game.removeSprite(this);
                    return;
                }

                // =========================
                // 5. סוף שלב TRACKING
                // =========================
                if (timer >= TRACK_TIME) {
                    SoundSystem.stop(Sounds.BOSS_BEAM_FIRE);
                    timer = 0;
                    state = BeamState.END;
                }
            }

            case END -> {
                if (edgeImpact != null) {
                    game.removeSprite(edgeImpact);
                    edgeImpact = null;
                }
                game.removeSprite(this);
            }
        }
    }


    @Override
    public void drawOn(DrawSurface d) {
        if (!alive) {
            deathAnimation.drawOn(d);
            return;
        }
        int x1 = (int) originX;
        int y1 = (int) originY;

        int x2 = (int) (originX + Math.cos(angle) * length);
        int y2 = (int) (originY + Math.sin(angle) * length);

        d.setColor(Color.RED);

        for (int i = -halfWidth; i <= halfWidth; i++) {
            int ox = (int)(-Math.sin(angle) * i);
            int oy = (int)( Math.cos(angle) * i);
            d.drawLine(x1 + ox, y1 + oy, x2 + ox, y2 + oy);
        }
    }

    // ===============================
    // בדיקת פגיעה בפאדל
    // ===============================
    private static final int FEAR_OFFSET = 30;
    private static final int COLLISION_MARGIN = 2; // מרווח קטן – feel טוב

    private boolean hitsPaddle(Paddle paddle) {

        Rectangle pr = paddle.getCollisionRectangle();

        // מקור הקרן
        double x1 = originX;
        double y1 = originY;

        // כיוון הקרן
        double dx = Math.cos(angle);
        double dy = Math.sin(angle);

        double effectiveLength = length - FEAR_OFFSET;

        // ─────────────────────────────
        // מוצאים נקודת קרן קרובה לפאדל
        // ─────────────────────────────
        double px = pr.getCenter().getX();
        double py = pr.getCenter().getY();

        double vx = px - x1;
        double vy = py - y1;

        double proj = vx * dx + vy * dy;
        proj = Math.max(0, Math.min(effectiveLength, proj));

        double closestX = x1 + dx * proj;
        double closestY = y1 + dy * proj;

        double rectLeft   = pr.getUpperLeft().getX();
        double rectRight  = rectLeft + pr.getWidth();
        double rectTop    = pr.getUpperLeft().getY();
        double rectBottom = rectTop + pr.getHeight();

        double dxRect = 0;
        if (closestX < rectLeft)  dxRect = rectLeft - closestX;
        if (closestX > rectRight) dxRect = closestX - rectRight;

        double dyRect = 0;
        if (closestY < rectTop)    dyRect = rectTop - closestY;
        if (closestY > rectBottom) dyRect = closestY - rectBottom;

        double distanceToRect =
                Math.sqrt(dxRect * dxRect + dyRect * dyRect);

        return distanceToRect <= halfWidth + COLLISION_MARGIN;
    }

    private void spawnEdgeImpact() {
        int wallY = 590;
        double t = (wallY - originY) / Math.sin(angle);
        int impactX = (int)(originX + Math.cos(angle) * t);
        edgeImpact = new BeamEdgeImpact(impactX, wallY);
        game.addSprite(edgeImpact);
        edgeEffectSpawned = true;
    }

    private void updateEdgeImpact() {
        if (edgeImpact == null) return;

        int wallY = 590;
        double t = (wallY - originY) / Math.sin(angle);
        int impactX = (int)(originX + Math.cos(angle) * t);
        impactX = Math.max(100, Math.min(800 -100, impactX));
        edgeImpact.updatePosition(impactX, wallY);
    }

    private void trackToPaddle(Paddle paddle) {
        Rectangle pRect = paddle.getCollisionRectangle();
        double px = pRect.getCenter().getX();
        double py = pRect.getUpperLeft().getY();

        double desiredAngle = Math.atan2(py - originY, px - originX);
        double diff = desiredAngle - angle;

        while (diff > Math.PI) diff -= Math.PI * 2;
        while (diff < -Math.PI) diff += Math.PI * 2;

        angle += diff * 0.03;
    }
    private void attractBeamTowardPaddle(Paddle paddle) {

        Rectangle pr = paddle.getCollisionRectangle();


        double beamEndX = originX + Math.cos(angle) * length;

        double paddleCenterX = pr.getCenter().getX();
        double xDistance = paddleCenterX - beamEndX;

        double attractionRange = pr.getWidth() * ATTRACTION_RANGE_FACTOR;


        if (Math.abs(xDistance) < attractionRange) {
            double desiredAngle = Math.atan2(pr.getUpperLeft().getY() - originY, paddleCenterX - originX);
            double diff = desiredAngle - angle;
            while (diff > Math.PI) diff -= Math.PI * 2;
            while (diff < -Math.PI) diff += Math.PI * 2;
            // wobble
            double wobble = Math.sin(System.currentTimeMillis() * 0.01) * WOBBLE_STRENGTH;
            angle += diff * ATTRACTION_SPEED + wobble;
        }
    }
    private boolean paddleNearEdge(Paddle paddle) {
        Rectangle r = paddle.getCollisionRectangle();
        double centerX = r.getCenter().getX();

        return centerX < SCREEN_LEFT + EDGE_ZONE ||
                centerX > SCREEN_RIGHT - EDGE_ZONE;
    }
    private void pushBeamAwayFromEdge(Paddle paddle) {

        Rectangle r = paddle.getCollisionRectangle();
        double paddleX = r.getCenter().getX();

        // אם השחקן בשמאל → דחיפה ימינה
        if (paddleX < SCREEN_LEFT + EDGE_ZONE) {
            angle += EDGE_PUSH_STRENGTH;
        }
        // אם השחקן בימין → דחיפה שמאלה
        else if (paddleX > SCREEN_RIGHT - EDGE_ZONE) {
            angle -= EDGE_PUSH_STRENGTH;
        }

        edgeCooldown = EDGE_COOLDOWN_FRAMES;
    }




}
