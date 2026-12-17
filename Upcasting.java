class Up{
    void abc(){
        System.out.println("I am upper class.");
    }
}
class Down extends Up{
    void abc(){
        System.out.println("I am lower class.");
    }
}
public class Upcasting {
    public static void main(String[] args) {
        Up u=new Up();
        u.abc();
        Up obj=new Down();
        obj.abc();
        u.abc();
        Down d=(Down)obj;
        ((Down)obj).abc();
        // d.abc();
    }
}
