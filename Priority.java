
import java.util.PriorityQueue;

class Employee{
    String name;
    int salary;

    Employee(String n,int s) {
        this.name=n;
        this.salary=s;
    }
}
public class Priority {
    public static void main(String[] args) {
        // PriorityQueue<Integer> pq=new PriorityQueue<>();
        // pq.offer(1);
        // pq.offer(2);
        // pq.offer(8);
        // pq.offer(3);
        // pq.offer(6);
        // pq.offer(5);
        // int c=0,k=4;
        // while(!pq.isEmpty() && c<k-1)
        // {
        //     c++;
        //     pq.poll();
        // }
        // System.out.println(pq.poll());
        PriorityQueue<Employee> pq=new PriorityQueue<>((a,b)->b.salary-a.salary);
        pq.offer(new Employee("raju",7363647));
        pq.offer(new Employee("madan",6254456));
        pq.offer(new Employee("pavan",151843));
        System.out.print(pq.peek().name);
        for(Employee x:pq)
        {
            System.out.println(x.name+" "+x.salary);
        }
    }
}
