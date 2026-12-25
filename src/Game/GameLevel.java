package Game;

import Boss.BossEntity;
import PowerUps.*;
import Effects.*;
import Ui.LifeCounterSprite;
import Ui.ScoreSprite;
import Engine.DrawSurface;
import Screens.*;
import Engine.GUI;
import Engine.KeyboardSensor;
import java.util.ArrayList;
import java.util.List;
import Entities.*;
import Blocks.*;
import Levels.*;
import Sounds.*;
import javafx.scene.paint.Color;
public class GameLevel implements Animation {
    private enum SpawnReason {
        RESPAWN,
        MULTIBALL
    }

    private boolean waitingForRespawn = false;
    private boolean soundKeyHeld = false;

    private int respawnDelayFrames = 0;
    private static final int RESPAWN_DELAY = 60; // שנייה
    private PaddleDeathEffect activePaddleDeath = null;
    private boolean paddleDead = false;
    private int paddleRespawnDelay = 0;
    private static final int PADDLE_RESPAWN_DELAY = 60;

    private enum GameState { RUNNING, VICTORY_PENDING }
    private GameState gameState = GameState.RUNNING;
    private LifeCounterSprite lifeCounter;
    private boolean stop = false;
    private BlockRemover blockRemover;
    private Counter remainingBalls;
    private ScoreTrackListener scoreListener;
    // ===== Boss death sequence =====
    private boolean bossDeathStarted = false;
    private int bossDeathFramesLeft = 0;
    private static final int BOSS_DEATH_TOTAL_FRAMES = 180; // כמה זמן להחזיק לפני סיום שלב (3 שניות)
    private int enemyBlocksAmount;
    private BossEntity boss;
    private int bossPowerUpTimer = 0;
    private AnimationManager animations = new AnimationManager();
    private int globalOffsetX = 0;
    private int globalOffsetY = 0;
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private PowerUpManager powerUpManager;
    private GUI gui;
    private EntityManager entities;
    private LevelInformation levelInfo;
    private BlockDropConfig dropConfig = new BlockDropConfig();
    public enum RunStatus { WIN, LOSE }
    private RunStatus lastRunStatus = RunStatus.LOSE;
    private Ball primaryBall = null;

    public Ball getPrimaryBall() {
        return primaryBall;
    }
    private void updatePrimaryBall() {
        if (primaryBall == null || !entities.getBalls().contains(primaryBall)) {
            if (!entities.getBalls().isEmpty()) {
                primaryBall = entities.getBalls().get(0);
            } else {
                primaryBall = null;
            }
        }
    }

    public GameLevel(LevelInformation levelInfo, GUI gui, Counter scoreCounter) {

        this.levelInfo = levelInfo;
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.gui = gui;
        this.remainingBalls = new Counter(3);
        this.enemyBlocksAmount = 0;
        this.powerUpManager = new PowerUpManager(this);
        this.scoreListener = new ScoreTrackListener(scoreCounter);
        this.blockRemover  = new BlockRemover(this);
        SoundLoader.loadAllSounds();
        SoundIcon.loadIcons();
        this.entities = new EntityManager();   // ★ NEW
    }
    //===============Getter/Setters========================================//
    public BlockRemover getBlockRemover() {
        return blockRemover;
    }

    public AnimationManager getAnimations() {
        return animations;
    }

    public ScoreTrackListener getScoreListener() {
        return scoreListener;
    }

    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }
    public BlockDropConfig getDropConfig() {
        return dropConfig;
    }

    public void removeSprite(Sprite s) {
        sprites.removeSprite(s);
    }

    public void removeCollidable(Collidable c) {
        environment.removeCollidable(c);
    }

    public void decreaseBlockNumber()
    {
        if (this.enemyBlocksAmount > 0)
        {
            this.enemyBlocksAmount--;
        }
    }
    // ===== Paddle death sequence =====
    private boolean paddleDeathActive = false;
    private TemporalEffect paddleDeathEffect = null;

    public int getEnemyBlocksAmount() {
        return enemyBlocksAmount;
    }
    public void increaseBlockNumber() {
        this.enemyBlocksAmount++;
    }

    public Counter getRemainingBalls() {
        return remainingBalls;
    }
    public LevelInformation getLevelInfo()
    {
        return levelInfo;
    }

    public GameEnvironment getEnvironment() {
        return environment;
    }

    public PowerUpManager getPowerUpManager()
    {
        return powerUpManager;
    }

    public EntityManager getEntities() {
        return entities;
    }

    public void initialize() {

        SoundPreloader.preload();
        this.sprites.addSprite(levelInfo.getBackground());

        // --- בלוקים מהשלב ---
        Level level = (Level) levelInfo;
        List<Block> blocks = level.buildBlocks(this);
        level.configureObjectives(blocks);
        addListenersToBlocks(blocks);
         // ⭐ עכשיו סופרים
        for (Block b : blocks) {
            if (b.isObjective()) {
                increaseBlockNumber();
            }
        }
        //===========polygon================
        this.boss = levelInfo.getBoss(this);

        if (this.boss != null) {
            addSprite((Sprite) this.boss);
            boss.addPartsToGame();
        }
        //===========polygon================

        System.out.println("Objectives in level: " + this.enemyBlocksAmount);
        // --- קירות ---
        WallBlock topWall    = new WallBlock(new Rectangle(new Point(0,0), 800, 20), 0, 6);
        WallBlock leftWall   = new WallBlock(new Rectangle(new Point(0,0), 20, 600), 0, 6);
        WallBlock rightWall  = new WallBlock(new Rectangle(new Point(780,0), 20,600), 0, 6);

        WallBlock[] walls = {topWall, leftWall, rightWall};
        for (Block w : walls) {
            w.setColorByType(8);
            w.addToGame(this);
            entities.addBlock(w);
        }
        // --- DeathWall ---
        Block deathWall = new InvisibleDeathBlock(new Rectangle(new Point(0, 590), 800, 20));
        deathWall.setType(0);
        BallRemover ballRemover = new BallRemover(this);
        deathWall.addHitListener(ballRemover);
        deathWall.addToGame(this);
        entities.addBlock(deathWall);
        // --- Paddle ---
        KeyboardSensor keyboard = this.gui.getKeyboardSensor();
        int paddleWidth = levelInfo.paddleWidth();
        int paddleSpeed = levelInfo.paddleSpeed();
        int paddleX = (gui.getDrawSurface().getWidth() - paddleWidth) / 2;
        int paddleY = gui.getDrawSurface().getHeight() - 30;
        Rectangle paddleRect = new Rectangle(new Point(paddleX, paddleY), paddleWidth, 15);
        Paddle paddle = new Paddle(paddleRect, keyboard,this, paddleSpeed);
        powerUpManager = new PowerUpManager(this);
        paddle.addToGamelevel(this);
        entities.setPaddle(paddle);
        // --- Ball ---
        for (Velocity v : levelInfo.initialBallVelocities()) {
            Ball ball = new Ball(new Point(300, 400), 7, Color.BLUE);
            ball.setVelocity(v);
            ball.setEnvironment(environment);
            addSprite(ball);
            entities.addBall(ball);
        }
        //==============power up CHECK!!!!!!!!!!======
        PowerUp test = new PowerUp_LaserPaddle(new Rectangle(new Point(400, 200), 30, 30), this);
        addSprite(test);
        addCollidable(test);
        this.getEntities().addPowerUp(test);
        // --- scoreboard ---
        Rectangle lifeRect = new Rectangle(new Point(580, 0), 200, 40);
        lifeCounter = new LifeCounterSprite(remainingBalls, lifeRect);
        lifeCounter.addToGameLevel(this);
        this.addSprite(lifeCounter);
        Rectangle board = new Rectangle(new Point(0,0), 200, 40);
        ScoreSprite scoreboard = new ScoreSprite(this.scoreListener, board);
        scoreboard.addToGameLevel(this);
    }
    public RunStatus run() {
        this.lastRunStatus = RunStatus.LOSE;
        this.stop = false;

        AnimationRunner runner = new AnimationRunner(this.gui, 60);
        runner.run(this);   // ← פה קורה כל המשחק

        return lastRunStatus;
    }
    @Override
    public void doOneFrame(DrawSurface d) {
        // 1️⃣ עדכון ספרייטים
        sprites.notifyAllTimePassed();

        // 2️⃣ Multiball
        updatePrimaryBall();

       // 3️⃣ כדורים + אפקטים
        for (Ball b : new ArrayList<>(entities.getBalls())) {
            boolean wasSlowed = b.isSlowed();
            b.tickSlow();

            if (b.isSlowed()) {
                Velocity v = b.getVelocity();
                animations.addEffect(
                        new TrailEffect(b.getX(), b.getY(), b.getR(), b.getColor(), v)
                );
            }

            if (wasSlowed && !b.isSlowed()) {
                animations.addEffect(new SlowEndEffect(b.getX(), b.getY()));
            }

            b.tickFire();
            if (b.isFireActive()) {
                Velocity v = b.getVelocity();
                animations.addEffect(new FireParticle(b.getX(), b.getY(), v));
            }
        }
        // 4️⃣ Boss PowerUps
        if (boss != null && !boss.isDefeated()) {
            bossPowerUpTimer++;
            if (bossPowerUpTimer % (60 * 7) == 0) {
                spawnRandomBossPowerUp();
            }
        }
        // 5️⃣ Paddle death
        if (paddleDead) {
            activePaddleDeath.timePassed();
            if (activePaddleDeath.isFinished()) {
                activePaddleDeath = null;
                paddleDead = false;
                startPaddleRespawn();
            }
        }
        // 6️⃣ PowerUps
        checkPowerUpCollisions();
        powerUpManager.update(1.0 / 60.0);
        // 7️⃣ איבוד כדורים
        if (entities.getBalls().isEmpty() && !waitingForRespawn) {
            waitingForRespawn = true;
            respawnDelayFrames = RESPAWN_DELAY;
            remainingBalls.decrease(1);
            lifeCounter.pulse();
        }

        if (waitingForRespawn) {
            respawnDelayFrames--;
            if (respawnDelayFrames <= 0) {
                if (remainingBalls.getValue() <= 0) {
                    lastRunStatus = RunStatus.LOSE;
                    stop = true;
                    return;
                }
                spawnNewBall(SpawnReason.RESPAWN);
                waitingForRespawn = false;
            }
        }
        //============Sound Icon management=============
            KeyboardSensor keyboard = gui.getKeyboardSensor();
            if (keyboard.isPressed(KeyboardSensor.SPACE_KEY)) {
                if (!soundKeyHeld) {
                    SoundSystem.cycle();
                    SoundIcon.animatePress();
                    soundKeyHeld = true;
                }
            } else {
                soundKeyHeld = false;
            }
        if (keyboard.isPressed("p")||keyboard.isPressed("פ")) {
            AnimationRunner runner = new AnimationRunner(gui, 60);
            runner.run(new KeyPressStopAnimation(keyboard, KeyboardSensor.SPACE_KEY, new PauseScreen()));
            runner.run(new CountdownAnimation(3, 3, sprites));
        }
        // 8️⃣ Respawn פאדל
        if (paddleRespawnDelay > 0) {
            paddleRespawnDelay--;
            if (paddleRespawnDelay == 0) {
                respawnPaddle();
            }
        }
        // 9️⃣ אנימציות
        animations.updateAll();
        // 🔟 ציור (שים לב: אין gui.show!)
        sprites.drawAllOn(d, globalOffsetX, globalOffsetY);
        animations.drawAll(d);
        SoundIcon.draw(d);
        // 1️⃣1️⃣ תנאי ניצחון
        if (boss != null) {
            if (boss.isDeathAnimationFinished()) {
                scoreListener.endGameScore();
                lastRunStatus = RunStatus.WIN;
                stop = true;
            }
        } else if (enemyBlocksAmount == 0) {
            scoreListener.endGameScore();
            lastRunStatus = RunStatus.WIN;
            stop = true;
        }
    }
    @Override
    public boolean shouldStop() {
        return stop;
    }
    private void addListenersToBlocks(List<Block> blocks) {
        for (Block block : blocks) {
            // ניקוד — פעם אחת בלבד!
            block.addHitListener(this.scoreListener);
            // הורדת בלוק
            block.addHitListener(this.blockRemover);
            block.addHitListener(new FireBlockEffectListener(this));
            // הורדת כדור (אם זה בלוק מוות)
            if (block.getType()== 6) {
                block.addHitListener(new BallRemover(this));
            }
        }
    }
    public void applyFireEffect(Ball ball, int frames) {
        ball.applyFire(frames);
    }
    private void checkPowerUpCollisions() {

        Paddle paddle = this.entities.getPaddle();
        if (paddle == null) return;
        Rectangle paddleRect = paddle.getCollisionRectangle();

        for (PowerUp p : new ArrayList<>(this.entities.getPowerUps())) {
            if (p.intersects(paddleRect)) {
                p.onPaddleCollision();
            }
        }
    }
    public void spawnPowerUp(PowerUp p) {
        SoundSystem.play(Sounds.POWERUP);
        this.addSprite(p);
        this.addCollidable(p);
        this.entities.addPowerUp(p);
    }
    public void spawnNewBall(SpawnReason reason) {

        if (reason == SpawnReason.RESPAWN) {
            if (!entities.getBalls().isEmpty()) {
                return;
            }
        }
        // Multiball חוקי רק אם יש לפחות כדור אחד
        if (reason == SpawnReason.MULTIBALL) {
            if (entities.getBalls().isEmpty()) {
                return;
            }
        }
        Point start = getBallSpawnPoint();
        Ball ball = new Ball(start, 7, Color.BLUE);
        ball.setEnvironment(this.environment);
        addSprite(ball);
        entities.addBall(ball);
        Velocity inherit = null;
        if (primaryBall != null && entities.getBalls().contains(primaryBall)) {
            inherit = primaryBall.getVelocity();
        }
        final Velocity releaseVelocity = (inherit != null) ? inherit : new Velocity(0, -5);

        if (reason == SpawnReason.RESPAWN) {

            ball.setVelocity(0, 0);
            primaryBall = ball;
            animations.addEffect(new BallSpawnEffect((int) start.getX(), (int) start.getY())
            {
                        @Override
                        public void timePassed()
                        {
                            super.timePassed();
                            if (isFinished()) {
                                // 🚀 שחרור הכדור
                                ball.setVelocity(releaseVelocity);}}});
        }
        // =========================
        // MULTIBALL – יוצא מיד
        // =========================
        else if (reason == SpawnReason.MULTIBALL) {
            ball.setVelocity(releaseVelocity);
            // primaryBall לא משתנה
        }
        // =========================
        // DEBUG
        // =========================
        System.out.println("Spawned ball (" + reason + "), balls=" + entities.getBalls().size() + ", lives=" + remainingBalls.getValue());
    }



    public void removeObjectiveBlock(Block b) {
        if (b.isObjective()) {
            b.setObjective(false);
            decreaseBlockNumber();
        }
    }
    public void onBossDamaged(BossEntity boss, Point hitPoint) {
        // דוגמה: כל 5 פגיעות
        if (Math.random() < 0.25) {
            PowerUp p = powerUpManager.createRandomBossPowerUp(hitPoint.getX(), hitPoint.getY());
            if (p != null) {
                spawnPowerUp(p);
            }
        }
    }
    public void spawnBossPowerUp(int powerUpId) {
        Point pos = new Point(400, 120); // מרכז המסך, מעל הפאדל
        PowerUp p = PowerUpFactory.create(powerUpId, pos, this);
        if (p != null) {
            spawnPowerUp(p);
        }
    }
    public void spawnRandomBossPowerUp() {
        int[] ids = {PowerUpType.FIREBALL.getId(), PowerUpType.LASER.getId(), PowerUpType.MULTIBALL.getId()};
        int chosen = ids[(int)(Math.random() * ids.length)];
        spawnBossPowerUp(chosen);
    }

    public void startBossDeathSequence() {
        if (bossDeathStarted) return;
        bossDeathStarted = true;
        bossDeathFramesLeft = BOSS_DEATH_TOTAL_FRAMES;
        sprites.addSprite(new ScreenShakeEffect(this));
        animations.addEffect(new WhiteFadeEffect(gui.getDrawSurface().getHeight()));
    }
    public void setGlobalOffset(int dx, int dy) {
        this.globalOffsetX = dx;
        this.globalOffsetY = dy;
    }
    public void setGlobalYOffset(int dy) {
        this.globalOffsetY = dy;
    }
    public Point getBallSpawnPoint() {

        updatePrimaryBall();

        if (primaryBall != null) {
            return new Point(primaryBall.getX(), primaryBall.getY());
        }

        Paddle p = this.entities.getPaddle();
        if (p != null) {
            Rectangle pr = p.getCollisionRectangle();
            return new Point(pr.getUpperLeft().getX() + pr.getWidth() / 2, pr.getUpperLeft().getY() - 20);
        }
        return new Point(400, 400);
    }
    public void onPaddleDestroyed(TemporalEffect effect) {

        // 1️⃣ הוסף אפקט אנימציה
        animations.addEffect(effect);

        // 2️⃣ העלם פאדל
        Paddle paddle = entities.getPaddle();
        if (paddle != null) {
            removeSprite(paddle);
            removeCollidable(paddle);
            entities.setPaddle(null);
        }

        // 3️⃣ מחק כדורים כדי למנוע double life loss
        for (Ball b : new ArrayList<>(entities.getBalls())) {
            removeSprite(b);
            entities.removeBall(b);
        }

        // 4️⃣ איבוד חיים
        remainingBalls.decrease(1);
        lifeCounter.pulse();

        // 5️⃣ בדיקת Game Over
        if (remainingBalls.getValue() <= 0) {
            lastRunStatus = RunStatus.LOSE;
            return;
        }

        // 6️⃣ Respawn פאדל + כדור
        waitingForRespawn = true;
        respawnDelayFrames = RESPAWN_DELAY;

    }
    private void startPaddleRespawn() {
        remainingBalls.decrease(1);
        lifeCounter.pulse();
        if (remainingBalls.getValue() <= 0) {
            lastRunStatus = RunStatus.LOSE;
            return;
        }
        paddleRespawnDelay = RESPAWN_DELAY;

    }
    private void respawnPaddle() {

        KeyboardSensor keyboard = gui.getKeyboardSensor();
        Paddle paddle = new Paddle(keyboard, this);
        paddle.addToGamelevel(this);
        entities.setPaddle(paddle);
    }
    public int getFinalScore() {
        return scoreListener.getScore();
    }

}