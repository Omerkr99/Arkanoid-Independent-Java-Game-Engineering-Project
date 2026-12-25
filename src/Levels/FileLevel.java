package Levels;

import Blocks.*;
import Boss.Andross;
import Boss.BossEntity;
import Game.*;

import java.util.ArrayList;
import java.util.List;

public class FileLevel extends Level implements LevelInformation {

    private final LevelData data;

    public FileLevel(LevelData data) {
        super(data.blockWidth, data.blockHeight);

        this.data = data;

        this.template = data.template;
        this.background = data.background;
        this.levelName = data.name;

        this.startX = data.startX;
        this.startY = data.startY;
        this.verticalGap = data.verticalGap;
    }

    // --------------------------------------------------
    // Level (abstract)
    // --------------------------------------------------
    @Override
    protected void defineTemplate() {
        // ריק – ה־template נטען מקובץ
    }

    // --------------------------------------------------
    // LevelInformation
    // --------------------------------------------------
    @Override
    public int numberOfBalls() {
        return data.balls;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        return data.velocities != null
                ? data.velocities
                : new ArrayList<>();
    }

    @Override
    public int paddleSpeed() {
        return data.paddleSpeed;
    }

    @Override
    public int paddleWidth() {
        return data.paddleWidth;
    }

    @Override
    public String levelName() {
        return data.name;
    }

    @Override
    public Sprite getBackground() {
        return background;
    }

    @Override
    public List<Block> blocks() {
        return buildBlocksFromTemplate();
    }

    @Override
    public int numberOfBlocksToRemove() {
        return blocks().size();
    }

    @Override
    public BlockDropConfig getDropConfig() {
        return data.dropConfig;
    }
    @Override
    public BossEntity getBoss(GameLevel game) {
        if (!data.isBoss) return null;
        if ("ANDROSS".equals(data.bossType))
        {
            return new Andross((800 - data.bossSize) / 2, data.bossY, data.bossSize, data.bossMinX, data.bossMaxX, game);
        }
        return null;
    }

    // --------------------------------------------------
    // Custom logic (לא חלק מה-interface)
    // --------------------------------------------------
    @Override
    public void configureObjectives(List<Block> blocks) {
        for (Block b : blocks) {
            if (b.getType() == 1) {
                b.setObjective(true);
                b.setLaserDestructible(true);
                b.setLaserTransparent(false);
            }
        }
    }
}
