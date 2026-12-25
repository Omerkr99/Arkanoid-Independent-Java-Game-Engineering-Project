package Game;

import Blocks.Block;
import Entities.Ball;

public interface HitListen  {
    void hitEvent(Block beingHit, Ball hitter);

}
