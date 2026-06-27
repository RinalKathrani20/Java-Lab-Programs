interface Transport
{
    void deliver();

}

abstract class Animal
{
    
}

    class Tiger extends Animal
    {
        public void disp()
        {
            System.out.println("tiger");
        }
    }
    class Camel extends Animal implements Transport
    {
        public void deliver()
        {
            System.out.println("deliver from camel");
        }
    }

    class deer extends Animal 
    {
        public void disp()
        {
            System.out.println("deer");
        }
    }

    class donkey extends Animal implements Transport
    {
        public void deliver()
        {
            System.out.println("deliver from donkey");
        }
    }

public class B3 {
    public static void main(String[] args) {
        
        Animal obj[]=new Animal[4];

        obj[0]=new Tiger();
        obj[1]=new Camel();
        obj[2]=new deer();
        obj[3]=new donkey();

        for(int i=0;i<4;i++)
        {
            if(obj[i] instanceof Transport )
            {
                ((Transport)obj[i]).deliver();
            }
        }
    }
}
