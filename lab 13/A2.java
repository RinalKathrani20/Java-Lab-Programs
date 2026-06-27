class MyThread1 implements Runnable{
    Thread t;
    MyThread1()
    {
        t=new Thread(this);
        t.start();
    }

    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            System.out.println("Good Morning");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


class MyThread2 implements Runnable{
    Thread t;
    MyThread2()
    {
        t=new Thread(this);
        t.start();
    }

    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            System.out.println("Good Afternoon");

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}




public class A2 {
    public static void main(String[] args) {
        
        MyThread1 th1=new MyThread1();
        MyThread2 th2=new MyThread2();
    }
}
