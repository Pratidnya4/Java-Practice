import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1,6};
        arr = mergeSort(arr);
        System.out.println(Arrays.toString(arr));

        arr = mergeInPlace(arr, 0, arr.length);
        System.out.println(Arrays.toString(arr));

    }

    public static int[] mergeSort(int[] arr){
        if(arr.length == 1){
            return arr;
        }
        int mid = arr.length/2;
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr,mid,arr.length));
        return merge(left,right);
    }
    public static int[] merge(int[] first, int[] last){
        int[] mix = new int[first.length+last.length];
        int i=0; 
        int j=0;
        int k=0;
        while(i<first.length && j<last.length){
            if(first[i] > last[j]){
                mix[k] = last[j];
                j++;
            }
            else{
                mix[k] = first[i];
                i++;
            }
            k++;
        }
        while(i<first.length){
            mix[k] = first[i];
            i++;
            k++;
        }
        while(j<last.length){
            mix[k] = last[j];
            j++;
            k++;
        }
        return mix;
    }

    public static int[] mergeInPlace(int[] arr, int s, int e){
        if(e-s == 1){
            return arr;
        }

        int mid = s+(e-s)/2;
        mergeInPlace(arr, s, mid);
        mergeInPlace(arr, mid, e);
         
       return merge2(arr, s, mid, e);
    }
    public static int[] merge2(int[] arr, int s, int m, int e){
        int[] mix = new int[e-s];
        int i = s;
        int j = m;
        int k = 0;
        while(i<m && j<e){
            if(arr[i]<arr[j]){
                mix[k] = arr[i];
                i++;
            }
            else{
                mix[k] = arr[j];
                j++;
            }
            k++;
        }
        while(i<m){
            mix[k] = arr[i];
            i++;
            k++;
        }
        while(j<e){
            mix[k] = arr[j];
            j++;
            k++;
        }
        for(int l =0 ; l<mix.length; l++){
            arr[s+l] = mix[l];
        }
        return arr;
    }
}
