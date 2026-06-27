//Write a Java program to find the angle between the hour and minute hands.
class Time{
    int h;
    int m;

    void setter(int h,int m)
    {
        this.h=h;
        this.m=m;
    }
    void Angle()
    {

        double hour_angle = (h%12)* 30 + (m * 0.5);
        double minute_angle = m * 6;
        double angle =hour_angle - minute_angle;
        if (angle < 0) {
            angle += 360;
        }
        System.out.println("Angle between hour and minute hand="+angle);
    }
}


public class A2 {
    public static void main(String[] args) {
        
        Time t1=new Time();
        t1.setter(3, 50);

        t1.Angle();
    }
}
