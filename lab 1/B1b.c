#include<stdio.h>
void main()
{
    int i,j,n=5,a=0;
    for(i=1;i<=n;i++)
    {
        a++;
        for(j=1;j<=n-i;j++)
        {
            printf(" ");
        }
        for(j=1;j<=i;j++)
        {
            printf("%d ",a);
        }
        printf("\n");
    }
}
