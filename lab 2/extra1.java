//print Fibonacci series=0,1,1,2,3,5,8  
/*
ft+st=nt
0+1=1
1+1=2
1+2=3
2+3=5
3+5=8
5+8=13
*/
import java.util.Scanner;
public class extra1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int i,ft=0,st=1;
        System.out.println("Enter a number:");
        int j=sc.nextInt();
        System.out.println("Fibonacci series for "+j+" terms");
        for(i=1;i<=j;i++)
        {
            System.out.print(ft+",");
            int nt=ft+st;
            ft=st;
            st=nt;  
        }
        sc.close();
    }
}
