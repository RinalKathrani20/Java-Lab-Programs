import java.util.Scanner;

public class A4 {
    public static void main(String[] args) throws Exception {

        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter number 1:");
        String num1=sc.next();

        System.out.println("Enter number 2:");
        String num2=sc.next();
        int i=0;
        int j=0;
        // i=Integer.parseInt(num1);
        // j=Integer.parseInt(num2);

        if(num1.charAt(0) >= 'A' && num1.charAt(0) <= 'Z' )
        {
            System.out.println("num1="+num1);
            System.out.println("num2="+num2);
            throw new NumberFormatException("Enter num not String");
        }
        else
        {
            if(Integer.parseInt(num2)==0)
            {
                 throw new ArithmeticException("Can't divide by zero");
            }
        }
    }
}
