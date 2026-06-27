class base{

    int a=10;

    base()
    {
        System.out.println("Base class calling");
    }

    void display()
    {
        System.out.println("from base class display method");
    }
}
class derived extends base
{
    int a=12;
    derived()
    {
        super();
        System.out.println("derived class calling");
    }
    void display()
    {
        super.display();
        System.out.println("from derived class display method");
    }
    void dis()
    {
        System.out.println(super.a);
    }
}

public class A3 {
    public static void main(String[] args) {
        
        derived d=new derived();
        
        d.display();
        d.dis();
    }
}
