package CF;

import java.util.LinkedList;

public class MergeLL {
    Node head;
    MergeLL(){
        this.head = null;
    }
    public class Node {
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }
        public Node(int value, Node next){
            this.value = value;
            this.next = next;
        } 
    }
    public static MergeLL merge(MergeLL first, MergeLL second){
        Node f = first.head;
        Node s = second.head;

        MergeLL ans = new MergeLL();

        while(f!=null && s!=null){
            if(f.value < s.value){
                ans.insertLast(f.value);
                f = f.next;
            }
            else{
                ans.insertLast(s.value);
                s = s.next;
            }
        }
        while(f!=null){
            ans.insertLast(f.value);
            f = f.next;
        }
        while(s!=null){
            ans.insertLast(s.value);
            s = s.next;
        }
        return ans;
    }

    public void insertLast(int val){
        Node node = new Node(val);
        if(head==null){
            head=node;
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
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("End");
    }
    public static void main(String[] args) {
        MergeLL list1 = new MergeLL();
        list1.insertLast(1);
        list1.insertLast(2);
        list1.insertLast(5);
        list1.display();

        MergeLL list2 = new MergeLL();
        list2.insertLast(1);
        list2.insertLast(2);
        list2.insertLast(9);
        list2.insertLast(11);
        list2.display();

        MergeLL ans = merge(list1, list2);
        ans.display();
    }
}
