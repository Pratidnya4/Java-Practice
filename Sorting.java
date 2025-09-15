import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        int[] arr = {5,3,4,2,1};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void bubbleSort(int[] arr){
        boolean swapped = false;
        for(int i=0; i<arr.length-1; i++){
            for(int j=1; j<arr.length-i; j++){
                if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
       
    } 
    public static void selectionSort(int[] arr){
        for(int i=0; i<arr.length; i++){
            int last = arr.length-i-1;
            int getMax = findMax(arr, 0, last);
            swap(arr, last, getMax);
        }
    }
    public static int findMax(int[] arr, int start, int end){
        int max = start;
        for(int i=start; i<=end ;i++){
           if(arr[max] < arr[i]){
            max = i;
           }
        }
        return max;
    }
    public static void swap(int[] arr , int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    public static void insertionSort(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            for(int j=i+1; j>0; j--){
                if(arr[j] < arr[j-1]){
                    swap(arr, j, j-1);
                }
                else{
                    break;
                }
            }
        }
    }
    
}
