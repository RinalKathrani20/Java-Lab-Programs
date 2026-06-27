import java.util.Scanner;

class Employee
{
    String name;
    String title;
    double salary;
    double bonus;

    void setter(String n,String t,double s,double b)
    {
        name=n;
        title=t;
        salary=s;
        bonus=b;
    }
    void getter()
    {
        System.out.println(name+":"+title+":"+salary);
    }
    void calSal()
    {
        
        System.out.println("Salary="+(salary+bonus));
    }
    void updSal(double salary1)
    {
        salary=salary1;
        System.out.println("Updated Salary="+salary);
    }
    
}



public class B5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Employee e1=new Employee();

        System.out.println("Enter name,job title,salary and bonus of employee 1:");
        e1.setter(sc.next(),sc.next(),sc.nextDouble(),sc.nextDouble());

        e1.getter();

        e1.calSal();

        e1.updSal(sc.nextDouble());

        sc.close();
    }
}
