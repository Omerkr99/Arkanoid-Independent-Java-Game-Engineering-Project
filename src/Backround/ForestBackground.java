package Backround;

import Game.GameLevel;
import Game.Sprite;
import Engine.DrawSurface;
import Engine.ImageLoader;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;


public class ForestBackground implements Sprite {

    private Image image;

    public ForestBackground() {
        try {
            // טוען מהתקיית resources/Backgrounds/
            image = ImageLoader.fromResource("/Backgrounds/forest.png");
        } catch (Exception e) {
            System.out.println("Could not load background: " + e.getMessage());
            image = null;
        }
    }

    @Override
    public void drawOn(DrawSurface d) {
        if (image != null) {
            d.drawImage(0, 0, image);
        } else {
            d.setColor(Color.BLACK);
            d.fillRectangle(0, 0, 800, 600);
        }
    }

    @Override
    public void timePassed() {}


    public void addToGameLevel(GameLevel g) {
        g.addSprite(this);
    }
}