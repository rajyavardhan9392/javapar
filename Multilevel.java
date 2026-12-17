class Grandfather{
    void grandfather(){
        System.out.println("He purchased a land.");
    }
}
class Father extends Grandfather{
    void father()
    {
        System.out.println("He built a house of first floor in the inherited land.");
    }
}
class Son extends Father{
    void son()
    {
        System.out.println("He remodeled the inherited house.");
    }
}
public class Multilevel {
    public static void main(String[] args)
    {
        Son s=new Son();
        s.grandfather();
        s.father();
        s.son();
    }
}
