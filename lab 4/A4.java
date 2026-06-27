import java.util.Scanner;
public class A4 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        A4 p=new A4();
        int c=p.primeornot(n);
        if(c==2)
        {
            System.out.println(n+":is prime");
        }
        else{
            System.out.println(n+":not prime");
        }
        sc.close();
    }
        int primeornot(int n)
        {
        int i;
        int count=0;
        for(i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                count=count+1;
            }
        }
        return count;
}
}

