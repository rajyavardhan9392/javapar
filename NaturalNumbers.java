
import java.util.Scanner;

public class NaturalNumbers {
    static int add(int n)
    {
        int s=0;
        while(n>0)
        {
            s=s+n;
            n--;
        }
        return s;
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int su=NaturalNumbers.add(n);
        System.out.println(su);
    }
}
