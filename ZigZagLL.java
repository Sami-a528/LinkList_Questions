public class ZigZagLL {
    public static class Node {
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public void addLast(int data){
        // step 1 ceate newNode
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        // step 2 
        tail.next = newNode;
        // step 3
        tail = newNode;
    }
    public void Print(){
        
        Node temp = head;
        while (temp != null) {
           System.out.print(temp.data + "->");
           temp = temp.next;
        }
        System.out.println("null");
    }


    public void zigZag(){
        // find mid
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;

        // reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Zigzag merge -> alt merge
        Node left = head;
        Node right = prev;
        Node nextL, nextR;
        while (left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }
    }
    public static void main(String[] args) {
        ZigZagLL zz = new ZigZagLL();
        zz.addLast(1);
        zz.addLast(2);
        zz.addLast(3);
        zz.addLast(4);
        zz.addLast(5);
        zz.Print();//1->2->3->4->5
        zz.zigZag();
        zz.Print();
    }
}
