import java.util.Scanner;

class Account
{
    int accNUm;
    String accType;
    double balance;

    void setter(int aN,String aT,double b)
    {
        accNUm=aN;
        accType=aT;
        balance=b;
    }
    void getter()
    {
        System.out.println(accNUm+" : "+accType+" : "+balance);
    }
}
public class A3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Account a1=new Account();
        Account a2=new Account();
        Account a3=new Account();

        System.out.println("Enter accNum,accType and balance for student1:");
        a1.setter(sc.nextInt(),sc.next(),sc.nextDouble());

         System.out.println("Enter accNum,accType and balance for student2:");
        a2.setter(sc.nextInt(),sc.next(),sc.nextDouble());

         System.out.println("Enter accNum,accType and balance for student3:");
        a3.setter(sc.nextInt(),sc.next(),sc.nextDouble());

        a1.getter();
        a2.getter();
        a3.getter();

        sc.close();
        
    }
}
