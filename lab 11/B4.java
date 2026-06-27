interface car{

    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBreak();
}

class Swift implements car
{
    public void moveForward()
    {
        System.out.println("Swift moves forward");
    }
    public void moveBackward()
    {
        System.out.println("Swift moves Backward");
    }
    public void moveLeft()
    {
        System.out.println("Swift moves left");
    }
    public void moveRight()
    {
        System.out.println("Swift moves Right");
    }
    public void applyBreak()
    {
        System.out.println("Swift applies break");
    }
}

class Thar implements car
{
    public void moveForward()
    {
        System.out.println("Thar moves forward");
    }
    public void moveBackward()
    {
        System.out.println("Thar moves Backward");
    }
    public void moveLeft()
    {
        System.out.println("Thar moves left");
    }
    public void moveRight()
    {
        System.out.println("Thar moves Right");
    }
    public void applyBreak()
    {
        System.out.println("Thar applies break");
    }
}


public class B4 {
    public static void main(String[] args) {
        
        Swift s=new Swift();
        s.moveForward();
        s.moveBackward();
        s.moveLeft();
        s.moveRight();
        s.applyBreak();

        Thar t=new Thar();
        t.moveForward();
        t.moveBackward();
        t.moveLeft();
        t.moveRight();
        t.applyBreak();
    }
}
