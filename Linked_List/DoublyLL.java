public class DoublyLL{
    public static class Node{
        int data;
        Node next;
        Node prev ; 

        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static Node head;
    public static Node tail;
    
    public static void print(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data +" ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }
    public static void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
        } else {
            newNode.next = null;
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;  // UPDATE tail to point to new last node
        }
    }

    public static int removeFirst(){
        if(head == null){
            System.out.println("Linked list is empty");
            return -1;
        }
        if(head.next == null){
            int val = head.data;
            head = tail = null;
            return val;
        }

        int val = head.data;
        head = head.next;
        head.prev =null;
        return val;
    }

    public static int removeLast(){
          if(head == null){
            System.out.println("Linked list is empty");
            return -1;
        }
        if(head.next == null){
            int val = head.data;
            head = tail = null;
            return val;
        }
        int val = tail.data;
        tail =tail.prev;
        tail.next = null;
        return val;
    }

    public static void reverse(){
        Node curr = head;
        Node prev = null;
        Node next ;
        while(curr != null){
            next = curr.next;
            curr.next =prev;
            curr.prev =next;
            prev =curr;
            curr =next;
        }
        head = prev;
    }
    public static void main(String args[]){
        addFirst(4);
        addFirst(2);
        print(head);
        reverse();
        print(head);

    }
}