public class Searching {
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

    public int helper(Node head, int key){
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx+1;
    }
    public int recSearch(int key){
        return helper(head, key);
    }

    // Reverse of LinkedList
    public void Reverse(){
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
    public static void main(String[] args) {
        Searching sr = new Searching();
        sr.addFirst(2);
        sr.addFirst(1);
        sr.addLast(3);
        sr.addLast(5);
        sr.addMiddle(3, 4);
        sr.Print();
        // System.out.println(size);
        // System.out.println(sr.itrSearch(3));
        // System.out.println(sr.itrSearch(10));
        // System.out.println(sr.recSearch(3));
        // System.out.println(sr.recSearch(10));
        sr.Reverse();
        sr.Print();
    }
}
