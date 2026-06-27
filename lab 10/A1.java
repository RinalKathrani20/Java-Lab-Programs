abstract class vegetable{

    String  color;

    abstract public String toString();
}

class Potato extends vegetable
{
    

    public String toString()
    {
        super.color="yellow";
        return "vegetable_name=Potato,vegetable_color="+super.color;
    }
}

class Brinjal extends vegetable
{
    

    public String toString()
    {
        super.color="violet";
        return "vegetable_name=brinjal,vegetable_color="+super.color;
    }
}

class Tomato extends vegetable
{
    

    public String toString()
    {
        super.color="red";
        return "vegetable_name=Tomato,vegetable_color="+super.color;
    }
}

public class A1 {
    public static void main(String[] args) {
        

        vegetable v1=new Potato();
        vegetable v2=new Brinjal();
        vegetable v3=new Tomato();

        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);
    }
}
