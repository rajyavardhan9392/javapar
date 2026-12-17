public class MissingNumber {
    public static void main(String[] args) {
        int[] a={0,1,2,4,5};
        int n=a.length;
        int sum=n*(n+1)/2;
        int s=0;
        for(int i=0;i<n;i++)
        {
            s=s+a[i];
        }
        System.out.println(sum-s);
    }
}
