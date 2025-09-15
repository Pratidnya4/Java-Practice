package CF;

public class RemoveDuplicate {
    Node head;
    int size;
     
    public class Node{
        int value;
        Node next;

        Node(int value){
            this.value = value;
        }
        Node(int value, Node next){
            this.value = value;
            this.next = next;
        }
    }

    public void insertLast(int val){
        Node node = new Node(val);
        if(head == null){
            head = node;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = node;
        node.next = null;

    }

    public void display(){
        Node node = head;
        while(node != null){
            System.out.print(node.value+ "->");
            node = node.next;
        }
        System.out.println("End");
    }
    public void duplicate(){
        Node node = head;
        while(node.next != null){
            if(node.value == node.next.value){
                node.next = node.next.next;
                size--;
            }
           else{
            node = node.next;
           }
        }
    }

   // If it asking to return a Node
    // public ListNode deleteDuplicates(ListNode head) {
    //      ListNode node = head;
        
    //     if(node==null){
    //         return node; 
    //     }
    //     while(node.next != null){
    //         if(node.value == node.next.value){
    //             node.next = node.next.next;
    //         }
    //         else{
    //             node = node.next;
    //         }
    //     }
    //    return head;
    // }
    // public static void display(ListNode head) {
    //     ListNode temp = head;
    //     while (temp != null) {
    //         System.out.print(temp.value + " -> ");
    //         temp = temp.next;
    //     }
    //     System.out.println("END");
    // }

    public static void main(String[] args) {
        RemoveDuplicate list = new RemoveDuplicate();
        list.insertLast(1);
        list.insertLast(1);
        list.insertLast(1);
        list.insertLast(2);
        list.insertLast(2);
        list.insertLast(4);
        list.insertLast(4);
        list.display();
        list.duplicate();
        list.display();

        // ListNode head = new ListNode(1);
        // head.next = new ListNode(1);
        // head.next.next = new ListNode(2);
        // head.next.next.next = new ListNode(3);
        // head.next.next.next.next = new ListNode(3);
        // display(head);
        // list.deleteDuplicates(head);
        // display(head);
    }
}
