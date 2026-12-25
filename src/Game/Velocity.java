package Game;

// Velocity specifies the change in position on the `x` and the `y` axes.
public class Velocity {

    private double dx;
    private double dy;

    // Constructor
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    // Getters
    public double getDx() {
        return dx;
    }

    public double getDy() {
        return dy;
    }

    // Setters (רשות — אבל מומלץ)
    public void setDx(double dx) {
        this.dx = dx;
    }

    public void setDy(double dy) {
        this.dy = dy;
    }

    // Create velocity from angle+speed
    public static Velocity fromAngleAndSpeed(double angleRad, double speed) {
        double newDx = speed * Math.cos(angleRad);
        double newDy = speed * Math.sin(angleRad);
        return new Velocity(newDx, newDy);
    }
    public Velocity scale(double factor) {
        return new Velocity(this.dx * factor, this.dy * factor);
    }

    public Point applyToPoint(Point p)
    {
        return new Point(p.getX() + dx, p.getY() + dy);
    }
    public Velocity shiftAngle(double angleShiftRad) {
        // חשב את הזווית הנוכחית
        double currentAngle = Math.atan2(this.dy, this.dx);

        // חשב מהירות נוכחית
        double speed = Math.sqrt(this.dx * this.dx + this.dy * this.dy);

        // עדכן זווית
        double newAngle = currentAngle + angleShiftRad;

        // צור Velocity חדש
        double newDx = speed * Math.cos(newAngle);
        double newDy = speed * Math.sin(newAngle);

        return new Velocity(newDx, newDy);
    }
    //===========METHODS FOR EXPANSION LATER==================
    public Velocity reflectX()//========change V X scale==========
    {
        return new Velocity(-this.dx, this.dy);
    }
    public Velocity reflectY()//==========change v Y scale=========
    {
        return new Velocity(this.dx, -this.dy);
    }
    public Velocity setAngle(double newAngleRad)//=============SETTING ANGLE,KEEPING SPEED=======
    {
        double speed = Math.sqrt(dx*dx + dy*dy);
        double newDx = speed * Math.cos(newAngleRad);
        double newDy = speed * Math.sin(newAngleRad);
        return new Velocity(newDx, newDy);
    }
    public Velocity clampSpeed(double min, double max)//========GIVING SPEED BORDER WHILE KEEPING ANGLE=======
    {
        double speed = Math.sqrt(dx*dx + dy*dy);
        if (speed < min) speed = min;
        if (speed > max) speed = max;
        double angle = Math.atan2(dy, dx);
        return new Velocity(speed * Math.cos(angle), speed * Math.sin(angle));
    }
    public Velocity withSpeed(double newSpeed)//======CHANGING SPEED/KEEPING ANGLE========
    {
        double angle = Math.atan2(dy, dx);
        return new Velocity(newSpeed * Math.cos(angle), newSpeed * Math.sin(angle));
    }





}
