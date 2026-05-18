//ques:Delete N Nodes After M Nodes of a Linked List
public class Practice2{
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

    //O(n)
    public static void delNAfterM(Node head,int N ,int M){
        Node curr = head;
        while(curr != null){
            int countM = 0;
            while(countM < M-1 ){
                curr = curr.next;
                countM++;
            }
            if(curr == null) break;
            Node temp = curr.next;
            int countN = 0;
            while(countN < N){
                temp =temp.next;
                countN++;
            }
            curr.next = temp;
            curr =temp;
        }
    }

    public static void main(String args[]){
        Practice2 ll = new Practice2();
        ll.addAtFirst(8);
        ll.addAtFirst(7);
        ll.addAtFirst(6);
        ll.addAtFirst(5);
        ll.addAtFirst(4);
        ll.addAtFirst(3);
        ll.addAtFirst(2);
        ll.addAtFirst(1);
        displayLinkedList();
        delNAfterM(head,2,2);
        displayLinkedList();
    }
}