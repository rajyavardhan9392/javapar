public class Union {
    public static void main(String[] args)
    {
        int[] n1={1,2,3,4,5},n2={1,2,7};
        for(int i=0;i<n1.length;i++)
        {
            System.out.print(n1[i]+" ");
        }
        for(int j=0;j<n2.length;j++)
        {
            int c=0;
            for(int k=0;k<n1.length;k++)
            {
                if(n2[j]==n1[k])
                {
                    c++;
                    break;
                }
            }
            if(c==0)
                System.out.print(n2[j]+" ");
        } 
    }
}
