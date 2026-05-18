public class PalindromeLL{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;

    //slow-Fast-approach
    public static Node findMidNode(Node head){
       Node slow = head;
       Node fast = head;
        //for even ll when fast == null the mid is slow and for odd when fast.next == null
       while(fast != null && fast.next !=null){
            slow = slow.next;//+1
            fast = fast.next.next;//+2
       }
       return slow;
    } 

    public static Boolean isPalindrome(){
        if(head == null || head.next == null){
            return  true;
        }
        //step 1- find mid
        Node mid = findMidNode(head);

        //step 2- Reverse 2 nd half
        Node curr = mid;
        Node prev = null;
        Node next ;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        //left and right are the head of the 2 half
        Node left = head;   //1,2 | 2,1 ,right is 1
        Node right = prev;//right is the head of 2nd half(prev is the last node as curr is null)

        //step 3-check if both half are equal
        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
    public static void main(String args[]){
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(2);
        head.next.next.next = new Node(1);
        System.out.println(isPalindrome());
    }
}