import java.io.*;
import java.util.Scanner;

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
}

public class A1
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        try
        {
            System.out.print("Enter Student ID: ");
            int id=sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name=sc.nextLine();

            System.out.print("Enter Roll No: ");
            int roll=sc.nextInt();

            System.out.print("Enter SPI: ");
            double spi=sc.nextDouble();

            Student s=new Student(id,name,roll,spi);

            BufferedWriter bw=new BufferedWriter(new FileWriter("student.txt"));

            bw.write(s.id+" "+s.name+" "+s.rollNo+" "+s.spi);
            bw.newLine();

            bw.close();

            BufferedReader br=new BufferedReader(new FileReader("student.txt"));

            String line;

            System.out.println("\nStudent Details:");

            while((line=br.readLine())!=null)
            {
                System.out.println(line);
            }

            br.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        sc.close();
    }
}