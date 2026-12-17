
import java.util.Scanner;

public class Delete {
    int len(int n)
    {
        int c=0;
        while(n>0)
        {
            c++;
            n/=10;
        }
        return c;
    }
    int pow(int a,int b)
    {
        int p=1;
        while(b>0)
        {
            p=p*a;
            b--;
        }
        return p;
    }
    public static void main(String[] args) {
        Delete d=new Delete();
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int pos=s.nextInt();
        int t=n%d.pow(10,d.len(n)-pos);
        n=n/d.pow(10,d.len(n)-pos);
        n=n/10;
        int f=d.len(t);
        n=n*d.pow(10,f)+t;
        System.out.println(n);
    }
}
