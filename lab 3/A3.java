import java.util.Scanner;
public class A3 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter l and b:");
        int l=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Area of Reactangle:"+(l*b));
        sc.close();
    }
}
