package Ui;
import Fonts.*;
import Game.GameLevel;
import Game.Rectangle;
import Game.ScoreTrackListener;
import Game.Sprite;
import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class ScoreSprite implements Sprite {

     private ScoreTrackListener scoreTracker;
     private Rectangle rect;

     public ScoreSprite(ScoreTrackListener scoreTracker, Rectangle rect) {
          this.scoreTracker = scoreTracker;
          this.rect = rect;
     }

     @Override
     public void drawOn(DrawSurface d) {

          int x = (int) rect.getUpperLeft().getX();
          int y = (int) rect.getUpperLeft().getY();
          int width  = (int) rect.getWidth();
          int height = (int) rect.getHeight();

          // רקע ו-border
          d.setColor(Color.BLUE);
          for (int i = 0; i < 3; i++) {
               d.drawRectangle(x - i, y - i, width + 2 * i, height + 2 * i);
          }

          d.setColor(Color.WHITE);
          d.fillRectangle(x, y, width, height);

          // ────────────────────────────
          //      ציור SCORE (קבוע)
          // ────────────────────────────
          String label = "SCORE";
          int labelX = x + 10;
          int labelY = y + height / 2 - 8;

          PixelFont.drawText(d, labelX, labelY, label, 2, Color.BLACK);

          // ────────────────────────────
          //       ציור המספר (דינמי)
          // ────────────────────────────
          String val = String.valueOf(scoreTracker.getScore());

          // רוחב הספרות בפועל
          int digitWidth = PixelFont.widthOf(val, 4);

          // המיקום שבו המספר מתחיל כדי שלא יקפוץ
          int valueX = x + width - digitWidth - 15;   // מיושר לימין
          int valueY = labelY;

          PixelFont.drawText(d, valueX, valueY, val, 4, Color.BLACK);
     }



     @Override
     public void timePassed() {
          // Nothing to update here
     }

     public void addToGameLevel(GameLevel g) {
          g.addSprite(this);
     }
}