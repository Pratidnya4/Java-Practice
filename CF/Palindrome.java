package CF;

public class Palindrome {
    public boolean isPalindrome(ListNode head){
        ListNode mid = getMid(head);
        ListNode headSecond = reverse(mid);
        ListNode reverseHead = headSecond;

        while(head!=null && headSecond!=null){
            if(head.value != headSecond.value){
                break;
            }
            head = head.next;
            headSecond = headSecond.next;
        }
        return head==null || headSecond==null;
    }
    public ListNode getMid(ListNode head){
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
   public ListNode reverse(ListNode head){
      if(head == null){
        return head;
      }
      ListNode prev = null;
      ListNode present = head;
      ListNode next = present.next;

      while(present!=null){
        present.next = prev;
        prev = present;
        present = next;
        if(next!=null){
            next = next.next;
        }
      }
      return prev;
   }
   
   public static void main(String[] args) {
    ListNode node = new ListNode(1);
    node.next = new ListNode(2);
    node.next.next = new ListNode(3);
    node.next.next.next = new ListNode(2);
    node.next.next.next.next = new ListNode(1);
    //node.next.next.next.next.next = new ListNode(1);
    
    Palindrome list = new Palindrome();
    boolean ans = list.isPalindrome(node);
    System.out.println(ans);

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
