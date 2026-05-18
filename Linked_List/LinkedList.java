
public class LinkedList{
    public static class Node{
        int data;
        Node next;

        //constructer
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void displayLinkedList(){//O(n)
        if(head == null){
            System.out.println("The Linked list is Empty");
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //addition
    public void addAtFirst(int data){//O(1)
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public void addAtLast(int data){//O(1)
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    public void addAtMiddle(int data,int index){
        Node newNode = new Node(data);
        if(index == 0){
            addAtFirst(data);
            return;
        }
        size++;
        Node temp = head;
        int i=0;
        while(i < index-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
    //Deletion
    public int removeFirst(){
        if(head == null){
            System.out.println("The LinkedList is Empty");
        }
        if(size == 1){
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
    public int removeLast(){
        if(head == null){
            System.out.println("The LinkedList is Empty");
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        Node prev = head;
        for(int i=0;i<size-2;i++){
            prev = prev.next;
        }
        int val = prev.next.data;//tail.data
        prev.next = null;
        size--;
        return val;
    }

    public static int iterativeSearch(int key){//O(n)
        int i=0;
        Node temp = head;
        while(temp != null){
            if(temp.data == key){
                return 1;
            }else{
                i++;
                temp = temp.next;
            }
        }
        return -1;
    }

    public static int recursiveSearch(Node head,int key){
        //base case
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int index = recursiveSearch(head.next,key);
        if(index == -1){
            return -1;
        }
        return index+1;
    }

    public static void reverse(){
        Node prev = null;
        Node curr = head;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;//main part for reversing
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public static void removeFromEnd(int n){
        int SIZE = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            SIZE++;
        }
        if(n == SIZE){//as we are deleting from end last pos is first position
            head = head.next;
            return;
        }
        int i=1;//i is the position
        Node prev = head;
        //we will point prev node to SIZE-n pos 
        while(i < SIZE-n){//nth pos from end is same as (SIZE-n-1) from start
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }
    public static void main(String args[]){
        LinkedList ll = new LinkedList();
        ll.addAtFirst(3);
        ll.addAtFirst(5);
        ll.addAtLast(2);
        ll.addAtLast(1);
        ll.addAtMiddle(57,2);
        // ll.displayLinkedList();
        // // System.out.println(ll.size);
        // ll.removeFirst();
        // ll.removeLast();
        ll.displayLinkedList();
        // System.out.println(iterativeSearch(50));
        // System.out.println(recursiveSearch(head,57));
        // reverse();
        removeFromEnd(3);
        ll.displayLinkedList();


    }
}