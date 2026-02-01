public class RemoveFromEnd {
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
    public static int size;
    public void addFirst(int data){
        // Step 1: Create a new Node    
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        
        // Step 2: newNode next = head
        newNode.next = head;
        // Step 3: head = newNode
        head = newNode; 
    }

    public void addLast(int data){
        // step 1 ceate newNode
        Node newNode = new Node(data);
        size++;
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

    public void addMiddle(int idx, int data){
        if(idx == 0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        while (i<idx-1) {
            temp = temp.next;
            i++;
        }
        // i = idx-1; temp->prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Find & Remove nth Node from End.
    public void deleteNthFromEnd(int n){
        // Calculate size by self made code
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if(n == sz){
            // delete head  which is last se head.
            head = head.next;  //remove first
            return;
        }

        // sz-n
        int i = 1;
        int iToFind = sz-n;
        Node prev = head;
        while (i<iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return;
    }
    public static void main(String[] args) {
        RemoveFromEnd rf = new RemoveFromEnd();
        rf.addFirst(2);
        rf.addFirst(1);
        rf.addLast(3);
        rf.addLast(5);
        rf.addMiddle(3, 4);
        rf.Print();
        rf.deleteNthFromEnd(3);
        rf.Print();
    }
}
