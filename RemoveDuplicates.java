public class RemoveDuplicates {
    public static void main(String[] args) {
        int a[]={1,1,1,2,2,3,3,4};
        int n=a.length;
        int d=0;
        for(int i=0;i<n-1;i++)
        {
            if(a[i]!=a[i+1])
                a[d++]=a[i];
        }
        for(int i=0;i<d;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}
