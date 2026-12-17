public class Super{
    public static void main(String[] args)
    {
        new child();
    }
}
class gp{
    gp(){
        System.out.println("hi iam gp");
    }
}
class parent extends gp{
    parent(){
        this(6);
        System.out.println("Hi iam parent");
    }
    parent(int i)
    {
        System.out.println("parent arg");
    }
}
class child extends parent{
    child()
    {
        System.out.println("hi i am child");
    }
}

