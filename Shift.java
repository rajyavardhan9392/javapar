
import java.util.Scanner;

public class Shift {
    public static void main(String [] args)
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            System.out.println("Left Shift of "+a+" by "+i+" positions:"+(a<<i));
            System.out.println("Right Shift of "+a+" by "+i+" positions:"+(a>>i));
        }
    }
}
