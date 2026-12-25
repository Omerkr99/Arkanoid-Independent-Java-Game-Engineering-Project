package Game;

public class CollisionInfo {

    private Collidable c;
    private Point cPoint;

    public CollisionInfo(Collidable c, Point collisionPoint)
    {
     this.c =c;
     this.cPoint =collisionPoint;
    }
    // the point at which the collision occurs.
    public Point collisionPoint()
    {
     return this.cPoint;
    }
    // the collidable object involved in the collision.
    public Collidable collisionObject()
    {
      return this.c;
    }
}