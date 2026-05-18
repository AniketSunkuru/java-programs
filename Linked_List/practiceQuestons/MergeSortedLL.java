public class MergeSortedLL{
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

    public static Node mergeTwoLL(Node l1,Node l2){
        Node dummy = new Node(0);
        Node temp = dummy;
        while(l1 != null && l2 != null){
            if(l1.data <= l2.data){
                temp.next = l1;
                l1 = l1.next;
            }else{
                temp.next = l2;
                l2 = l2.next;
            }
            temp =temp.next;
        }
        //connect the remaining nodes
        if(l1 != null)temp.next = l1;
        else temp.next = l2;

        return dummy.next;//as we added the first node as 0 
    }

    public static Node mergeKLists(Node lists[]){
        if(lists == null || lists.length == 0) return null;
        Node result = lists[0];
        for(int i=1;i<lists.length;i++){
            result = mergeTwoLL(result,lists[i]);
        }
        return result;
    }

    public static void main(String args[]){
        Node l1 = new Node(1);
        l1.next = new Node(3);
        l1.next.next = null;

        Node l2 = new Node(6);
        l2.next = new Node(8);
        l2.next.next = null;

        Node l3 = new Node(9);
        l3.next = new Node(10);
        l3.next.next = null;

        displayLinkedList(l1);
        displayLinkedList(l2);
        displayLinkedList(l3);
        Node lists[] = {l1,l2,l3};
        Node merged = mergeKLists(lists);
        displayLinkedList(merged);
    }
}