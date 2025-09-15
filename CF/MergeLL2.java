package CF;

public class MergeLL2 {

    public ListNode merge(ListNode list1, ListNode list2) {
        ListNode dummyHead = new ListNode();
        ListNode current = dummyHead;

        while (list1 != null && list2 != null) {
            if (list1.value < list2.value) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        current.next = (list1 != null) ? list1 : list2;
        return dummyHead.next;
    }

    public static void main(String[] args) {
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(7);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(2);
        list2.next.next = new ListNode(4);
        list2.next.next.next = new ListNode(9);

        MergeLL2 merger = new MergeLL2();
        ListNode ans = merger.merge(list1, list2);
        display(ans);
    }

    public static void display(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("End");
    }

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
}
