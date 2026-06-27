import java.util.Scanner;
public class A3b{
    
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int i=sc.nextInt();
        System.out.println("int number=");
        Float f=sc.nextFloat();
        System.out.println("float number:"+f);
        Double d=sc.nextDouble();
        System.out.println("Double Number:"+d);
        char c=sc.next().charAt(0);
        System.out.println("Charcter:"+c);
        byte b=sc.nextByte();
        System.out.println("Byte:"+b);
        String s=sc.next();
         System.out.println("String:"+s);
         sc.nextLine();
        String sen=sc.nextLine();
        System.out.println("sentence:"+sen);
        sc.close();

    }
}
