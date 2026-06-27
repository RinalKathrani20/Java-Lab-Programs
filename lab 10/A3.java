abstract class vehicle{

    abstract public void startEngine();
    abstract public void stopEngine();
}

class Car extends vehicle{
    public void startEngine()
    {
        System.out.println("Car starts");
    }
    public void stopEngine()
    {
        System.out.println("Car stops");
    }
}
class Motorcycle extends vehicle{
    public void startEngine()
    {
        System.out.println("Motorcycle starts");
    }
    public void stopEngine()
    {
        System.out.println("Motorcycle stops");
    }
}

public class A3 {
    public static void main(String[] args) {
        
        vehicle v1=new Car();
        vehicle v2=new Motorcycle();

        v1.startEngine();
        v1.stopEngine();

        v2.startEngine();
        v2.stopEngine();
    }
}
