import java.util.Scanner;

class House
{
    // Private instance variables
    private String address;
    private int numberOfRooms;
    private double area;

    // Setter methods
    public void setAddress(String address)
    {
        this.address = address;
    }

    public void setNumberOfRooms(int numberOfRooms)
    {
        this.numberOfRooms = numberOfRooms;
    }

    public void setArea(double area)
    {
        this.area = area;
    }

    // Getter methods
    public String getAddress()
    {
        return address;
    }

    public int getNumberOfRooms()
    {
        return numberOfRooms;
    }

    public double getArea()
    {
        return area;
    }

    // Method to calculate house price
    public double calculatePrice(double pricePerSquareMeter)
    {
        return area * pricePerSquareMeter;
    }
}

public class C5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        House h = new House();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        h.setAddress(address);

        System.out.print("Enter Number of Rooms: ");
        h.setNumberOfRooms(sc.nextInt());

        System.out.print("Enter Area (sq. meter): ");
        h.setArea(sc.nextDouble());

        System.out.print("Enter Price per Square Meter: ");
        double price = sc.nextDouble();

        System.out.println("\nHouse Details");
        System.out.println("Address: " + h.getAddress());
        System.out.println("Number of Rooms: " + h.getNumberOfRooms());
        System.out.println("Area: " + h.getArea());

        System.out.println("House Price = " + h.calculatePrice(price));

        sc.close();
    }
}

