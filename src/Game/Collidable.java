package Game;

import Blocks.Block;
import Entities.Ball;

public interface Collidable {
    Rectangle getCollisionRectangle();
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
    default Block asBlock() {
        return null;
    }
}
