package Game;

import java.util.List;

public class Rectangle {

    private Line left;
    private Line right;
    private Line up;
    private Line down;

    private Point upperLeft;
    private double width;
    private double height;

    public Rectangle(Point upperLeft, double width, double height) {

        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;

        // בניית 4 הפינות ב-GUI CORRECT
        Point upperRight  = new Point(upperLeft.getX() + width, upperLeft.getY());
        Point lowerLeft   = new Point(upperLeft.getX(), upperLeft.getY() + height);
        Point lowerRight  = new Point(upperLeft.getX() + width, upperLeft.getY() + height);

        // 4 הקווים הנכונים
        this.up    = new Line(upperLeft, upperRight);
        this.down  = new Line(lowerLeft, lowerRight);
        this.left  = new Line(upperLeft, lowerLeft);
        this.right = new Line(upperRight, lowerRight);
    }

    public List<Point> intersectionPoints(Line line) {
        List<Point> intersections = new java.util.ArrayList<>();

        if (up.isIntersecting(line))    intersections.add(up.intersectionWith(line));
        if (down.isIntersecting(line))  intersections.add(down.intersectionWith(line));
        if (left.isIntersecting(line))  intersections.add(left.intersectionWith(line));
        if (right.isIntersecting(line)) intersections.add(right.intersectionWith(line));

        return intersections;
    }

    public double getWidth()       { return this.width; }
    public double getHeight()      { return this.height; }
    public Point getUpperLeft()    { return this.upperLeft; }
    public Rectangle translate(double dx, double dy)
    {
        return new Rectangle(new Point(this.upperLeft.getX() + dx, this.upperLeft.getY() + dy), this.width, this.height);
    }
    public Point getCenter() {
        double centerX = upperLeft.getX() + width / 2;
        double centerY = upperLeft.getY() + height / 2;
        return new Point(centerX, centerY);
    }

    public Line getLeftLine()  { return left; }
    public Line getUpLine()    { return up; }
    public Line getDownLine()  { return down; }
    public Line getRightLine() { return right; }
    public Rectangle expandedBy(double r) {
        return new Rectangle(new Point(this.upperLeft.getX() - r, this.upperLeft.getY() - r), this.width + 2 * r, this.height + 2 * r);
    }

    //for future usage
//    public boolean isPointInside(Point p) {
//        double px = p.getX();
//        double py = p.getY();
//
//        double x = this.getUpperLeft().getX();
//        double y = this.getUpperLeft().getY();
//        double w = this.getWidth();
//        double h = this.getHeight();
//
//        return px >= x &&
//                px <= x + w &&
//                py >= y &&
//                py <= y + h;
//    }
    public boolean intersects(Rectangle other) {

        if (other == null) {
            return false;
        }

        double leftA   = this.upperLeft.getX();
        double rightA  = leftA + this.width;
        double topA    = this.upperLeft.getY();
        double bottomA = topA + this.height;

        double leftB   = other.upperLeft.getX();
        double rightB  = leftB + other.width;
        double topB    = other.upperLeft.getY();
        double bottomB = topB + other.height;

        // ❌ אין חפיפה אם אחד בצד/מעל/מתחת לשני
        if (rightA < leftB) return false;
        if (leftA > rightB) return false;
        if (bottomA < topB) return false;
        if (topA > bottomB) return false;

        // ✅ יש חפיפה
        return true;
    }


}
