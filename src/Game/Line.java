package Game;

public class Line {

    private Point start;
    private Point end;

    public Line(Point start, Point end)
    {
        this.start = start;
        this.end = end;
    }

    public Line(double x1, double y1, double x2, double y2)
    {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    public Point start()
    {
        return this.start;
    }

    public Point end()
    {
        return this.end;
    }

    public double length()
    {
        return start.distance(end);
    }

    public Point middle()
        {
        return new Point((start.getX() + end.getX()) / 2, (start.getY() + end.getY()) / 2);
    }

    // ---- Intersection Logic ----

    public boolean isIntersecting(Line other) {

        return intersectionWith(other) != null;
    }

    public Point intersectionWith(Line other)
    {

        double x1 = this.start.getX();
        double y1 = this.start.getY();
        double x2 = this.end.getX();
        double y2 = this.end.getY();

        double x3 = other.start.getX();
        double y3 = other.start.getY();
        double x4 = other.end.getX();
        double y4 = other.end.getY();

        double denom = (x1-x2)*(y3-y4) - (y1-y2)*(x3-x4);

        if (Math.abs(denom) < 0.00001) {
            return null; // מקבילים
        }

        double px = ((x1*y2 - y1*x2)*(x3 - x4) -
                (x1 - x2)*(x3*y4 - y3*x4)) / denom;

        double py = ((x1*y2 - y1*x2)*(y3 - y4) -
                (y1 - y2)*(x3*y4 - y3*x4)) / denom;

        Point p = new Point(px, py);

        if (isPointOnSegment(p, this) && isPointOnSegment(p, other)) {
            return p;
        }

        return null;
    }

    private boolean isPointOnSegment(Point p, Line l) {
        double x = p.getX();
        double y = p.getY();

        return x >= Math.min(l.start.getX(), l.end.getX()) - 0.0001 &&
                x <= Math.max(l.start.getX(), l.end.getX()) + 0.0001 &&
                y >= Math.min(l.start.getY(), l.end.getY()) - 0.0001 &&
                y <= Math.max(l.start.getY(), l.end.getY()) + 0.0001;
    }

    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        java.util.List<Point> pts = rect.intersectionPoints(this);
        if (pts.isEmpty()) {
            return null;
        }

        Point best = pts.get(0);
        double minDist = this.start.distance(best);

        for (Point p : pts) {
            double d = this.start.distance(p);
            if (d < minDist) {
                minDist = d;
                best = p;
            }
        }
        return best;
    }
    public double distance(Point p) {

        double x0 = p.getX();
        double y0 = p.getY();

        double x1 = start.getX();
        double y1 = start.getY();
        double x2 = end.getX();
        double y2 = end.getY();

        double dx = x2 - x1;
        double dy = y2 - y1;

        if (dx == 0 && dy == 0) {
            return p.distance(start);
        }

        double t = ((x0 - x1) * dx + (y0 - y1) * dy) / (dx * dx + dy * dy);
        t = Math.max(0, Math.min(1, t));

        double projX = x1 + t * dx;
        double projY = y1 + t * dy;

        return Math.hypot(x0 - projX, y0 - projY);
    }


}
