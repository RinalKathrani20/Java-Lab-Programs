import java.io.*;
import java.util.Scanner;

class Student
{
    int roll;
    String name;

    Student(int r, String n)
    {
        roll = r;
        name = n;
    }
}

public class A4
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            FileOutputStream fout = new FileOutputStream("student.txt");

            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            String data = roll + " " + name;

            fout.write(data.getBytes());

            fout.close();

            FileInputStream fin = new FileInputStream("student.txt");

            int ch;

            System.out.println("\nStudent Details:");

            while((ch = fin.read()) != -1)
            {
                System.out.print((char)ch);
            }

            fin.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        sc.close();
    }
}
