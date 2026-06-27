class Random extends Thread{

    Random()
    {
        start();
    }

    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            int num =(int) (Math.random()*100);

            if(num%2==0)
            {
                Even e=new Even(num);
                e.start();
            }
            else{
                Odd o=new Odd(num);
                o.start();
            }


            try {
                sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


class Even extends Thread
{
    int num;
    Even(int num)
    {
        this.num=num;
    }

    public void run()
    {
        System.out.println(num*num);
    }
}


class Odd extends Thread
{
    int num;

    Odd(int num)
    {
        this.num=num;
    }

    public void run()
    {
        System.out.println(num*num*num);
    }
}


public class A5 {
    public static void main(String[] args) {
        
        Random r=new Random();
    
    }
}
