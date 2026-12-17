public class ConsecutiveOne {
    public static void main(String[] args) {
        int[] a={1,1,0,0,1,1,1,0};
        int max=0,count=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]==1)
                count++;
            else
            {
                if(count>max)
                    max=count;
                count=0;
            }
        }
        System.out.print("Max Concecutive ones:"+max);
    }
}
