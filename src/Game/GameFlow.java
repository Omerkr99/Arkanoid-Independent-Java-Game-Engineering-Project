package Game;

import Levels.Level;
import Levels.LevelInformation;
import Screens.*;
import Ui.Leaderboard;
import Ui.Menu;
import Engine.GUI;
import Engine.KeyboardSensor;

import java.io.File;
import java.util.List;

public class GameFlow {

    private final GUI gui;
    private final Leaderboard leaderboard;
    private final KeyboardSensor keyboard;
    private final Counter score;

    public GameFlow(GUI gui, Counter score) {
        this.gui = gui;
        this.keyboard = gui.getKeyboardSensor();
        this.score = score;
        this.leaderboard = new Leaderboard(leaderboardPath());
    }

    /**
     * בהרצה מתוך הפרויקט: leaderboard.txt בתיקייה הנוכחית.
     * בהרצה כ-exe: תיקיית הנתונים של המשתמש, כדי שהשיאים ישרדו בנייה מחדש.
     */
    private static String leaderboardPath() {
        String appData = System.getenv("APPDATA");
        if (System.getProperty("jpackage.app-path") == null || appData == null) {
            return "leaderboard.txt";
        }
        File dir = new File(appData, "MyGame");
        dir.mkdirs();
        return new File(dir, "leaderboard.txt").getPath();
    }

    // =================================================
    // ENTRY POINT
    // =================================================
    public void startGame(List<LevelInformation> levels) {

        Menu menu = new Menu(gui);

        while (true) {

            int choice = menu.show();

            // =========================
            // EXIT
            // =========================
            if (choice == Menu.EXIT) {
                gui.close();
                return;
            }

            // =========================
            // INSTRUCTIONS
            // =========================
            if (choice == Menu.INSTRUCTIONS) {
                new RuleScreen(gui).show();
                continue;
            }

            // =========================
            // LEVEL SELECT
            // =========================
            if (choice == Menu.LEVEL_SELECT) {

                LevelSelectScreen select =
                        new LevelSelectScreen(gui, levels);

                int startIndex = select.showAndGetIndex();

                if (startIndex >= 0) {
                    runCampaign(levels, startIndex);
                }

                // חזרה לתפריט הראשי
                continue;
            }
            if (choice == Menu.LEADERBOARD) {
                AnimationRunner runner = new AnimationRunner(gui, 60);
                runner.run(new LeaderboardScreen(leaderboard, keyboard));
                continue;
            }

            // =========================
            // START CAMPAIGN FROM 0
            // =========================
            if (choice == Menu.START) {
                runCampaign(levels, 0);
            }
        }
    }

    // =================================================
    // CAMPAIGN RUNNER
    // =================================================
    private void runCampaign(List<LevelInformation> levels, int startIndex) {

        for (int i = startIndex; i < levels.size(); i++) {

            LevelInformation info = levels.get(i);
            Level levelData = (Level) info;

            // =========================
            // LEVEL TRANSITION
            // =========================
            new LevelTransitionScreen(gui, levelData).show();

            // =========================
            // RUN LEVEL
            // =========================
            GameLevel gameLevel = new GameLevel(info, gui, score);
            gameLevel.initialize();

            GameLevel.RunStatus result = gameLevel.run();

            // =========================
            // GAME OVER
            // =========================
            if (result == GameLevel.RunStatus.LOSE) {
                NameInputScreen nameScreen = new NameInputScreen(gui);
                String playerName = nameScreen.showAndGetName();
                leaderboard.addScore(playerName, score.getValue());
                VictoryOrGameOverScreen screen = new VictoryOrGameOverScreen(gui, score.getValue(), false);
                VictoryOrGameOverScreen.Choice choice = screen.show();

                if (choice == VictoryOrGameOverScreen.Choice.RESTART) {
                    return; // חזרה לתפריט
                } else {
                    gui.close();
                    System.exit(0);
                }
            }

        }
        //victoryStatus
        NameInputScreen nameScreen = new NameInputScreen(gui);
        String playerName = nameScreen.showAndGetName();
        leaderboard.addScore(playerName, score.getValue());
        new VictoryOrGameOverScreen(gui, score.getValue(), true).show();
        gui.close();
    }
}
