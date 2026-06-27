import java.util.Scanner;

public class A2 {
    public static void main(String[] args)
     {
        Scanner sc=new Scanner(System.in);
        {
            System.out.println("Enter Array Size:");
            int n=sc.nextInt();

            int arr[]=new int[n];
            
            for(int i=0;i<arr.length;i++)
            {
                System.out.println("Enter arr["+i+"]=");
                arr[i]=sc.nextInt();
            }
             for(int i=0;i<arr.length;i++)
            {
                System.out.println("arr["+i+"]="+arr[i]);
            }
            A2 a=new A2();
            int sum=a.sumArr(arr);
            int Average=sum/arr.length;

            System.out.println("Average of Array Elements:"+Average);
        }
        sc.close();
    }
    int sumArr(int[] arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
        }
        return sum;
    }
}
    
