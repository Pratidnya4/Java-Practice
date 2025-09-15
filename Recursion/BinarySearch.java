package Recursion;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,11,13,14};
        int target =11;
        System.out.println(binarySearch(arr, target, 0, arr.length-1));
    }
    public static int binarySearch(int[] arr, int target, int s, int e){
        if(s>e){
            return -1;
        }
        int mid = s+(e-s)/2;
        if(arr[mid] == target){
            return mid;
        }
        if(arr[mid]>target){
            return binarySearch(arr, target, s, mid-1);
        }
        return binarySearch(arr, target, mid+1, e);
        
    }
}
