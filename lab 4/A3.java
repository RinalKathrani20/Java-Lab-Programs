import java.util.Scanner;
public class A3 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 3 Numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        A3 l=new A3();
        String s=l.largest(a,b,c);
        System.out.println(s+":is largest");
        sc.close();
    }
        String largest(int a,int b,int c)
        {
        String max=(a>b && a>c?"a":((b>c)?"b":"c"));
        return max;
        }
        
}
