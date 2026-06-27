class MyThread extends Thread
{
    MyThread()
    {
        start();
    }

    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            System.out.println("Child Thread "+i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class A1 {
    public static void main(String[] args) {
        
        MyThread th=new MyThread();

        for(int i=1;i<=5;i++){
            
            System.out.println("Parent Thread "+i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}