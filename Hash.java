
import java.util.HashSet;

public class Hash {
    public static void main(String[] args) {
        int a[]={1,2,3,1,2,4,1,6};
        HashSet<Integer> map=new HashSet<>();
        boolean flag=true;
        for(int i:a)
        {
            if(map.contains(i))
            {
                flag=false;
                System.out.println(i+" is first duplicate element");
                break;
            }
            else
                map.add(i);
        }
        if(flag)
            System.out.println("No duplicate in the array");
    }
}
