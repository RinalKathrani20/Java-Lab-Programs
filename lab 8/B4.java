class Area{
    double r;
    static final double PI=3.14159;

    double AreaOfCircle(double r)
    {
        return PI*r*r;
    }
}


public class B4 {
    public static void main(String[] args) {
        
        Area a=new Area();
        double area=a.AreaOfCircle(3);

        System.out.println("Area Of Circle:"+area);

    }
}
