
class Vehicle{
    static void run()
    {
        System.out.println("Vehicle is running");
    }
}
class Car extends Vehicle{
    static void run()
    {
        System.out.println("Car is running");
    }
}
public class Overriding {
    public static void main(String[] args) {
        Vehicle p=new Vehicle();
        Car c=new Car();
        Vehicle v=new Car();
        Vehicle.run();
        Car.run();
        p.run();
        c.run();
        v.run();
    }
}
