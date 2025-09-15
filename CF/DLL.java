package CF;

public class DLL {
    Node head;
    Node tail;
    int size;
    public DLL(){
        this.size = 0;
    }

    private class Node{
        int value;
        Node next;
        Node prev;

        Node(int value){
            this.value = value;
        }
        Node(int value, Node next, Node prev){
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head != null){
            head.prev = node;
        }
        head = node;
    }
    public void insertLast(int val){
        Node node = new Node(val);
        Node last = head;
        node.next = null;
        if(head == null){
            node.next = null;
            head = node;
            return;
        }
        while(last.next != null){
            last = last.next;
        }
        last.next = node;
        node.prev = last;
    }
    public Node find(int val){
        Node node = head;
        while(node != null){
            if(node.value == val){
                return node;
            }
            node = node.next;
        }
        return null;
    }
    public void insert(int index, int val){
        if(index == 0){
            insertFirst(val);
            return;
        }
    
        Node p = get(index-1);
        
        Node node = new Node(val);
        node.next = p.next;
        p.next=node;
        node.prev = p;
        if(node.next != null){
            node.next.prev = node;
        }
    }
    public Node get(int index){
        Node node = head;
        for(int i = 0; i<index; i++){
            node = node.next;
        }
        return node;
    }
    public void display(){
        Node node = head;
        Node last = null;
        while(node != null){
            System.out.print(node.value + "->");
            last = node;
            node = node.next;
        }
        System.out.println("End");
        System.out.println("Reverse Print");
        while(last!=null){
            System.out.print(last.value + "<-");
            last = last.prev;
        }
        System.out.println("Start");
    }

    public static void main(String[] args) {
        DLL list = new DLL();
        list.insertFirst(3);
        list.insertFirst(4);
        list.display();
        list.insertLast(1);
        list.insertLast(2);
        list.display();
        list.insert(4, 5);
        list.display();
    }
}
