public class Solution{
    public static class Node{
        int data;
        Node next = null;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;

    public static Node interactionLL(Node headA,Node headB){
        Node tempA = headA;

        while(headA != null){
            Node tempB = headB;
            while(tempB != null){
                if(tempA == tempB){
                    return tempA;
                }
                tempB = tempB.next;
            }
            tempA = tempA.next;
        }
        return null;
    }

    public static void main(String args[]){
        Node common = new Node(8);
        common.next = new Node(7);

        Node headA = new Node(2);
        headA.next = new Node(3);
        headA.next.next = new Node(4);
        headA.next.next.next = common;

        Node headB = new Node(1);
        headB.next = new Node(5);
        headB.next.next = common;

        Node interactionLL = interactionLL(headA,headB);
        if(interactionLL != null){
            System.out.println(interactionLL.data);
        }
        else{
            System.out.println("Their is no inteacttion point");
        }
    }
}