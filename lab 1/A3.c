#include<stdio.h>
void main()
{
    int n,i,sum=0;
    printf("enter n:");
    scanf("%d",&n);
    int arr[n];

    for(i=0;i<n;i++)
    {
        printf("enter elements:");
        scanf("%d",&arr[i]);
    }
    for(i=0;i<n;i++)
    {
        if(arr[i]%2==0)
        {
            sum=sum+arr[i];
        }
    }
    printf("sum of even numbers in 1-D array:%d",sum);
}