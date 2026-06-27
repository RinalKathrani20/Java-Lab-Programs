import java.util.Scanner;
public class C1 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 3 Numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        int max=((a>b) && (a>c)?a:((b>c)?b:c));
        System.out.println("Largest Number among 3 numbers is "+max);
        sc.close();
    }
}
