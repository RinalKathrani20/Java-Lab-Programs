import java.util.Scanner;
public class B1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Temperature in Fahrenheit:");
        int f=sc.nextInt();

        System.out.println("Temperature in Celsius:"+((f-32)*5/9));
        sc.close();
    }
}
