public class Palindrom {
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
    // Slow-Fast Aapproach
    // Palindrom
    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next; // +1
            fast = fast.next.next;// +2
        }
        return slow; // slow is my midNode
    }
    
    public boolean checkPalindrom(){
        // Base case
        if(head == null || head.next == null){
            return true;
        }

        // step 1 -> Find mid
        Node midNode = findMid(head);
        // step 2 -> reverse 2nd half
        Node prev = null;
        Node curr = midNode;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        } 
        Node right = prev;  //Rifht half head
        Node left = head;

        //step 3 -> check left half and right half equal.
        while (right != null) {
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
    public static void main(String[] args) {
        Palindrom pd = new Palindrom();
        pd.addLast(1);
        pd.addLast(2);
        pd.addLast(2);
        pd.addLast(1);
        pd.Print();
        System.out.println(pd.checkPalindrom());
    }
}
