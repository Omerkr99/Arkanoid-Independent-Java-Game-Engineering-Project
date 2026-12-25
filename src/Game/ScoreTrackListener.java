package Game;
import Blocks.*;
import Entities.*;
public class ScoreTrackListener implements HitListen {
    private Counter currentScore;

    public ScoreTrackListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    public void endGameScore() {
        this.currentScore.increase(100);
    }
    public void blockHitByLaser(Block block) {

        // רק בלוקים שמביאים ניקוד
        if (block.getType() == BlockType.UNBREAKABLE.getId()
                || block.getType() == BlockType.DEATH.getId()) {
            this.currentScore.increase(block.scoreForHit());
            return;
        }
        this.currentScore.increase(block.getHitPoints()); // או מה שאתה רוצה
    }
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {

        // לייזר / Explode (hitter == null)
        if (hitter == null) {
            if (beingHit.getType() != BlockType.UNBREAKABLE.getId()
                    && beingHit.getType() != BlockType.DEATH.getId()) {
                currentScore.increase(beingHit.scoreForHit());
            }
            return;
        }

        // כדור רגיל
        if (beingHit.getType() == BlockType.UNBREAKABLE.getId()
                || beingHit.getType() == BlockType.DEATH.getId()) {
            return;
        }

        currentScore.increase(beingHit.scoreForHit());
    }

    public int getScore()
    {
        return this.currentScore.getValue();
    }
    public void addScore(int amount) {
        this.currentScore.increase(amount);
    }


}