import java.util.*;

class Student
{
    int id;
    String name;
    int rollNo;
    double spi;

    Student(int id,String name,int rollNo,double spi)
    {
        this.id=id;
        this.name=name;
        this.rollNo=rollNo;
        this.spi=spi;
    }

    void display()
    {
        System.out.println(id+" "+name+" "+rollNo+" "+spi);
    }
}

public class A4
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        ArrayList<Student> list=new ArrayList<Student>();

        System.out.print("Enter number of students: ");
        int n=sc.nextInt();

        for(int i=0;i<n;i++)
        {
            System.out.print("Enter ID: ");
            int id=sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name=sc.nextLine();

            System.out.print("Enter Roll No: ");
            int roll=sc.nextInt();

            System.out.print("Enter SPI: ");
            double spi=sc.nextDouble();

            list.add(new Student(id,name,roll,spi));
        }

        Collections.sort(list,new Comparator<Student>()
        {
            public int compare(Student s1,Student s2)
            {
                return Double.compare(s1.spi,s2.spi);
            }
        });

        System.out.println("\nStudents Sorted by SPI:");

        for(Student s:list)
        {
            s.display();
        }

        sc.close();
    }
}
