public class Cyclic_LL{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;

    public static Boolean isCyclic(){
        Node slow = head;
        Node fast = head;

        //when the size of LL is even ,if the fast equal to null then the mid is slow
        while(fast != null && fast.next != null){
            slow = slow.next;//+1
            fast = fast.next.next;//+2

            if(fast == slow){
                return true;
            }
        }
        return false;
    }

    public static void removeCycle(){
        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                cycle = true;
                break;//as we want the fast value to continue
            }
        }

        if(cycle == false){
            return ;
        }

        slow = head;//we will make slow equal to head and the fast will continue from above
        Node prev = null;
        while(slow != fast){
            prev = fast;
            slow =slow.next;
            fast = fast.next;
        }
        prev.next = null;
    }
    public static void main(String args[]){
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(2);
        head.next.next.next= new Node(1);
        head.next.next.next.next=  head.next.next;
        removeCycle();
        System.out.println(isCyclic());
    }
}