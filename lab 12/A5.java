import java.util.Scanner;

public class A5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter number:");
        int num=sc.nextInt();

        if(num<10 || num>50)
        {
            throw new IllegalArgumentException("Out of range");
            
        }
        else
        {
            int sqr=num*num;
            System.out.println("square of a number"+sqr);
        }
    }
}
