public class SlidingSum {
    public static void main(String[] args) {
        int a[]={1,2,7,3,4};
        int n=a.length;
        int s=0,k=3;
        for(int i=0;i<k;i++)
            s=s+a[i];
        int max=s;
        for(int i=k;i<n;i++)
        {
            s=s+a[i]-a[i-k];
            if(max<s)
                max=s;
        }
        System.out.println(max);
    }
}
