package Screens;
import Game.*;
import Ui.Leaderboard;
import Ui.LeaderboardEntry;
import Engine.DrawSurface;
import Engine.KeyboardSensor;
import javafx.scene.paint.Color;


public class LeaderboardScreen implements Animation {
    private Leaderboard leaderboard;
    private KeyboardSensor keyboard;
    private boolean stop = false;

    public LeaderboardScreen(Leaderboard leaderboard, KeyboardSensor keyboard) {
        this.leaderboard = leaderboard;
        this.keyboard = keyboard;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText(200, 50, "LEADERBOARD", 32);

        int y = 100;
        int rank = 1;
        for (LeaderboardEntry e : leaderboard.getEntries()) {
            d.drawText(200, y, rank + ". " + e.getName() + " - " + e.getScore(), 20);
            y += 30;
            rank++;
        }

        d.drawText(180, y + 40, "Press SPACE to continue", 16);

        if (keyboard.isPressed(KeyboardSensor.SPACE_KEY)) {
            stop = true;
        }
    }

    @Override
    public boolean shouldStop() {
        return stop;
    }
}
