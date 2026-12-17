import java.util.Scanner;
public class FirstDigit {
    public static void main(String[] args) {
        Scanner a=new Scanner(System.in);
        int n=a.nextInt();
        while(n>=10)
        {
            n=n/10;
        }
        System.out.println(n);
    }
}
