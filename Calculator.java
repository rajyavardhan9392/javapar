
import java.util.Scanner;

public class Calculator {
    int add(int a,int b)
    {
        return a+b;
    }
    int sub(int a,int b)
    {
        return a-b;
    }
    int mul(int a,int b)
    {
        return a*b;
    }
    int div(int a,int b)
    {
        return a/b;
    }
    int mod(int a,int b)
    {
        return a%b;
    }
    public static void main(String[] args) {
        Calculator c=new Calculator();
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        System.out.println("Addition: "+c.add(a,b));
        System.out.println("Subtraction: "+c.sub(a,b));
        System.out.println("Multiplication: "+c.mul(a,b));
        System.out.println("Division: "+c.div(a,b));
        System.out.println("Modular Division: "+c.mod(a,b));
    }
}
