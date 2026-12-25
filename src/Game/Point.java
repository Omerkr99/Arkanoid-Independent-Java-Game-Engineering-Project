package Game;

public class Point
{
    private double x;
    private double y;

// constructor
public Point(double x, double y)
{
    this.x = x;
    this.y = y;
}
// distance -- return the distance of this point to the other point
public double distance(Point other)
{
    double solution = (this.x-other.getX())*(this.x- other.getX())+(this.y- other.getY())*(this.y- other.getY());
    return Math.sqrt(solution);
}

// equals -- return true is the points are equal, false otherwise
public boolean equals(Point other)
{
    if (this.y==other.y&& this.x==other.x)
    {
        return true;
    }
    else
    {
        return false;
    }

}
// Return the x and y values of this point
public double getX()
{
    return this.x;
}
public double getY()
{
    return this.y;
}
}
