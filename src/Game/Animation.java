package Game;

import Engine.DrawSurface;

public interface Animation {

    // מצייר פריים אחד
    void doOneFrame(DrawSurface d);

    // האם האנימציה הסתיימה
    boolean shouldStop();
}
