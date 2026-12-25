package Game;

import Game.CollisionInfo;

import java.util.ArrayList;
import java.util.List;

public class  GameEnvironment {
    private List<Collidable> collidables;

    public GameEnvironment() {
        this.collidables = new ArrayList<>();
    }

    public void addCollidable(Collidable c) {
        this.collidables.add(c);
    }

    public CollisionInfo getClosestCollision(Line trajectory) {
        Point closestPoint = null;
        Collidable closestObject = null;
        double minDistance = Double.POSITIVE_INFINITY;
        for (Collidable c : collidables) {
            Point p = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
            if (p != null)
            {
                double dist = trajectory.start().distance(p);
                if (dist < minDistance)
                {
                    minDistance = dist;
                    closestPoint = p;
                    closestObject = c;
                }
            }
        }
        if (closestObject == null) {
            return null;
        }
        return new CollisionInfo(closestObject, closestPoint);
    }
    public void removeCollidable(Collidable c)
    {
        this.collidables.remove(c);
    }

    public List<Collidable> getCollidables() {
        return collidables;
    }

    public int getCollidablesLength()
    {
        return this.collidables.toArray().length;
    }

}
