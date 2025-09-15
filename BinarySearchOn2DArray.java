import java.util.Arrays;

public class BinarySearchOn2DArray {
    public static void main(String[] args) {
        int matrix[][] = {
            {1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}
            // {10,20,30,40},
            // {15,25,35,45},
            // {28,29,37,39},
            // {33,34,38,50}
        };
        int target = 5;
        System.out.println(Arrays.toString(binarySearchOn2DArray(matrix, target)));
    }
    public static int[] binarySearchOn2DArray(int[][] matrix, int target){
        int row = 0;
        int col = matrix.length-1;
        while(row<matrix.length && col>=0){
            if(matrix[row][col]==target){
                return new int[] {row, col};
            }
            else if(matrix[row][col]>target){
                col--;
            }
            else{
                row++;
            }
        }
        return new int[] {-1,-1};
    }
}
