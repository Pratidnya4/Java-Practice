public class FloorElement {
    public static int floorElement(int arr[], int target){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            else if(target>arr[mid]){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return end;
    }
   public static void main(String[] args) {
    int arr[] = {10,12,14,15,17,19,20};
        int target = 16;
        int index = floorElement(arr, target);
        System.out.println(index);
   } 
}
