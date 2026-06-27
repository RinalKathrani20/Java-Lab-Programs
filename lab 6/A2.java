import java.util.Scanner;

class cube{
    double height;
    double width;
    double depth;

    void setter(double h,double w,double d)
    {
        height=h;
        width=w;
        depth=d;
    }
    void getter()
    {
        System.out.println(height+":"+width+":"+depth);
    }
    double getVol()
    {
        return height*width*depth;
    }
}
public class A2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        cube c1=new cube();
        cube c2=new cube();

        System.out.println("Enter height,width and depth for c1");
        c1.setter(sc.nextDouble(),sc.nextDouble(),sc.nextDouble());
        System.out.println("Enter height,width and depth for c2:");
        c2.setter(sc.nextDouble(),sc.nextDouble(),sc.nextDouble());

        c1.getter();
        c2.getter();

        System.out.println("Volume of cube1="+c1.getVol());
        System.out.println("Volume of cube2="+c2.getVol());
        
        sc.close();
    }
}
