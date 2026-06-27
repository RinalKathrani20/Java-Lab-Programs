import java.util.Scanner;
public class A4 {
    public static void main(String[] args)
    {
        //using scanner class
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no.1:");
        int j=sc.nextInt();
        System.out.println("enter no.2:");
        int k=sc.nextInt();
        System.out.println("Addition="+(j+k));
        sc.close();

        //using Command line argument
        int m=Integer.parseInt(args[0]);
        int n=Integer.parseInt(args[1]);
        System.out.println("Additon="+(m+n));
    }
}
