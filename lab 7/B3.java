import java.util.Scanner;

class VowelCount{
    String sen;

    void setter(String sen)
    {
        this.sen=sen;
    }
    void Count()
    {
        int count1=0,count2=0,count3=0,count4=0,count5=0;
            
                for(int i=0;i<sen.length();i++)
                {
                    if(sen.charAt(i)=='a')
                    {
                        count1++;
                    }
                    else if(sen.charAt(i)=='e')
                    {
                        count2++;
                    }
                     else if(sen.charAt(i)=='i')
                    {
                        count3++;
                    }
                     else if(sen.charAt(i)=='o')
                    {
                        count4++;
                    }
                     else if(sen.charAt(i)=='u')
                    {
                        count5++;
                    }
                
            
        }
        System.out.println("Count of each Vowel (a,e,i,o,u)="+count1+","+count2+","+count3+","+count4+","+count5);
    }

}

public class B3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while(true)
        {
        VowelCount v=new VowelCount();
        System.out.println("Enter a String=");
        v.setter(sc.next());
        if(v.sen.equals("exit"))
        {
            break;
        }
        v.Count();
        }
        
    }
}
