    class MyPoint
{
    protected double x;
    protected double y;

    // No-arg constructor
    MyPoint()
    {
        x = 0;
        y = 0;
    }

    // Parameterized constructor
    MyPoint(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    // Getter methods
    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    // Distance between two MyPoint objects
    public double distance(MyPoint p)
    {
        return Math.sqrt((x-p.x)*(x-p.x) + (y-p.y)*(y-p.y));
    }

    // Distance using x and y coordinates
    public double distance(double x, double y)
    {
        return Math.sqrt((this.x-x)*(this.x-x) + (this.y-y)*(this.y-y));
    }
}

class ThreeDPoint extends MyPoint
{
    private double z;

    // No-arg constructor
    ThreeDPoint()
    {
        super();
        z = 0;
    }

    // Parameterized constructor
    ThreeDPoint(double x, double y, double z)
    {
        super(x, y);
        this.z = z;
    }

    // Getter method
    public double getZ()
    {
        return z;
    }

    // Overridden distance method
    public double distance(ThreeDPoint p)
    {
        return Math.sqrt(
            (x-p.x)*(x-p.x)
          + (y-p.y)*(y-p.y)
          + (z-p.z)*(z-p.z)
        );
    }
}

public class Main
{
    public static void main(String[] args)
    {
        ThreeDPoint p1 = new ThreeDPoint();
        ThreeDPoint p2 = new ThreeDPoint(10,30,25.5);

        System.out.println("Point 1 = (" +
                p1.getX()+", "+p1.getY()+", "+p1.getZ()+")");

        System.out.println("Point 2 = (" +
                p2.getX()+", "+p2.getY()+", "+p2.getZ()+")");

        System.out.println("Distance = " + p1.distance(p2));
    }
}