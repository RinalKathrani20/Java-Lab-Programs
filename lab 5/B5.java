import java.util.Scanner;

public class B5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="stream";

        for(int i=1;i<=s.length();i++)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print(s.charAt(j));
            }
            System.out.println();
        }
        sc.close();
    }
}
