

import java.util.*;
public class UserInput {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=(int)('a');
        System.out.println(n);
        String d=s.nextLine();

        String[] srit=d.split(" ");
        for(int i=0;i<srit.length;i++)
        {
            System.out.println(srit[i]);
        }
        // System.out.println();
        // int []a=new int[srit.length];
        // for(int i=0;i<srit.length;i++)
        // {
        //     a[i]=Integer.parseInt(srit[i]);
        //     System.out.println(a[i]);
        // }
        System.out.println();
        float []f=new float[srit.length];
        for(int i=0;i<srit.length;i++)
        {
            f[i]=Float.parseFloat(srit[i]);
            System.out.println(f[i]);
        }
        // System.out.print("Enter an integer value:");
        // int a=s.nextInt();
        // System.out.print("Enter a character value:");
        // char b=s.next().charAt(0);
        // System.out.println(b);
        // System.out.print("Enter a string value without spaces:");
        // String c=s.next();
        // s.nextLine();
        // System.out.print("Enter a string value with spaces:");
        // String d=s.nextLine();
        // int[] arr=new int[5];
        // System.out.println("Enter 5 integer elements:");
        // for(int i=0;i<5;i++)
        // {
        //     System.out.print("Enter "+(i+1)+" element value:");
        //     arr[i]=s.nextInt();
        // }
        // char[] student=new char[5];
        // System.out.println("Enter 5 character elements:");
        // for(int i=0;i<5;i++)
        // {
        //     System.out.print("Enter "+(i+1)+" element value:");
        //     student[i]=s.next().charAt(0);
        // }
        // float[] mark=new float[5];
        // System.out.println("Enter 5 float elements:");
        // for(int i=0;i<5;i++)
        // {
        //     System.out.print("Enter "+(i+1)+" element value:");
        //     mark[i]=s.nextFloat();
        // }
        // double[] num=new double[5];
        // System.out.println("Enter 5 double elements:");
        // for(int i=0;i<5;i++)
        // {
        //     System.out.print("Enter "+(i+1)+" element value:");
        //     num[i]=s.nextDouble();
        // }
        // System.out.println("Enter 5 strings:");
        // String[] sub=new String[5];
        // for(int i=0;i<5;i++)
        // {
        //     System.out.print("Enter "+(i+1)+" string:");
        //     sub[i]=s.next();
        // }
        // s.nextLine();
        // System.out.println("Enter 5 strings:");
        // String[] supe=new String[5];
        // for(int i=0;i<5;i++)
        // {
        //     System.out.print("Enter "+(i+1)+" string:");
        //     supe[i]=s.nextLine();
        // }

    }
}
