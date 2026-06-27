public class C7 {
    public static void main(String[] args) {
        for(int i=100;i<=999;i++)
        {
            C7 p=new C7();
            p.prime(i);
        }
        
    }
    void prime(int i)
    {
        int count=0;
        for(int j=1;j<=i;j++)
        {
            if(i%j==0)
            {
                count=count+1;
            }
        }
         if(count==2)
        {
            System.out.println(i);
        }
    }
}
