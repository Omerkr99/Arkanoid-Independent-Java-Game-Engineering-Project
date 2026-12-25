package Levels;

import Game.*;
import Blocks.*;
import Game.Point;
import Game.Rectangle;
import Boss.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Level {

  // תבנית השלבים (0 = אין בלוק)
  protected int[][] template;

  protected int[][] PowerUptemplate;
  // רקע של השלב
  protected Sprite background;
  protected String levelName = "Unnamed Level";
  protected String levelObjective = "";

  // מימדי בלוק
  protected int blockWidth;
  protected int blockHeight;

  // נקודת התחלה לבניית הבלוקים
  protected int startX = 20;
  protected int startY = 80;
  protected BlockDropConfig dropConfig = new BlockDropConfig();
  // מרווח אנכי בין שורות בלוקים
  protected int verticalGap = 5;
  public abstract void configureObjectives(List<Block> blocks);

  // -------------------------------------------------------------------------
  // בנאי
  // -------------------------------------------------------------------------
  public Level(int blockWidth, int blockHeight) {
    this.blockWidth = blockWidth;
    this.blockHeight = blockHeight;
    defineTemplate();       // כל שלב יגדיר לעצמו template
  }
  // -------------------------------------------------------------------------
  // רקע
  // -------------------------------------------------------------------------
  public Sprite getBackground() {
    return background;
  }
  public void setBackground(Sprite background) {
    this.background = background;
  }
  // -------------------------------------------------------------------------
  // כל שלב חייב לספק template
  // -------------------------------------------------------------------------
  protected abstract void defineTemplate();

  // -------------------------------------------------------------------------
  // בניית בלוקים מה-template
  // -------------------------------------------------------------------------
  public List<Block> buildBlocks(GameLevel gameLevel) {
    List<Block> blocks = new ArrayList<>();
    int hGap = 1;  // רווח אופקי
    int vGap = 1;  // רווח אנכי
    for (int row = 0; row < template.length; row++) {
      for (int col = 0; col < template[row].length; col++) {
        int type = template[row][col];
        if (type == 0) {
          continue;
        }
        int x = startX + col * (blockWidth + hGap);
        int y = startY + row * (blockHeight + vGap);
        Rectangle rect = new Rectangle(new Point(x, y), blockWidth, blockHeight);
        Block block = BlockTypeFactory.createBlock(BlockType.fromInt(type), rect);
        block.setGame(gameLevel);
        block.addToGame(gameLevel);
        blocks.add(block);
      }
    }
    return blocks;
  }
  public List<Block> buildBlocksFromTemplate() {
    List<Block> blocks = new ArrayList<>();
    for (int row = 0; row < template.length; row++) {
      for (int col = 0; col < template[row].length; col++) {
        int type = template[row][col];
        if (type == 0) continue;
        int x = startX + col * blockWidth;
        int y = startY + row * blockHeight;
        Rectangle rect = new Rectangle(new Point(x, y), blockWidth, blockHeight);
        Block block = BlockTypeFactory.createBlock(BlockType.fromInt(type), rect);
        blocks.add(block);
      }
    }
    return blocks;
  }
  public String getLevelName() {
    return levelName;
  }

  public String getLevelObjective() {
    return levelObjective;
  }

  protected BlockDropConfig getDropConfig() {
    return dropConfig;
  }
  public List<Sprite> getExtraSprites(GameLevel game) {
    return new ArrayList<>();
  }
  public List<Object> getActors(GameLevel game) {
    return new ArrayList<>();
  }
  public BossEntity getBoss(GameLevel game) {
    return null;
  }

  public List<Collidable> getExtraCollidables(GameLevel game) {
    return new ArrayList<>();
  }
}
