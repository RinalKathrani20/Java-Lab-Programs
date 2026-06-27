import java.util.Scanner;
public class A6 {
    
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Charcter:");
        char ch=sc.next().charAt(0);
        sc.close();

        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
        {
            System.out.println("character Entered is Vowel");
        }
        else{
            System.out.println("Character Entered is Consonant");
        }
    }
}
