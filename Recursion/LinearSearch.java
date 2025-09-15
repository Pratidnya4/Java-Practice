package Recursion;

import java.util.ArrayList;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,33,22,11,2,12,14,17};
        int target = 2;
        // System.out.println(linearSearch2(arr, 0, target));
        // System.out.println(indexFromLast(arr, arr.length-1, target));

        ArrayList<Integer> ans = findAllIndex(arr, 0, target, new ArrayList<>());
        System.out.println(ans);

        System.out.println(findAllIndex2(arr, target, target));
     
    }
    public static boolean linearSearch(int[] arr, int index, int target){
        if(index == arr.length-1){
            return false;
        }
        return arr[index] == target || linearSearch(arr, index+1, target);
    }

    public static int linearSearch2(int[] arr, int index, int target){
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }
        else{
            return linearSearch2(arr,index+1, target );
        }
    }
    public static int indexFromLast(int[] arr, int index, int target){
        if(index == -1){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }
        else{
            return indexFromLast(arr, index-1, target);
        }
    }
    
    public static ArrayList<Integer> findAllIndex(int[] arr, int index, int target, ArrayList<Integer> list){
        if(index == arr.length){
            return list;
        }
        if(arr[index] == target){
            list.add(index);
        }
        return findAllIndex(arr, index+1, target, list);
    }
   
    
    // It does'nt craete list number of time function call
    public static ArrayList<Integer> findAllIndex2(int[] arr, int index, int target){
        ArrayList<Integer> list = new ArrayList<>();
        if(index == arr.length){
            return new ArrayList<>();
        }
        ArrayList<Integer> ansOfBelowCall = findAllIndex2(arr, index+1, target);
        if(arr[index] == target){
            list.add(0,index);
        }
      
        list.addAll(ansOfBelowCall);
        return list;
    }
}
