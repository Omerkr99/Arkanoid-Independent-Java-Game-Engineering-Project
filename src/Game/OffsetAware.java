package Game;

import Engine.DrawSurface;

public interface OffsetAware {
    void drawOn(DrawSurface d, int offsetX, int offsetY);
}


