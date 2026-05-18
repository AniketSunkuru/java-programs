public class Interaction_of_LL{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    //TC=O(n**2)
    public static Node interactionLL(Node headA,Node headB){
        Node tempA = headA;
        while(tempA != null){
            Node tempB = headB;
            while(tempB !=  null){
                if(tempA == tempB){
                    return tempA;
                }
                tempB = tempB.next;
            }
            tempA = tempA.next;
        }
        return null;
    }


    public static int findLength(Node head){
        Node temp = head;
        int size =0;
        while(temp != null){
            size ++;
            temp = temp.next;
        }
        return size;
    }
    //O(n+m) n and m are the len of ll
    public static Node interactionLinkedList(Node headA,Node headB){
        int lenA = findLength(headA);
        int lenB = findLength(headB);

        //if lenA = 5 and LenB = 3 we have to start comparing from 3rd pos we have to leave first(5-3)2 pos
        while(lenA > lenB){
            lenA--;
            headA = headA.next;
        }
        while(lenB > lenA){
            lenB--;
            headB = headB.next;
        }

        //now both the head are at same pos
        while(headA != headB){
            headA =headA.next;
            headB =headB.next;
        }
        return headA;//when both are equal return the intersection point
    }

    public static void main(String args[]){
        Node common = new Node(6);
        common.next = new Node(7);

        Node headA = new Node(1);
        headA.next = new Node(2);
        headA.next.next  = new Node(3);
        headA.next.next.next  = common;

        Node headB = new Node(4);
        headB.next = new Node(5);
        headB.next.next = common;

        // Node interaction = interactionLL(headA,headB);
        Node interaction = interactionLinkedList(headA,headB);
        if( interaction != null){
            System.out.print("INtreaction at :" + interaction.data);
        }else{
            System.out.println("There is no interaction");
        }
    }
    
}