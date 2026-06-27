import java.util.Scanner;

public class C7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            int arr[]={0,1,2,4,5,6,7};
            System.out.println("Enter number of rotations:");
            int n=sc.nextInt();

            for(int i=0;i<n;i++)
            {
                int temp=arr[0];
                for(int j=0;j<arr.length-1;j++)
                {
                    arr[j]=arr[j+1];
                }
                arr[arr.length-1]=temp;
            }
            System.out.println("Rotated Array:");
            for(int i:arr)
            {
                System.out.print(i+" ");
            }
            System.out.println();
            System.out.print("Enter element to search:");
            int e=sc.nextInt();

            C7 search=new C7();
            int idx=search.searchEle(arr, e);
            if(idx!=-1)
            {
                System.out.println("Element "+e+" found at index "+idx);
            }
            else{
                System.out.println(idx);
            }
    }
    int searchEle(int arr[],int e)
    {
        int index=-1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==e)
            {
                index=i;
            }
        }
        return index;
    }
}
