package Levels;
import PowerUps.*;
import Backround.SpaceBackground;
import Game.*;
import Blocks.*;
import java.util.ArrayList;
import java.util.List;
public class TestLevel extends Level implements LevelInformation {
    private BlockDropConfig dropConfig = new BlockDropConfig();
    public TestLevel() {
        super(90, 40);  // גודל בלוק בודד (רוחב, גובה)
        this.background = new SpaceBackground();

        defineTemplate();
        defineDropRates();
    }
    // ============================================================
    //  TEMPLATE — הגדרת LAYOUT של הבלוקים
    // ============================================================
    @Override
    protected void defineTemplate() {
        this.template = new int[][]{
                // 1 = Normal
                // 2 = Unbreakable
                // 3 = Bonus
                // 4 = Slow
                // 5 = Exploding
                // 6 = Death
                // 7 = Invisible
                // 0 = ריק

                {0,0,0,0,0,0,},
                {0,0,0,0,0,0,},
                {0,0,0,0,1,0,},
                {0,0,0,0,0,0,},
                {0,0,0,0,0,0,},
                {0,0,0,0,0,0,}
        };
    }
    // ============================================================
    // DROP TABLE — הסתברויות POWERUPS לפי סוג בלוק
    // ============================================================
    private void defineDropRates() {

        //=============How To Make Constraints========================
        // dropConfig.setDropRate(*Number*, PowerUpType.IDCALLPAOWERUP,Precentage/100);
        //Number=Block ID
        //IDCALLPOWERUP= In PowerUpFactory, use callback to put there...
        //מספר מ0-1 שקובע הסתברות פר כל אחד


        // NORMAL block = 1
        dropConfig.setDropRate(1, PowerUpType.EXPAND_PADDLE,   0.08);
        dropConfig.setDropRate(1, PowerUpType.SHRINK_PADDLE,   0.09);
        dropConfig.setDropRate(1, PowerUpType.FIREBALL, 0.04);
        dropConfig.setDropRate(1, PowerUpType.MULTIBALL,0.08);

        // BONUS block = 3
        dropConfig.setDropRate(3, PowerUpType.EXPAND_PADDLE,   0.20);
        dropConfig.setDropRate(3, PowerUpType.FASTBALL,  0.10);
        dropConfig.setDropRate(3, PowerUpType.MULTIBALL,0.25);

        // SLOW blocks = 4
        dropConfig.setDropRate(4, PowerUpType.LASER, 0.30);

        // EXPLODING block = 5
        dropConfig.setDropRate(5, PowerUpType.FIREBALL, 0.20);

        // UNBREAKABLE (2), INVISIBLE (7), DEATH (6) — ללא דרופים
    }
    // ============================================================
    //  BALL SETTINGS
    // ============================================================
    @Override
    public int numberOfBalls() {
        return 1;
    }
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> list = new ArrayList<>();
        list.add(Velocity.fromAngleAndSpeed(Math.toRadians(300), 4.5));
        return list;
    }
    // ============================================================
    //  PADDLE SETTINGS
    // ============================================================
    @Override
    public int paddleSpeed() {
        return 6;
    }

    @Override
    public int paddleWidth() {
        return 95;
    }

    // ============================================================
    //  BASIC LEVEL INFO
    // ============================================================
    @Override
    public String levelName() {
        return "Level 1 — Retro Awakening";
    }
    @Override
    public Sprite getBackground() {
        return this.background;
    }
    // ============================================================
    //  BLOCKS
    // ============================================================
    @Override
    public List<Block> blocks() {
        return this.buildBlocksFromTemplate();
    }
    @Override
    public int numberOfBlocksToRemove() {
        return blocks().size();
    }
    // ============================================================
    //  DROP CONFIG ACCESSOR
    // ============================================================
    @Override
    public BlockDropConfig getDropConfig() {
        return dropConfig;
    }

    //==========Setting per level Objective============//
    //explanation= this is for setting up the current objective specific for every level--if the game is gonna be objective based game//
    // 1 = Normal
    // 2 = Unbreakable
    // 3 = Bonus
    // 4 = Slow
    // 5 = Exploding
    // 6 = Death
    // 7 = Invisible
    // 0 = ריק
    //    if (b.getType() ==1)// משמע שרק הסוג 1 יהיה רלוונטי לסיום השלב
    //    {
    //        b.setObjective(true);
    //    }

    @Override
    public void configureObjectives(List<Block> blocks) {
        for (Block b : blocks)
        {
            // רק Normal blocks משפיעים על סיום שלב
            if (b.getType() == 1) {
                b.setObjective(true);
                b.setLaserDestructible(true);
                b.setLaserTransparent(false);
            }
            // לייזר הורס רק בלוקים רגילים
            if (b.getType()==2)
            {
                b.setObjective(false);
                b.setLaserDestructible(true);
                b.setLaserTransparent(false);
            }
            if (b.getType() == 3) {
                b.setObjective(false);
                b.setLaserDestructible(true);
                b.setLaserTransparent(false);
            }
            if (b.getType() == 5) {
                b.setObjective(false);
                b.setLaserDestructible(true);
                b.setLaserTransparent(false);
            }
            if (b.getType() == 6) {
                b.setObjective(false);
                b.setLaserDestructible(true);
                b.setLaserTransparent(false);
            }
        }
    }



}
