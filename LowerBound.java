public class LowerBound {
    public static void main(String[] args)
    {
        int[] a={3,5,8,15,19};
        int n=a.length;
        int x=9;
        for(int i=0;i<n;i++)
        {
            if(a[i]>=x)
            {
                System.out.println("Loer Bound:"+i);
                break;
            }
        }
    }
}
