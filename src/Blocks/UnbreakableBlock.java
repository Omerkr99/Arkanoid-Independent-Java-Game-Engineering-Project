package Blocks;

import Entities.Ball;
import Game.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import Sounds.*;
import Effects.BlockBurnEffect;
import Engine.Colors;

public class UnbreakableBlock extends Block {

    // ===== Laser state =====
    private int laserHits = 0;
    private static final int LASER_HITS_TO_CRACK   = 3;
    private static final int LASER_HITS_TO_DESTROY = 6;

    public UnbreakableBlock(Rectangle rect) {
        super(rect, 0, 2, false);
    }

    /* =================================================
       🏀 Ball logic — נשאר בדיוק כמו שהיה
       ================================================= */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {

        if (hitter.isFireActive()) {
            super.game.getAnimations().addEffect(
                    new BlockBurnEffect(getCollisionRectangle())
            );
            SoundSystem.play(Sounds.Burned);
            super.game.getScoreListener().addScore(this.scoreForHit());
            return super.hit(hitter, collisionPoint, currentVelocity);
        }

        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        Rectangle rect = getCollisionRectangle();
        double x = collisionPoint.getX();
        double y = collisionPoint.getY();

        final double EPS = 0.1;

        boolean hitLeft   = Math.abs(x - rect.getUpperLeft().getX()) < EPS;
        boolean hitRight  = Math.abs(x - (rect.getUpperLeft().getX() + rect.getWidth())) < EPS;
        boolean hitTop    = Math.abs(y - rect.getUpperLeft().getY()) < EPS;
        boolean hitBottom = Math.abs(y - (rect.getUpperLeft().getY() + rect.getHeight())) < EPS;

        if (hitLeft || hitRight) dx = -dx;
        if (hitTop  || hitBottom) dy = -dy;

        playSound();
        return new Velocity(dx, dy);
    }

    @Override
    public void drawOn(DrawSurface d) {

        if (!isInGame() || getType() == 0) return;

        this.color = Colors.DARK_GRAY;
        super.drawOn(d);

        // 🧱 אם עברנו את סף הסדק — מציירים שברים
        if (laserHits >= LASER_HITS_TO_CRACK) {
            Rectangle r = getCollisionRectangle();
            int x = (int) r.getUpperLeft().getX();
            int y = (int) r.getUpperLeft().getY();
            int w = (int) r.getWidth();
            int h = (int) r.getHeight();

            d.setColor(Colors.ORANGE);
            d.drawLine(x, y, x + w, y + h);
            d.drawLine(x + w, y, x, y + h);
        }
    }
    @Override
    public int scoreForHit() {
        return 50;
    }

    public void playSound() {
        SoundSystem.play(Sounds.UNBREAKABLE_CLINK);
    }
}
