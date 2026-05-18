public class swappingLL{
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

    public static void displayLinkedList(){//O(n)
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

    public void addAtFirst(int data){//O(1)
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public static void swapping(Node head,int A ,int B){

        Node curr = head;
        Node prev1 = null;
        int pos1 = 0;
        while(pos1 < A-1){
            prev1 = curr;
            curr = curr.next;
            pos1++;
        }
        Node node1 = curr;
        //find B-th node
        Node temp = head;
        Node prev2 = null;
        int pos2 =0;
        while(pos2 < B-1){
            prev2 = temp;
            temp = temp.next;
            pos2++;
        }
        Node node2 = temp;

        //swap
       if(prev1 != null) prev1.next =node2;
       else head = node2;

       if(prev2 != null) prev2.next =node1;
       else head = node1;

        Node tempNext = node1.next;
        node1.next = node2.next;
        node2.next = tempNext;
        // System.out.println(node1.next.data);
        // System.out.println(node2.next.data);

    }

    public static void main(String args[]){
        swappingLL ll = new swappingLL();
        ll.addAtFirst(8);
        ll.addAtFirst(7);
        ll.addAtFirst(6);
        ll.addAtFirst(5);
        displayLinkedList();
        swapping(head,2,4);
        displayLinkedList();

    }

}