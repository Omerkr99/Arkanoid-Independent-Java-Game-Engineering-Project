package Blocks;
import Game.*;
import Sounds.Sounds;
import Engine.DrawSurface;
import java.util.ArrayList;
import java.util.List;
import Effects.*;
import Entities.*;
import Sounds.*;
import javafx.scene.paint.Color;


public class ExplodingBlock extends Block {

    public ExplodingBlock(Rectangle rect) {
        super(rect, 10,5,false);
    }
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        specialEffect(hitter);
        return super.hit(hitter, collisionPoint, currentVelocity);
    }
    @Override
    public void drawOn(DrawSurface d) {
        super.drawOn(d);
        Rectangle r = getCollisionRectangle();
        int x = (int) r.getUpperLeft().getX();
        int y = (int) r.getUpperLeft().getY();
        int w = (int) r.getWidth();
        int h = (int) r.getHeight();
        d.setColor(Color.RED);
        d.drawLine(x + w/2, y, x + w/2, y + h);
        d.drawLine(x, y + h/2, x + w, y + h/2);
        d.drawLine(x + 5, y + 5, x + w - 5, y + h - 5);
        d.drawLine(x + w - 5, y + 5, x + 5, y + h - 5);
    }
    public void specialEffect(Ball hitter) {
        if (super.game == null) return;
        Rectangle myRect = this.getCollisionRectangle();
        double bx = myRect.getUpperLeft().getX();
        double by = myRect.getUpperLeft().getY();
        double w  = myRect.getWidth();
        double radius = w + 1;
        List<Block> toAffect = new ArrayList<>();
        // --- מציאת בלוקים ברדיוס ---
        for (Collidable c : super.game.getEnvironment().getCollidables()) {
            Block other = c.asBlock();
            if (other == null || other == this) continue;
            if (!other.isInGame()) continue;
            if (other.getType() == 0) continue;
            Rectangle r = other.getCollisionRectangle();
            double ox = r.getUpperLeft().getX();
            double oy = r.getUpperLeft().getY();

            if (Math.abs(ox - bx) <= radius && Math.abs(oy - by) <= radius) {
                toAffect.add(other);
            }
        }
        // --- אפקטים כלליים ---
        SoundSystem.play(Sounds.EXPLOSION);
        game.getAnimations().addEffect(new ExplosionEffect(bx + w / 2, by + w / 2));
        // --- טיפול בבלוקים ---
        for (Block b : toAffect) {
            if (!b.isInGame()) continue;
            // ניקוד – פעם אחת בלבד
            game.getScoreListener().addScore(b.scoreForHit());
            // אם זה בלוק קריטי – מסמנים, לא מורידים עדיין
            game.removeObjectiveBlock(b);
            game.getAnimations().addEffect(new BlinkEffect(b, game));
            b.removeFromGame(game);
        }
    }
    private boolean exploded = false;
    private void explodeFromLaser(Point p) {
        if (exploded) return;
        exploded = true;

        // פה אתה מפעיל את הלוגיקה שכבר יש לך בפיצוץ (פגיעה בשכנים/הפיכת בלוקים ל-0/אפקט)
        // לדוגמה:
        game.getAnimations().addEffect(new ExplosionEffect(p.getX(), p.getY()));
        // + כל מה שכבר כתבת לפיצוץ
    }

    @Override
    public int scoreForHit()//explosion effect
    {
        return 0;
    }

}

