import java.util.Scanner;


public class C6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        int len = str.length();

        System.out.println("Length = " + len);

        System.out.print("Second half of the string: ");

        for (int i = len / 2; i < len; i++) {
            System.out.print(str.charAt(i));
        }

        sc.close();
    }
}