package Blocks;
import Game.Rectangle;
public class BlockTypeFactory {
    public static Block createBlock(BlockType type, Rectangle rect) {

        switch (type) {

            case BlockType.DEATH:
                return new DeathBlock(rect);

            case BlockType.SLOW:
                return new SlowBlock(rect);

            case BlockType.UNBREAKABLE:
                return new UnbreakableBlock(rect);

            case BlockType.BONUS:
                return new BonusBlock(rect);

            case BlockType.EXPLODING:
                return new ExplodingBlock(rect);

            case BlockType.NORMAL:
                return new NormalBlock(rect);

            default:
                return new Block(rect,1,1,false);
        }
    }
}


