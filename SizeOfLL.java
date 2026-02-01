public class SizeOfLL {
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
    // Remove First Node
    public int removeFirst(){
        if(size==0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }
    // Remove Last Node
    public int removeLast(){
        if(size == 0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size=0;
            return val;
        }
        // prev : i= size-2
        Node prev = head;
        for(int i=0;i<size-2;i++){
            prev = prev.next;
        }
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }
    // Searching
    public int itrSearch(int key){
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }
    public static void main(String[] args){
        SizeOfLL ll = new SizeOfLL();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.addMiddle(2, 3);
        ll.Print();  // 1->2->3->4->5
        //System.out.println(ll.size);
        //ll.removeFirst();
        //ll.Print();
        //ll.removeLast();
        //ll.Print();
        System.out.println(ll.size);
        System.out.println(ll.itrSearch(3));
        System.out.println(ll.itrSearch(10));

    }
}
