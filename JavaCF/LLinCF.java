import java.util.LinkedList;
public class LLinCF {

    public static void main(String[] args) {
        // Create  - (Objects->int,float,boolean)<->(Integer,float, Character)-> class
        LinkedList<Integer> ll = new LinkedList<>();
        // add
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);
        System.out.println(ll);//0->1->2
        // Remove
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll); // 1
    }
}