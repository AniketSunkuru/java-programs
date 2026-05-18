public class EvenOddLL{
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

    public static void displayLinkedList(Node head){//O(n)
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

    public static Node evenOddLL(Node head){
        Node evenHead =null;
        Node evenTail= null;
        Node oddHead = null;
        Node oddTail = null;
        Node temp = head;
        while(temp != null){
            Node nextNode = temp.next;  // Save next before breaking
            temp.next = null;  // Break the chain
            
            if(temp.data % 2 == 0){
                if(evenHead == null){
                    evenHead = temp;
                    evenTail = temp;
                }else{
                    evenTail.next = temp;
                    evenTail = temp;
                }
            }else{
                if(oddHead == null){
                    oddHead = temp;
                    oddTail = temp;
                }else{
                oddTail.next = temp;
                oddTail = temp;
                }
            }
            temp = nextNode;  
        }
        if(evenTail != null){
            evenTail.next = oddHead;
        }
        return evenHead == null? oddHead : evenHead;
    }
    public static void main(String args[]){
        EvenOddLL ll =new EvenOddLL();
        ll.addAtFirst(8);
        ll.addAtFirst(7);
        ll.addAtFirst(6);
        ll.addAtFirst(5);
        displayLinkedList(head);
        Node newHead = ll.evenOddLL(head);
        displayLinkedList(newHead);
    }
}