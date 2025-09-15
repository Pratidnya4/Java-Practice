public class InfiniteArray {
   public static void main(String[] args) {
    int[] arr = {1,2,3,4,5,6,7,8,9,12,14,17,19,34,45,67};
    int target = 12;
    System.out.println(ans(arr, target));
   } 
   public static int ans(int[] arr, int target){
    int start = 0;
    int end = 1;
    while(target > arr[end]){
      int temp = end+1;
      end = end + (end-start+1) * 2;
      start = temp;
    }
    return binarySearch(arr, target,start,end);
   }
   public static int binarySearch(int[] arr, int target, int start, int end){
        boolean isAsc = arr[end]>arr[start];
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid] == target){
                return mid;
            }
            if(isAsc){
                if(arr[mid] > target){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            else{
                if(arr[mid] < target){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
        }
        return -1;
   }
}
