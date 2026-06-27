import java.util.Scanner;
public class A1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks of 5 Subjects:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();
        double per=((a+b+c+d+e)/500.0)*100;
        System.out.println("Percentage="+per);
        A1 s=new A1();
        int number=s.division(per);
        if(number==1)
        {
            System.out.println("First Division");
        }
        else if(number==2)
        {
            System.out.println("Second Division");
        }
        else if(number==3)
        {
            System.out.println("Third Divsion");
        }
        else
        {
            System.out.println("Fail");
        }
        sc.close();
    }
        int division(double per)
        {
        if(per>=60)
        {
            return 1;
        }
        else if(per>=50)
        {
            return 2;
        }
        else if(per>=40)
        {
            return 3;
        }
        else
        {
            return 4;
        }   
        }
    
}

