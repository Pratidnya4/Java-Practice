package Recursion;

import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        bubbleSort(arr, arr.length-1, 0);
        System.out.println(Arrays.toString(arr));
        insertionSort(arr, arr.length-1, 0, 0);
        System.out.println(Arrays.toString(arr));
    }
    public static void bubbleSort(int[] arr, int r, int c){
        if(r==0){
            return;
        }
        if(c<r){
            if(arr[c]>arr[c+1]){
                int temp = arr[c];
                arr[c] = arr[c+1];
                arr[c+1] = temp;
            }
             bubbleSort(arr, r, c+1);
        }
         bubbleSort(arr, r-1, 0);
    }

    public static void insertionSort(int[] arr, int r, int c, int max){
        if(r==0){
          return;
        }
        if(c<r){
            if(arr[c]>arr[max]){
              insertionSort(arr, r, c+1, c);
            }
            else{
                insertionSort(arr, r, c+1, max);
            }
        }
        else{
            int temp = arr[max];
            arr[max] = arr[r-1];
            arr[r-1] = temp;
            insertionSort(arr, r-1, 0, 0);
        }
    }
}
