import java.util.Scanner;
public class A5 {
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Number in meters=");
        int i=sc.nextInt();
        System.out.println("Feet="+(3.28*i));
        sc.close();
    }
}
