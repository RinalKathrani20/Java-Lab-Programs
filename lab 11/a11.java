interface A{
    int a=1;

    void Write(); 
}
interface A1 extends A{

    int b=2;
    void Wpencil();
}
interface A2 extends A{

    int c=3;
    void Wpen();
}
interface  A12 extends A1,A2
{
    int d=4;
    void Book();
}

class B implements A12{

    public void Write()
    {
        System.out.println("Student Write");
        System.out.println("a="+a);
    }

    public void Wpencil()
    {
        System.out.println("Student Write with pencil");
        System.out.println("b="+b);
    }

    public void Wpen()
    {
        System.out.println("Student Write with pen");
        System.out.println("c="+c);
    }

    public void Book()
    {
        System.out.println("Student Write in book");
        System.out.println("d="+d);
    }
}


public class a11 {
    public static void main(String[] args) {
        
        B b1=new B();
        b1.Write();
        b1.Wpencil();
        b1.Wpen();
        b1.Book();
    }
}
