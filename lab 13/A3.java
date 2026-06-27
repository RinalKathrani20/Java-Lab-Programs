class MyThread1 extends Thread
{
    MyThread1()
    {
        start();
    }

    public void run()
    {
        for(int i=1;i<=20;i++)
        {
            if(i%2==0)
            {
                System.out.println("Even Thread " +i);

                try {
                    sleep(500);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
    }
}

class MyThread2 extends Thread
{
    MyThread2()
    {
        start();
    }

    public void run()
    {
        for(int i=1;i<=20;i++)
        {
            if(i%2!=0)
            {
                System.out.println("odd Thread "+i);

                try {
                    sleep(1000);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
    }
}




public class A3 {
    public static void main(String[] args) {
        
        MyThread1 th1=new MyThread1();
        MyThread2 th2=new MyThread2();
    }
}
