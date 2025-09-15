package Recursion;

public class SodukuSolver {
    public static void main(String[] args) {
        int[][] board = new int[][]{
            {3, 0, 6, 5, 0, 8, 4, 0, 0},
            {5, 2, 0, 0, 0, 0, 0, 0, 0},
            {0, 8, 7, 0, 0, 0, 0, 3, 1},
            {0, 0, 3, 0, 1, 0, 0, 8, 0},
            {9, 0, 0, 8, 6, 3, 0, 0, 5},
            {0, 5, 0, 0, 9, 0, 6, 0, 0},
            {1, 3, 0, 0, 0, 0, 2, 5, 0},
            {0, 0, 0, 0, 0, 0, 0, 7, 4},
            {0, 0, 5, 2, 0, 6, 3, 0, 0}
    };
       if(sodukuSolver(board)){
        display(board);
       }        
       else{
        System.out.println("Cannot find");
       }
    }
    public static boolean sodukuSolver(int[][] boards){
        int n = boards.length;
        int row = -1;
        int col = -1;
        boolean emptyLeft = true;
        for(int i =0; i<n; i++){
            for(int j =0; j<n ; j++){
               if(boards[i][j]==0){
                row = i;
                col = j;
                emptyLeft = false;
                break;
               }
            }
            if(emptyLeft == false){
                break;
            }
        }
        if(emptyLeft == true){
            return true;
        }
        for(int number=0; number<=9; number++){
            if(isSafe(boards, row, col, number)){
                boards[row][col] = number;
                if(sodukuSolver(boards)){
                    //display(boards);
                    return true;
                }
                else{
                    boards[row][col] = 0;
                }
            }
        }
        return false;
    }
    private static boolean isSafe(int[][] boards, int row, int col, int number){
        for(int i =0; i<boards.length; i++){
              if(boards[row][i] == number){
                return false;
              }
        }
        for(int[] nums : boards){
            if(nums[col] == number){
                return false;
            }
        }
        int sqrt = (int)(Math.sqrt(boards.length));
        int rowStart = row - row % sqrt;
        int colStart = col - col % sqrt;
        for(int r = rowStart; r<rowStart+sqrt; r++){
            for(int c= colStart; c<colStart+sqrt; c++){
                if(boards[r][c]==number){
                    return false;
                }
            }
        }
        return true;
    }
    private static void display(int[][] boards){
        for(int[] row : boards){
            for(int nums : row){
                System.out.print(nums+" ");
            }
            System.out.println();
        }
    }
}
