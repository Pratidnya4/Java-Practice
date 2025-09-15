package CF;

public class CyclicLL {

    CyclicLL(){
    }

    public static class ListNode{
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
    public boolean hasCycle(ListNode head){
        ListNode fast = head;
        ListNode slow = head;

        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast==slow){
                return true;
            }
        }
        return false;
    }
    public static int cycleLength(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast==slow){
                ListNode temp = slow;
                int length = 0;
                do{
                    temp = temp.next;
                    length++;
                }while(temp!=slow);
                return length;
            }
        }
        return 0;
    }
    public static ListNode detectCycle(ListNode head){
        int length = 0;
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast==slow){
                length = cycleLength(slow);
                break;
            }
        }
        if(length==0){
            return null;
        }
        ListNode f = head;
        ListNode s = head;
        while(length>0){
            s = s.next;
            length--;
        }
        while (f!=s) {
            f=f.next;
            s=s.next;
        }
        return s;
    }
    public static boolean isHappy(int number){
        int fast = number;
        int slow = number;
        do{
            fast = findSquare(findSquare(fast));
            slow = findSquare(slow);
        }while(fast!=slow);

        if(slow == 1){
            return true;
        }
        return false;
    }
    private static int findSquare(int number){
        int ans = 0;
        while(number>0){
            int rem = number%10;
            ans += rem*rem;
            number/=10;
        }
        return ans;
    }
    public static void main(String[] args) {
        ListNode list = new ListNode(1);
        list.next = new ListNode(2);
        list.next.next = new ListNode(3);
        list.next.next.next = new ListNode(4);
        list.next.next.next.next = new ListNode(5);
        list.next.next.next.next.next = new ListNode(6);
        list.next.next.next.next.next.next = new ListNode(7);
        list.next.next.next.next.next.next.next = new ListNode(8);
        list.next.next.next.next.next.next.next.next =  list.next.next.next;

        CyclicLL cycle = new CyclicLL();
        boolean ans = cycle.hasCycle(list);
        System.out.println(ans);

        System.out.println(cycle.cycleLength(list));

        ListNode node = cycle.detectCycle(list);
        System.out.println(node.value);

        System.out.println(isHappy(19));
        System.out.println(isHappy(12));
    }
}
