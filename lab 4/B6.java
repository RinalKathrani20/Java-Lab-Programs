import java.util.Scanner;
public class B6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();//101
        B6 p=new B6();
        int i=p.palin(n);
        if(i==n)
        {
        System.out.println(i+":is a palindrome");
        }
        else
        {
            System.out.println(i+": is not a palindrome");
        }
        sc.close();
    }
        int palin(int n)
        {
            int rem;
            int rev=0;

        while(n!=0)
        {
           rem=n%10;//1,0,1
           rev=rev*10+rem;//1,10
           n=n/10;//10,1
        }
         return rev;
        }
        
}
