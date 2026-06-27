import java.util.Scanner;
public class A2 {
    public static void main(String[] args)
        {
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter a number:");
            int i=sc.nextInt();
            A2 no=new A2();
            int number=no.oddoreven(i);
            if(number==1)
            {
                System.out.println(i+":is even");
            }
            else{
                System.out.println(i+":is odd");
            }
            sc.close();
        }
            int oddoreven(int i)
            {
            if(i%2==0)
            {
                return 1;
            }
            else
            {
                return 0;
            }

        }

    }
    
