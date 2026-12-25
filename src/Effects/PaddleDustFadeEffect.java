package Effects;

import Entities.Paddle;
import Engine.DrawSurface;
import Game.Rectangle;

import java.util.Random;
import javafx.scene.paint.Color;

public class PaddleDustFadeEffect extends PaddleDeathEffect {

    private static final int PARTICLES = 36;

    private final double[] px, py, vx, vy;
    private final Random rnd = new Random();

    public PaddleDustFadeEffect(Paddle paddle) {
        super(45, paddle); // 45 פריימים

        Rectangle r = paddle.getCollisionRectangle();

        px = new double[PARTICLES];
        py = new double[PARTICLES];
        vx = new double[PARTICLES];
        vy = new double[PARTICLES];

        for (int i = 0; i < PARTICLES; i++) {
            px[i] = r.getUpperLeft().getX() + rnd.nextDouble() * r.getWidth();
            py[i] = r.getUpperLeft().getY() + rnd.nextDouble() * r.getHeight();

            vx[i] = rnd.nextGaussian() * 1.2;
            vy[i] = rnd.nextGaussian() * 1.5 - 2.0;
        }
    }

    @Override
    public void drawOn(DrawSurface d) {

        // 🔽 Fade לוגי: פחות חלקיקים עם הזמן
        int alive = (int) ((life / (double) maxLife) * PARTICLES);

        // 🔽 Fade צבע (בהיר → כהה)
        int shade = 200 - (int) ((1 - life / (double) maxLife) * 120);
        shade = Math.max(80, shade);

        d.setColor(Color.rgb(shade, shade, shade));

        for (int i = 0; i < alive; i++) {
            d.fillCircle((int) px[i], (int) py[i], 2);

            px[i] += vx[i];
            py[i] += vy[i];

            vy[i] += 0.08; // גרביטציה קלה
        }
    }
}
