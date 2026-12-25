package Effects;
import Game.*;
import Engine.DrawSurface;
import java.util.ArrayList;
import java.util.List;

public class AnimationManager {

    private final List<TemporalEffect> effects = new ArrayList<>();

    // מוסיף אפקט
    public void addEffect(TemporalEffect e) {
        effects.add(e);
    }
     public void removeEffect(TemporalEffect e)
     {
         effects.remove(e);
     }
    // -----------------------------
    // 1) עדכון כל האנימציות
    // -----------------------------
    public void updateAll() {
        List<TemporalEffect> toRemove = new ArrayList<>();
        for (TemporalEffect e : effects) {
            e.timePassed();
            if (e.isFinished()) {
                toRemove.add(e);
            }
        }
        effects.removeAll(toRemove);
    }

    // -----------------------------
    // 2) ציור כל האנימציות
    // -----------------------------
    public void drawAll(DrawSurface d) {
        for (TemporalEffect e : effects) {
            e.drawOn(d);
        }
    }
}