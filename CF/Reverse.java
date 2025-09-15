package CF;

public class Reverse {


    Node head;
    Node tail;

    ListNode head2;
    ListNode tail2;
    int length;

    Reverse(int size){
        this.length = size;
    }
    Reverse(){

    }
   

    //recursion method
    public void reverse(Node node){
       if(node == tail){
        head = tail;
        return;
       }
       reverse(node.next);
       tail.next = node;
       tail = node;
       tail.next = null;
    }

    //iterative method
    public void reverse(){

        //if ask to return node then add base condition
        // if(head==null){
        //     return head;
        //    }
       if(length<2){
          return;
       }

       Node prev = null;
       Node present = head;
       Node next = present.next;

       while(present != null){
        present.next = prev;
        prev = present;
        present = next;
        if(next!=null){
            next = next.next;
        }
       }
       head = prev;
    }

    // Reverse between the given range
    public ListNode reverseBetweenRange(ListNode head2, int left, int right){
        if(left == right){
            return head2;
        }
        ListNode current = head2;
        ListNode prev = null;

        for(int i=0; current!=null && i<left-1; i++){
            prev = current;
            current = current.next;
        }

        ListNode last = prev;
        ListNode newNode = current;

        ListNode next = current.next;
        for(int i =0; current!=null && i<right-left+1; i++){
            current.next = prev;
            prev = current;
            current = next;
            if(next!=null){
                next = next.next;
            }
        }
        if(last!=null){
          last.next = prev;
        }
        else{
            head2 = prev;
        }
        newNode.next = current;
        return head2;
    }

    public void reorder(ListNode head){
        if(head == null || head.next == null){
            return;
        }
        ListNode mid = getMid(head);
        ListNode hs = reverse(mid);
        ListNode hf = head;

        while(hf != null && hs != null){
            ListNode temp = hf.next;
            hf.next = hs;
            hf = temp;

            temp = hs.next;
            hs.next = hf;
            hs = temp;
        }
        if(hf!=null){
            hf.next = null;
        }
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
            temp = temp.next;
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

    public ListNode rotateList(ListNode head, int k){
       if(k<=0 || head==null || head.next==null){
        return head;
       }

       ListNode last = head;
       int length =1;

       while(last.next != null){
        last = last.next;
        length++;
       }

       last.next = head;
       int rotation = k%length;
       int skip = length - rotation;

       ListNode newLast = head;
       for(int i=0; i<skip-1; i++){
           newLast = newLast.next;
       }
       head = newLast.next;
       newLast.next = null;

       return head;
    }
   
    public int getLength(ListNode head){
        ListNode temp = head;
        int length=0;
        while(temp!=null){
            length++;
            temp = temp.next;
        }
        return length;
    }
   
    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value+"->");
            temp = temp.next;
        }
        System.out.println("End");
    }
    public void display2(ListNode head){
        ListNode temp = head2;
        while(temp != null){
            System.out.print(temp.value+"->");
            temp = temp.next;
        }
        System.out.println("End");
    }
    public static void main(String[] args) {
        Node node = new Node(6);
        int size = 1;
        Node current = node;
        for(int i=5; i>0; i--){
            current.next = new Node(i);
            size++;
            current = current.next;
        }

        ListNode node1 = new ListNode(7);
        int size1 = 1;
        ListNode current1 = node1;
        for(int i=6; i>0; i--){
            current1.next = new ListNode(i);
            size++;
            current1 = current1.next;
        }

        Reverse list = new Reverse();
        list.head = node;
        list.tail = current;
        list.length = size;

       // list.display();
        // list.reverse(node);
       // list.reverse();
         //list.display();

         Reverse list2 = new Reverse();
         list2.head2 = node1;
         list2.tail2 = current1;
         list2.display2(node1);
         //list2.reverseBetweenRange(node1, 2, 5);
         //list2.reorder(node1);
        ListNode rotated = list2.rotateList2(node1, 3);
         list2.display2(rotated);

    }

    public static  class Node {
   
        int value;
        Node next;
   
           public Node(int value){
               this.value = value;
           }
           public Node(int value, Node next){
               this.value = value;
               this.next = next;
           } 
       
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
