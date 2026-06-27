import java.util.Scanner;

class A1
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter i:");
        int i=sc.nextInt();

        System.out.println("Enter j:");
        int j=sc.nextInt();

        System.out.println("Enter k:");
        int k=sc.nextInt();

        int arr[]=new int[3];

        try{
            int ans=j/i;
            System.out.println("j/i="+ans);
            System.out.println(arr[k]);
        }
        catch(ArithmeticException ae)
        {
            System.out.println("Can't divide by zero "+ae.toString());
        }
        catch(ArrayIndexOutOfBoundsException aie)
        {
            System.out.println("Can't access element out of Range "+aie.toString());
        }
    }
}