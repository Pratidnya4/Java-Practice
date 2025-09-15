public class SearchInMountainArray {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,4,2,1,0};
        int target = 1;
        System.out.println(searchInMountainArray(arr, target));
    }
    public static int searchInMountainArray(int[] arr, int target){
        int peak = peakElement(arr);
        int firstTry = orderAgnostic(arr, target, 0 , peak);
        if(firstTry != -1){
            return firstTry;
        }
        return orderAgnostic(arr, target, peak+1, arr.length-1);
    }
    public static int peakElement(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(arr[mid] > arr[mid+1]){
                end = mid;
            }
            else{
                start = mid+1;
            }
        }
        return start;
    }
    public static int orderAgnostic(int[] arr, int target, int start, int end){
        boolean isAsc = arr[start]<arr[end];
         while(start < end){
            int mid = start  + (end-start)/2;
            if(arr[mid] == target){
                return mid;
            }
            if(isAsc){
                if(arr[mid]>target){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            else{
                if(arr[mid]<target){
                    end=mid+1;
                }
                else{
                    start = mid+1;
                }
            }
         }
         return -1;
    }
}
