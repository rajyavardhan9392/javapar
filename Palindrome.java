
import java.util.Scanner;

public class Palindrome {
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
    int pow(int a, int b)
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
        Palindrome p=new Palindrome();
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int f=0,t=n;
        while(n>0)
        {
            int t1=n%10;
            int t2=n/p.pow(10,p.len(n)-1);
            if(t1!=t2)
                f=1;
            n=n/10;
            n=n%p.pow(10,p.len(n)-1);
        }
        if(f==0)
            System.out.println(t+" is a palindrome number.");
        else
            System.out.println(t+" is not a palindrome number.");
    }
}
