import java.util.Scanner;

abstract class BankAccount{

    double balance;

    BankAccount(double balance)
    {
        this.balance=balance;
    }
    abstract public void deposit(double amount);
    abstract public void withdraw(double amount);
}

class SavingAccount extends BankAccount
{
    SavingAccount(double balance){
        super(balance);

    }

    public void deposit(double amount)
    {
        balance=balance+amount;
        System.out.println("Balance:"+balance);
    }

    public void withdraw(double amount)
    {
        if(balance - amount <5000)
        {
            System.out.println("Cannot withdraw! Minimum account balance should be 5000");
        }
        else{
            System.out.println("your updated balance:"+balance);
        }
    }


}

class CurrentAccount extends BankAccount
{
    CurrentAccount(double balance){
        super(balance);

    }

    public void deposit(double amount)
    {
        balance=balance+amount;
        System.out.println("Balance:"+balance);
    }

    public void withdraw(double amount)
    {
        if(balance<0)
        {
            System.out.println("Cannot withdraw!");
        }
        else{
            System.out.println("Updated balance is:"+(balance-amount));
        }
    }
}



public class A2 {
    public static void main(String[] args) {
    
        Scanner sc=new Scanner(System.in);

        BankAccount b;

        System.out.println("Enter choice 1-SavingAccount 2-CurrentAccount");
        
        int choice =sc.nextInt();

        if(choice==1)
        {
            b=new SavingAccount(2000);
        }
        else
        {
            b=new CurrentAccount(1000);
        }

        b.deposit(1000);
        b.withdraw(2000);

        
    }
}
