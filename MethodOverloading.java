
import java.util.Scanner;

public class MethodOverloading {
    static int add(int a,int b)
    {
        return a+b;
    }
    int add(int a,int b,int c)
    {
        return a+b+c;
    }
    public static void main(String[] args) {
        Calci s=new Calci();
        MethodOverloading m=new MethodOverloading();
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println(add(a,b));
        System.out.println(m.add(a,b,5));
        System.out.println(s.add(a,b));
        System.out.println(s.add(a,b,5));
        System.out.println(s.add(a,b,32.5,45.5));
        System.out.println(s.add(a,b,2.5f));
    }
}
class Calci{
    public int add(int a,int b)
    {
        return a+b;
    }
    int add(int a,int b,int c)
    {
        return a+b+c;
    }
    public double add(int a,int b,double c,double d)
    {
        return a+b+c+d;
    }
    public float add(int a,int b,float c)
    {
        return a+b+c;
    }
}
