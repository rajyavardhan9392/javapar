interface Employee
{
    void emplname();
    void emplsal();
    void emplId();
    void emplcompanyname();
    default void hours()
    {
        System.out.println("9AM to 5PM");
    }

    default void food()
    {
        System.out.println("Free meal");
    }

    default void leaves()
    {
        System.out.println("8 days a month");
    }
}

class Swiggy implements Employee
{
    public void emplname()
    {
        System.out.println("Employee Name: Raju");
    }

    public void emplsal()
    {
        System.out.println("Employee Salary: 1025000");
    }

    public void emplId()
    {
        System.out.println("Employee ID: 1234");
    }

    public void emplcompanyname()
    {
        System.out.println("Employee company: Swiggy");
    }
}

class Amazon implements Employee
{
    public void emplname()
    {
        System.out.println("Employee Name: Madhan");
    }

    public void emplsal()
    {
        System.out.println("Employee Salary: 2055000");
    }

    public void emplId()
    {
        System.out.println("Employee ID: 4567");
    }

    public void emplcompanyname()
    {
        System.out.println("Employee company: Amazon");
    }
}

public class Company
{
    public static void main(String[] args)
    {
        Swiggy s=new Swiggy();
        s.emplname();
        s.emplsal();
        s.emplId();
        s.emplcompanyname();
        s.hours();
        s.food();
        s.leaves();
    System.out.println("*******************************************************************");
        Amazon a=new Amazon();
        a.emplname();
        a.emplsal();
        a.emplId();
        a.emplcompanyname();
        a.hours();
        a.food();
        a.leaves();
    }
}