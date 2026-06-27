    class Employee
{
    int salary = 50000;

    public void work()
    {
        System.out.println("Employee is working.");
    }

    public int getSalary()
    {
        return salary;
    }
}

class HRManager extends Employee
{
    public void work()
    {
        System.out.println("HR Manager is managing employees.");
    }

    public void addEmployee()
    {
        System.out.println("New employee added successfully.");
    }
}

public class A2
{
    public static void main(String[] args)
    {
        Employee e = new Employee();

        System.out.println("Employee Details");
        e.work();
        System.out.println("Salary = " + e.getSalary());

        System.out.println();

        HRManager hr = new HRManager();

        System.out.println("HR Manager Details");
        hr.work();
        System.out.println("Salary = " + hr.getSalary());
        hr.addEmployee();
    }
}