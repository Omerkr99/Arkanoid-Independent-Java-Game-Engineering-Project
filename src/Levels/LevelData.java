package Levels;

import Blocks.BlockDropConfig;
import Game.Sprite;
import Game.Velocity;
import java.util.List;

public class LevelData {
    public String objective;
    public int bossSize;
    public int bossY;
    public double bossMinX;
    public double bossMaxX;

    // Meta
    public String name;
    public boolean isBoss = false;
    public String bossType;

    // Blocks
    public int blockWidth;
    public int blockHeight;
    public int startX;
    public int startY;
    public int verticalGap;
    public int[][] template;

    // Balls
    public int balls;
    public List<Velocity> velocities;

    // Paddle
    public int paddleSpeed;
    public int paddleWidth;

    // Extras
    public BlockDropConfig dropConfig;
    public Sprite background;
}
