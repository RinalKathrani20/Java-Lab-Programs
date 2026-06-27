import java.util.Scanner;

class Student{
    String name;
    int roll_no;
    Double SPI;
    String Course;

    void setter(String n,int r,Double s,String c)
    {
        name=n;
        roll_no=r;
        SPI=s;
        Course=c;
    }
    void getter()
    {
        System.out.println(name+" : "+roll_no+" : "+SPI+" : "+Course);
    }
}


public class A1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();

        System.out.println("Enter name,rollno,SPI and course for student 1:");
        s1.setter(sc.next(),sc.nextInt(),sc.nextDouble(),sc.next());
        System.out.println("Enter name,rollno,SPI and course for student 2:");
        s2.setter(sc.next(),sc.nextInt(),sc.nextDouble(),sc.next());
        System.out.println("Enter name,rollno,SPI and course for student 3:");
        s3.setter(sc.next(),sc.nextInt(),sc.nextDouble(),sc.next());

        s1.getter();
        s2.getter();
        s3.getter();

        sc.close();
    }
}
