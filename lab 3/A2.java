import java.util.Scanner;
public class A2 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a and b:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.print("enter a character:");
        char ch=sc.next().charAt(0);
        switch(ch)
        {
            case '+':
                System.out.println("a+b="+(a+b));
                break;

            case '-':
                System.out.println("a-b="+(a-b));
                break;

            case '*':
                System.out.println("a*b="+(a*b));
                break;

            case '/':
                System.out.println("a/b="+(a/b));
                break;

            case '%':
                System.out.println("a%b="+(a%b));

                sc.close();
        }
    }
}
