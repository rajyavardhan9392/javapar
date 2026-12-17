public class MoveZeroes {
    // int count(int a[])
    // {
    //     int c=0;
    //     for(int i=0;i<a.length;i++)
    //         if(a[i]==0)
    //             c++;
    //     return c;
    // }
    void print(int a[])
    {
        int n=a.length;
        for(int i=0;i<n;i++) {    
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        MoveZeroes m=new MoveZeroes();
        int[] a={1,0,2,0,3,0,0,4};
        int d=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]!=0)
                a[d++]=a[i];
        }
        for(int i=d;i<a.length;i++)
            a[i]=0;
        m.print(a);
    }
}
