package CF;

public class MiddleLL {
    public static class ListNode {
        int value; 
        ListNode next;
    
        ListNode(int value, ListNode next){
            this.value = value;
            this.next = next;
        }
        ListNode(int value){
            this.value = value;
        }
        ListNode(){
        }
    }

    public static ListNode middle(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        ListNode list = new ListNode(1);
        list.next = new ListNode(2);
        list.next.next = new ListNode(3);
        list.next.next.next = new ListNode(4);
        list.next.next.next.next = new ListNode(5);

        MiddleLL middle = new MiddleLL();
        ListNode mid = middle.middle(list);
        System.out.println(mid.value);
    }
}
