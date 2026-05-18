public class MergeSort{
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

    public static Node findMid(Node head){
        Node slow = head;
        Node fast = head.next;//as we want the mid node to be in the first half;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static Node merge(Node head1 ,Node head2){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(head1 != null && head2 != null){
            if(head1.data >= head2.data){
                temp.next = head2;
                head2 =head2.next;
            }else{
                temp.next = head1;
                head1 =head1.next;
            }
            temp =temp.next;
        }

        while(head1 != null){
            temp.next = head1;
            head1 = head1.next;
            temp =temp.next;
        }

        while(head1 != null){
            temp.next = head1;
            head1 = head1.next;
            temp =temp.next;
        }

        return mergedLL.next; // as first node is -1;
    }

    public static Node mergeSort(Node head){
        if(head == null || head.next == null){
            return head;
        }

        //step 1 find mid
        Node mid = findMid(head);//mid id first half last node

        // step:2 apply mergeSort on left and right half
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        //step:3 merge
        return merge(newLeft,newRight);
    }
    public static void main(String args[]){
        MergeSort ll = new MergeSort();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        print(head);
        Node newHead = mergeSort(head);
        print(newHead);
    }
}