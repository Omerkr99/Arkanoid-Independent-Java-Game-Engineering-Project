package Effects;

import Engine.DrawSurface;

public abstract class TemporalEffect {

    protected int life;
    protected final int maxLife;

    public TemporalEffect(int life) {
        this.life = life;
        this.maxLife = life;
    }

    public void timePassed() {
        life--;
    }

    public boolean isFinished() {
        return life <= 0;
    }

    public int getLife() {
        return life;
    }

    public int getMaxLife() {
        return maxLife;
    }

    public abstract void drawOn(DrawSurface d);
}
