package CF;

import java.util.Arrays;

public class GenArraylist<T> {
    private Object[] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    public GenArraylist(){
        this.data = new Object[DEFAULT_SIZE];
    }

    public void add(T num){
        if(isFull()){
            resize();
        }
        data[size++] = num;
    }
    public boolean isFull(){
        return size == data.length;
    }
    public void resize(){
        Object temp[] = new Object[data.length*2];
        for(int i =0; i< data.length; i++){
            temp[i] = data[i];
        }
        data = temp;
    }
    public T remove(){
        T removed = (T)(data[--size]);
        data[size] = 0;
        return removed;
    }

    public T get(int index){
        return (T)(data[index]);
    }
    public void set(T value, int index){
        data[index] = value;
    }

    @Override
    public String toString() {
        return "GenArraylist [data=" + Arrays.toString(data) + ", size=" + size + "]";
    }

   public static void main(String[] args) {
    GenArraylist<Integer> list = new GenArraylist<>();
     
    for(int i=0; i<14; i++){
        list.add(i);
    }
    System.out.println(list);
   }
    

}
