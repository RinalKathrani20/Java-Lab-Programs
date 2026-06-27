import java.util.Scanner;

class A
{
    int arr[]={2,4,1,3,5};

    int[] sortArray()
    {
        int temp;
        for(int i=0;i<arr.length-1;i++)
        {
             for(int j=0;j<arr.length-1;j++)
        {
           if(arr[j]>=arr[j+1])
           {
            temp=arr[j];
            arr[j]=arr[j+1];
            arr[j+1]=temp;
           }
        }
        }
           return arr;
    }

    int searchArray(int n)
    {
         int index=-1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==n)
            {
                index=i;
            }
        }
        return index;
    }

    int sumArray()
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
        }
        return sum;
    }

    double averageArray(int sum)
    {
        double Average=sum/arr.length;
        return Average;
    }
}



public class B4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        A m=new A();
        int[] arr=m.sortArray();
        for(int i:arr)
        {
            System.out.print(i+" ");
        }
        System.out.println();

        System.out.println("Enter element to search:");
        int n=sc.nextInt();

        int idx=m.searchArray(n);
        if(idx!=-1)
        {
            System.out.println("element found at index"+idx);
        }
        else
        {
            System.out.println("Element not found!");
        }
        
        int sum=m.sumArray();
        System.out.println("sum of array:"+sum);

        System.out.println("Average of Array="+m.averageArray(sum));

        sc.close();
    }
}
