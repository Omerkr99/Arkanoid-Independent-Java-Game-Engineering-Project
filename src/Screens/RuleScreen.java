package Screens;

import Engine.DrawSurface;
import Engine.GUI;
import Engine.KeyboardSensor;
import Engine.Sleeper;
import javafx.scene.paint.Color;


public class RuleScreen {

    private final GUI gui;

    public RuleScreen(GUI gui) {
        this.gui = gui;
    }

    public void show() {
        KeyboardSensor k = gui.getKeyboardSensor();
        Sleeper sleeper = new Sleeper();

        while (true) {
            DrawSurface d = gui.getDrawSurface();

            d.setColor(Color.BLACK);
            d.fillRectangle(0, 0, d.getWidth(), d.getHeight());

            d.setColor(Color.WHITE);
            d.drawText(60, 70, "RULES / BLOCKS / POWERUPS", 34);

            d.drawText(60, 130, "Blocks:", 24);
            d.drawText(80, 165, "NORMAL - breaks (ball) / Laser: instant destroy", 18);
            d.drawText(80, 190, "UNBREAKABLE - needs multiple hits / Laser: multiple shots", 18);
            d.drawText(80, 215, "BONUS - bonus score / special", 18);
            d.drawText(80, 240, "SLOW - slows balls", 18);
            d.drawText(80, 265, "EXPLODING - area effect", 18);
            d.drawText(80, 290, "DEATH - kills balls", 18);

            d.drawText(60, 340, "PowerUps:", 24);
            d.drawText(80, 370, "LASER / FIREBALL / MULTIBALL ...", 18);

            d.drawText(60, 420, "Boss:", 24);
            d.drawText(80, 450, "Phase 1: straight beam expands.", 18);
            d.drawText(80, 475, "Phase 2: beam tilts (tracking).", 18);

            d.setColor(Color.GRAY);
            d.drawText(60, 560, "Press SPACE to return", 22);

            gui.show(d);

            if (k.isPressed(KeyboardSensor.SPACE_KEY)) {
                sleeper.sleepFor(150);
                return;
            }
            sleeper.sleepFor(1000 / 60);
        }
    }
}
