import java.util.Scanner;
public class B5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a year:");
        int year=sc.nextInt();
        B5 leap=new B5();
        leap.leapyear(year);
        sc.close();
    }
    void leapyear(int year)
    {
        if(year%400==0 && year%100!=0 || year%4==0)
        {
             System.out.println(year+":is a leap year");
        }
        else
        {
             System.out.println(year+": is not a leap year");
        }
    }
}
