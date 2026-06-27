import java.util.Scanner;

class RDKException extends Exception
{
    RDKException(String msg)
    {
        super(msg);
    }
}

class BankAccount
{
    int a_num;
    double bal;
    BankAccount(int a_num)
    {
        this.a_num=a_num;
        bal=1000;
    }

    double dispBal()
    {
        return bal;
    }

    void creditBal(double amt)
    {
        bal=bal+amt;
    }
    void debitBal(double amt) throws Exception
    {

        if(bal<1000)
        {
            throw new RDKException("Not Enough Balance");
        }
        this.bal=this.bal-amt;
    }
}

public class A2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        BankAccount b=new BankAccount(111);

        while(true)
        {
        System.out.println("Enter choice 1-disp 2-credit 3-debit 4-exit:");
        int ch=sc.nextInt();

        switch (ch) {
            case 1:
                System.out.println("bal="+b.dispBal());
                break;

            case 2:
                System.out.println("Enter Amount");
                double camt=sc.nextDouble();
                b.creditBal(camt);
                System.out.println("Credited balance"+b.dispBal());
                break;

            case 3:
                System.out.println("Enter Amount:");
                double damt=sc.nextDouble();
                try {
                    b.debitBal(damt);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                System.out.println("Debited Balance="+b.dispBal());
                break;

            case 4:
                System.exit(0);
                break;
        
            default:
                break;
        }
        }

    }
}
