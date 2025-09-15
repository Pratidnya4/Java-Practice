package CF;

public class SortList {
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

    public static ListNode mergeSort(ListNode head){
        if(head==null || head.next==null){
            return head;
        }
        ListNode mid = getMid(head);
        ListNode left = mergeSort(head);
        ListNode right = mergeSort(mid);

        return merge(left,right);
    }

    public static ListNode getMid(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        ListNode temp = null;
        while(fast!=null && fast.next!=null){
            temp = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        if(temp != null){
            temp.next = null;
        }
        return slow;
    }

    public static ListNode merge(ListNode left, ListNode right){
        ListNode dummyHead = new ListNode();
        ListNode current = dummyHead;
        while(left!=null && right!=null){
            if(left.value < right.value){
                current.next = left;
                left = left.next;
            }
            else{
                current.next = right;
                right = right.next;
            }
            current = current.next;
        }
        current.next = (left!=null) ? left : right;
        return dummyHead.next;
    }

    public static void display(ListNode head){
        ListNode temp = head;
        while(temp != null){
            System.out.print(temp.value+"->");
            temp = temp.next;
        }
        System.out.println("End");
    }
    public static void main(String[] args) {
        ListNode list = new ListNode(6);
        list.next = new ListNode(4);
        list.next.next = new ListNode(5);
        list.next.next.next = new ListNode(2);
        list.next.next.next.next = new ListNode(1);
        list.next.next.next.next.next = new ListNode(3);

        list = mergeSort(list);
        display(list);
    }
}
