abstract class College{
    abstract void cse();
    abstract void ece();
}
class srit extends College{
    public void cse()
    {
        System.out.println("AI-ML");
        System.out.println("Java Stack");
    }
    void ece(){
        System.out.println("maths");
    }
}
public class Abstract {
    public static void main(String[] args)
    {
        new srit().cse();
        new srit().ece();
    }
}