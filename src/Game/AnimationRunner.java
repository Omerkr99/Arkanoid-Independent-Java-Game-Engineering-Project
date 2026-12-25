package Game;
import Engine.GUI;
import Engine.DrawSurface;
import Engine.Sleeper;

public class AnimationRunner {

    private GUI gui;
    private int fps;

    public AnimationRunner(GUI gui, int fps) {
        this.gui = gui;
        this.fps = fps;
    }

    public void run(Animation animation) {
        Sleeper sleeper = new Sleeper();
        int msPerFrame = 1000 / fps;

        while (!animation.shouldStop()) {
            long startTime = System.currentTimeMillis();

            DrawSurface d = gui.getDrawSurface();
            animation.doOneFrame(d);
            gui.show(d);

            long used = System.currentTimeMillis() - startTime;
            long sleep = msPerFrame - used;
            if (sleep > 0) {
                sleeper.sleepFor(sleep);
            }
        }
    }
}

