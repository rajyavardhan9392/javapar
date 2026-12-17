class Father{
    void father()
    {
        System.out.println("Father owns a bike.");
    }
}
class Son extends Father{
    void son()
    {
        System.out.println("Son owns a car.");
    }
}
public class Single {
    public static void main(String[] args) {
        Son s=new Son();
        s.father();
        s.son();
    }
}
