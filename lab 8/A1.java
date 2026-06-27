import java.util.Scanner;

class time{
    int hour;
    int minute;
    int second;

    time()
    {
        this.hour=0;
        this.hour=0;
        this.second=0;
    }

    time(int hour,int minute,int second)
    {
        this.hour=hour;
        this.minute=minute;
        this.second=second;
    }
     static time addTime(time t1,time t2)
    {
        int newhour=t1.hour+t2.hour;
        int newminute=t1.minute+t2.minute;
        int newsecond=t1.second+t2.second;

        if(newsecond>=60)
        {
            newminute=newminute+newsecond/60;
            newsecond=newsecond%60;
        }
        if(newminute>=60)
        {
            newhour=newhour+newminute/60;
            newminute=newminute%60;
        }
        time t3=new time(newhour,newminute,newsecond);
    
        return t3;
        
    }

    
}

class A1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        time t1=new time(2, 55, 55);
        time t2=new time(3, 7, 10);

        time t3=time.addTime(t1, t2);
        System.out.println(t3.hour+":"+t3.minute+":"+t3.second);

        

        
    }
}