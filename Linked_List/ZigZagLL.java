public class ZigZagLL{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;

    public static void addFirst(int data){
        Node temp = new Node(data) ;
        temp.next = head;
        head = temp;
    }

    public static void print(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data +" ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static Node findMidNode(Node head){
       Node slow = head;
       Node fast = head.next;//as we want the mid to be in the first half
        //for even ll when fast == null the mid is slow and for odd when fast.next == null
       while(fast != null && fast.next !=null){
            slow = slow.next;//+1
            fast = fast.next.next;//+2
       }
       return slow;
    }
    public static void zigzag(Node head){
        Node mid = findMidNode(head);
        Node curr = mid;
        Node prev = null;
        Node next;
        while( curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        //step :3
        Node leftHead = head;
        Node rightHead = prev;
        Node nextL,nextR;
        //Zig-Zag part
        while(leftHead != null && rightHead != null){
            nextL = leftHead.next;
            leftHead.next = rightHead;
            nextR = rightHead.next;
            rightHead.next = nextL;
             //update
            leftHead = nextL;
            rightHead = nextR;
        }
    }
    public static void main(String args[]){
        ZigZagLL ll = new ZigZagLL();
        ll.addFirst(6);
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        print(head);
        zigzag(head);
        print(head);

    }
}