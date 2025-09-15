public class OrderAgnosticBs {
    public static int binarysearch(int arr[], int target){
        int start = 0;
        int end = arr.length-1;
        boolean isAsc = arr[start]<arr[end];
        while(start<=end){
            int mid = start + (end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            if(isAsc){
                if(target>arr[mid]){
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
            else{
                if(target<arr[mid]){
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9};
        int target = 7;
        int index = binarysearch(arr,target);
        System.out.println(index);
        int arr2[] = {9,8,7,6,5,4,3,2,1};
        int target2 = 7;
        int index2 = binarysearch(arr2, target2);
        System.out.println(index2);
    }
}