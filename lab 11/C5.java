interface Playable
{
    void play();
}

class Football implements Playable
{
    public void play()
    {
        System.out.println("plays football");
    }
}
class Volleyball implements Playable
{
    public void play()
    {
        System.out.println("plays volleyball");
    }
}

class Basketball implements Playable
{
    public void play()
    {
        System.out.println("plays Basketball");
    }
}

public class C5 {
    public static void main(String[] args) {

        Football f=new Football();
        f.play();

        Volleyball v=new Volleyball();
        v.play();

        Basketball b=new Basketball();
        b.play();
    }
}
