//     d
//    d a
//   d a r
//  d a r s
// d a r s h
//d a r s h a n
#include<stdio.h>
void main()
{
    char str[7]="darshan";
    int i,j,n=7;
    for(i=1;i<=n;i++)
    {
        for(j=1;j<=n-i;j++)
        {
            printf(" ");
        }
        for(j=1;j<=i;j++)
        {
            printf("%c ",str[j-1] );
        }
        printf("\n");
    } 
}