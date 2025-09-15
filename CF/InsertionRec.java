package CF;

public class InsertionRec {
    Node head;
    Node tail;
    int size;

    InsertionRec(){
        this.head=null;
        this.tail=null;
    }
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

    public void insertRec(int val , int index){
        head = insertRec(val, index,head);
    }

    public Node insertRec(int val, int index, Node node){
        if(index==0){
            Node temp = new Node(val);
            size++;
            return temp;
        }
        node.next = insertRec(val, index-1, node.next);
        return node;
    }
    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("END");
    }
    public static void main(String[] args) {
        InsertionRec list = new InsertionRec();
        list.insertRec(1, 0);
        list.insertRec(2, 1);
        list.display();
    }
}
