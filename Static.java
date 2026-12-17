public class Static {
    static int add(int a,int b)
    {
        return a+b;
    }
    float add(float a, int b)
    {
        return a+b;
    }
    public static void main(String[] args)
    {
        Static a=new Static();
        int c=4,d=5;
        System.out.println(Static.add(c,d));
        float res=a.add(5.2f,4);
        System.out.println(res);
    }
}
