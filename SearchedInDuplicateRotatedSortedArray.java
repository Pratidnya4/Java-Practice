public class SearchedInDuplicateRotatedSortedArray {
    public static void main(String[] args) {
        int[] arr = {2,9,2,2,2};
        int target = 9;
        System.out.println(searchedInDuplicateRotatedSortedArray(arr, target));
    }
    public static int searchedInDuplicateRotatedSortedArray(int[] arr, int target){
        int pivot = pivot(arr);
        if(pivot == -1){
            return binarySearch(arr, target, 0, arr.length-1);
        }
        if(arr[pivot] == target){
            return pivot;
        }
        if(arr[pivot] < target){
            return binarySearch(arr, target, 0, pivot-1);
        }
        return binarySearch(arr, target, pivot+1, arr.length-1);
    }
    public static int pivot(int[] arr){
        int start = 0 ;
        int end = arr.length-1;
        while(start<end){
            int mid = start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                return mid;
            }
            if(arr[mid-1]>arr[mid]){
                return mid-1;
            }
            if(arr[mid]==arr[mid] && arr[mid]==arr[end]){
                if(arr[start]>arr[start+1]){
                    return start;
                }
                start++;
                if(arr[end]<arr[end-1]){
                    return end-1;
                }
                end--;
            }
            else if(arr[start]<arr[mid] || (arr[start]==arr[mid] && arr[mid]<arr[end])){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return -1;
    }
    public static int binarySearch(int[] arr , int target, int start, int end){
        while(start<end){
            int mid = start + (end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]>target){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return -1;
    }
}
