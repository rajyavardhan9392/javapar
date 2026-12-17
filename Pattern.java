public class Pattern{
    public static void main(String[] args)
    {
        // Scanner s=new Scanner(System.in);
        // int n=s.nextInt();
        int n=4;
        if(n%2==0){
            for(int i=0;i<2*n-1;i++)
            {
                for(int j=0;j<2*n-1;j++)
                {
                    if(i+j>=2*n-1 && i-j>0)  
                        System.out.print(i-(-n%2));
                    else if(i+j>=2*n-1 && i-j<=0)
                        System.out.print(j-(-n%2));
                    else if(i+j<2*n-1 && i-j>0)
                        System.out.print(n-j);
                    else if(i+j<2*n-1 && i-j<=0)
                        System.out.print(n-i);
                    else
                        System.out.print(" ");
                }
                System.out.println();
            }
        }
        else
        {
            for(int i=0;i<2*n-1;i++)
            {
                for(int j=0;j<2*n-1;j++)
                {
                    if(i+j>=2*n-1 && i-j>0)  
                        System.out.print(i-(n%2));
                    else if(i+j>=2*n-1 && i-j<=0)
                        System.out.print(j-(n%2));
                    else if(i+j<2*n-1 && i-j>0)
                        System.out.print(n-j);
                    else if(i+j<2*n-1 && i-j<=0)
                        System.out.print(n-i);
                    else
                        System.out.print(" ");
                }
                System.out.println();
            }
        }
    }
}