
import java.util.Scanner;

class Complex
{
    int real, imaginary;

    // Default Constructor
    Complex()
    {
        real = 0;
        imaginary = 0;
    }

    // Parameterized Constructor
    Complex(int r, int i)
    {
        real = r;
        imaginary = i;
    }

    // Method to add two complex numbers
    Complex add(Complex c)
    {
        Complex temp = new Complex();

        temp.real = this.real + c.real;
        temp.imaginary = this.imaginary + c.imaginary;

        return temp;
    }

    // Method to display
    void display()
    {
        System.out.println(real + " + " + imaginary + "i");
    }
}

public class C4
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter real and imaginary part of first complex number: ");
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();

        System.out.print("Enter real and imaginary part of second complex number: ");
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();

        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);

        Complex c3 = c1.add(c2);

        System.out.println("\nFirst Complex Number:");
        c1.display();

        System.out.println("Second Complex Number:");
        c2.display();

        System.out.println("Addition of Complex Numbers:");
        c3.display();

        sc.close();
    }
}