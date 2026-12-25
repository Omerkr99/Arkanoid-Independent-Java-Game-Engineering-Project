import Game.*;
import Levels.*;
import Engine.GUI;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        GUI gui = new GUI("My Game", 800, 600);
        Counter score = new Counter(0);

        // ===============================
        // LOAD LEVELS FROM FILE
        // ===============================
        Reader reader = new InputStreamReader(ClassLoader.getSystemResourceAsStream("loc_levels/Level1.txt"));
        List<LevelInformation> levels = new LevelSpecificationReader().fromReader(reader);

        // ===============================
        // START GAME
        // ===============================
        GameFlow flow = new GameFlow(gui, score);
        flow.startGame(levels);
    }
}
