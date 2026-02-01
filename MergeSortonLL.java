public class MergeSortonLL {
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
    public void addFirst(int data){
        // Step 1: Create a new Node    
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        
        // Step 2: newNode next = head
        newNode.next = head;
        // Step 3: head = newNode
        head = newNode; 
    }

    private Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;  // slow is a mid
    }

    private Node merge(Node head1, Node head2){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;
        while (head1 != null && head2 != null) {
            if(head1.data <= head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergedLL.next;
    }

    public Node mergeSort(Node head){
        if(head == null || head.next == null){
            return head;
        }
        // find mid
        Node mid = getMid(head);
        // Left and Right MergeSort
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        // merge
        return merge(newLeft, newRight);
    }
    public void Print(){
        
        Node temp = head;
        while (temp != null) {
           System.out.print(temp.data + "->");
           temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
       MergeSortonLL ms = new MergeSortonLL();
       ms.addFirst(1);
       ms.addFirst(2);
       ms.addFirst(3);
       ms.addFirst(4);
       ms.addFirst(5);
       // 5->4->3->2->1
       ms.Print();
       ms.head = ms.mergeSort(ms.head);
       ms.Print();
    }
}
