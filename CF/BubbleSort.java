package CF;

public class BubbleSort {
    public Node head;
    public Node tail;

    public static class Node {
   
        int value;
        Node next;
   
           public Node(int value){
               this.value = value;
           }
           public Node(int value, Node next){
               this.value = value;
               this.next = next;
           }  
           public Node(){

           }
   }

   public  void bubbleSort(int size){
     bubbleSort(size-1 , 0);
   }

   public  void bubbleSort(int row, int col){
    if(row==0){
        return;
    }
    if(col<row){
        Node first = get(col);
        Node second = get(col+1);

        if(first.value>second.value){
            if(first == head){
              head = second;
              first.next = second.next;
              second.next = first;
            }
            else if(second==tail){
                Node prev = get(col-1);
                prev.next = second;
                tail = first;
                second.next = tail;
                first.next = null;
            }
            else{
                Node prev = get(col-1);
                prev.next = second;
                first.next = second.next;
                second.next = first;
            }
        }
        bubbleSort(row, col+1);
    }
    else{
        bubbleSort(row-1, 0);
    }
   }

   public  Node get(int index){
    Node node = head;
    for(int i=0; i<index; i++){
        node = node.next;
    }
    return node;
   }

   public void display(){
    Node temp = head;
    while(temp!=null){
        System.out.print(temp.value+"->");
        temp = temp.next;
    }
    System.out.println("End");
   }

   public static void main(String[] args) {
    int size = 1;
    Node node = new Node(6);
    Node current = node;
   
    for(int i=5; i>0; i--){
      current.next = new Node(i);
      current = current.next;
      size++;
    }

    BubbleSort sort = new BubbleSort();
    sort.head = node;
    sort.tail = current;
    sort.bubbleSort(size);
    sort.display();
   


    // Node temp = node;
    // while(temp != null){
    //     System.out.print(temp.value+"->");
    //     temp = temp.next;
    // }
    // System.out.println("End");
    // System.out.println(size);
   }

  

   
}
