import java.util.Scanner;

public class A1 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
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
         A1 s=new A1();
         int sum =s.sumArr(arr);
         System.out.println("Sum of Array Elements:"+sum);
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
