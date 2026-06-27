class BankAccount{
    int accountNo;
    double balance;
    static String bankName;
    static double InterestRate;


    BankAccount(int accountNo,double balance)
    {
        this.accountNo=accountNo;
        this.balance=balance;
    }

    static void setter()
    {
        bankName="ICICI";
        InterestRate=4.5;
    }

    void getter()
    {
        System.out.println(this.accountNo+":"+this.balance+":"+bankName+":"+InterestRate);
    }
}

public class A3 {
    public static void main(String[] args) {
        
        BankAccount b1=new BankAccount(1111,200000 );
        BankAccount b2=new BankAccount(2222, 5000000);

        b1.setter();
        b2.setter();
        b1.getter();
        b2.getter();
    }
}
