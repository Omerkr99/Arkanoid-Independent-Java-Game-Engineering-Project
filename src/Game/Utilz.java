package Game;

public class Utilz {

    public static Line fromPointToStep(Velocity v, Point start)
    {
        Point end = v.applyToPoint(start);
        return new Line(start, end);
    }
    public static Point almostHitPoint(Point center, Point hit, Velocity v) {

        // כמה להרחיק מהקיר כדי לא להיתקע
        double eps = 0.1;
        double dx = v.getDx();
        double dy = v.getDy();

        double len = Math.sqrt(dx * dx + dy * dy);
        if (len < 0.0001) {
            // מבטיח שלא נחלק באפס
            len = 1;
        }

        // חוזרים מהנקודה hit מעט אחורה בכיוון ההפוך ל־Velocity
        double backX = hit.getX() - (dx / len) * eps;
        double backY = hit.getY() - (dy / len) * eps;

        return new Point(backX, backY);
    }
    // ----------------------------
    // 1. מחשב גודל מהירות (Magnitude)
    // ----------------------------
//    public static double magnitudeFromVelocity(Velocity v) {
//        return Math.sqrt(v.getDx() * v.getDx() + v.getDy() * v.getDy());
//    }
//
//    // ----------------------------
//    // 2. מחשב זווית של Velocity
//    //    atan2 נותן כיוון מלא ב־radians
//    // ----------------------------
//    public static double angleFromVelocity(Velocity v) {
//        return Math.atan2(v.getDy(), v.getDx());
//    }
//
//    // ----------------------------
//    // 3. יוצר Velocity חדש לפי זווית וגודל מהירות
//    // ----------------------------
//    public static Velocity velocityFromAngleAndMagnitude(double angle, double magnitude) {
//        double dx = Math.cos(angle) * magnitude;
//        double dy = Math.sin(angle) * magnitude;
//        return new Velocity(dx, dy);
//    }
//    public static void releseSpeed(Ball cur)
//    {
//
//    }

}