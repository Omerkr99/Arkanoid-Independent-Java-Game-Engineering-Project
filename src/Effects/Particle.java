package Effects;

import Engine.DrawSurface;
import javafx.scene.paint.Color;

public class Particle {

    double x, y;
    double dx, dy;
    int life;

    public Particle(double x, double y, double dx, double dy, int life) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
        this.life = life;
    }

    public void update() {
        x += dx;
        y += dy;
        life--;
        dy += 0.03; // כבידה קלה (אבק נופל)
    }

    public boolean isAlive() {
        return life > 0;
    }

    public void draw(DrawSurface d) {
        int alpha = Math.max(0, Math.min(255, life * 6));
        d.setColor(Color.rgb(200, 200, 200, alpha / 255.0));
        d.fillRectangle((int)x, (int)y, 1, 1);
    }
}
