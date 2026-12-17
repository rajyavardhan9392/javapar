
import java.util.Scanner;

public class Strong {
    int fact(int n)
    {
        if(n==0 || n==1)
            return 1;
        return n*fact(n-1);
    }
    boolean strong(int n)
    {
        int t=n,s=0;
        while(n>0)
        {
            s=s+fact(n%10);
            n=n/10;
        }
        if(s==t)
            return true;
        return false;
    }
    public static void main(String[] args) {
        Strong a=new Strong();
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        System.out.println(a.strong(n));
    }
}
