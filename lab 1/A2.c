#include<stdio.h>
void main()
{
    int i=0,n,sum=0,rem;
    printf("enter n:");
    scanf("%d",&n);

    while(n!=0)
    {
        rem=n%10;
        sum=sum+rem;
        n=n/10;
    }
    printf("sum of numbers=%d",sum);
}