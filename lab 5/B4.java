import java.util.Scanner;

public class B4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Array Size:");
        int n=sc.nextInt();

        int arr1[]=new int[n];
        int arr2[]=new int[n];

        for(int i=0;i<arr1.length;i++)
        {
            System.out.println("Enter arr1["+i+"]=");
            arr1[i]=sc.nextInt();
        }

        System.out.println("Original Array:");
        for(int i=0;i<arr1.length;i++)
        {
            System.out.println(" arr1["+i+"]="+arr1[i]);
        }

        B4 c=new B4();
        arr2=c.copyArr(arr1, arr2);

        System.out.println("Copied Array:");
        for(int i=0;i<arr1.length;i++)
        {
            System.out.println("arr2["+i+"]="+arr2[i]);
        }
        
    }
    int[] copyArr(int[] arr1,int arr2[])
    {
        int j=0;
        for(int i=0;i<arr1.length;i++)
        {
            arr2[j]=arr1[i];
            j++;
        }
        return arr2;
    }
}
