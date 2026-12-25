package Levels;
import Boss.BossEntity;
import Blocks.*;
import Game.GameLevel;
import Game.Sprite;
import Game.Velocity;
import Blocks.Block;

import java.util.List;

public interface LevelInformation {

    int numberOfBalls();

    List<Velocity> initialBallVelocities();

    int paddleSpeed();

    int paddleWidth();

    String levelName();

    Sprite getBackground();

    List<Block> blocks();

    int numberOfBlocksToRemove();
    BlockDropConfig getDropConfig();
    default BossEntity getBoss(GameLevel game) {
        return null; // ברירת מחדל — אין בוס
    }
}
