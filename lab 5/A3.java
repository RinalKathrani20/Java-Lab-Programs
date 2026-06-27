import java.util.Scanner;

public class A3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    
        System.out.println("Enter Array Size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int rev[]=new int[n];

        for(int i=0;i<arr.length;i++)
        {
            System.out.println("Enter arr["+i+"]=");
            arr[i]=sc.nextInt();
        }
        A3 r=new A3();
        rev=r.revArr(arr, rev);
        System.out.println("Reversed Array:");
        for(int i:rev)
        {
            System.out.println(i);
        }
        sc.close();

    }
    int[] revArr(int arr[],int rev[])
    {
        int j=0;
        for(int i=arr.length-1;i>=0;i--)
            {
                rev[j]=arr[i];
                j++;
            }
            return rev;
    }
}
