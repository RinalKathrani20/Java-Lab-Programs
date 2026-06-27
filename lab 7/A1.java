//Write a program to create circle class with area function to find area of circle.

class Circle{
    double r;

    void setter(double r)
    {
        this.r=r;
    }
    void AreaOfCircle()
   {
    double Area=3.14*r*r;
    System.out.println("Area of Circle="+Area);
   }
}

public class A1 {
        public static void main(String[] args) {
            
            Circle c1=new Circle();

            c1.setter(6);
            c1.AreaOfCircle();
        }
}
