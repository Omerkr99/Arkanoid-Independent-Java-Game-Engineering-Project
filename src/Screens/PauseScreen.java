package Screens;
import Game.*;
import Engine.DrawSurface;

public class PauseScreen implements Animation {

    @Override
    public void doOneFrame(DrawSurface d) {
        d.drawText(200, 300, "PAUSED", 48);
        d.drawText(160, 350, "Press SPACE to continue", 28);
    }

    @Override
    public boolean shouldStop() {
        return false; // נעצר ע"י wrapper
    }
}
