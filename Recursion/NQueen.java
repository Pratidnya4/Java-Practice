package Recursion;

class NQueen{
   public static void main(String[] args) {
      int n=4;
      boolean[][] boards = new boolean[n][n];
    //   nQueen(boards, 0);
      System.out.println(nQueen(boards, 0));
   }
   public static int nQueen(boolean[][] boards, int row){
    int count = 0 ;
    if(row == boards.length){
       display(boards);
       System.out.println();
       return 1;
    }
    for(int col = 0; col<boards.length; col++){
        if(isSafe(boards, row, col)){
            boards[row][col] = true;
            count += nQueen(boards, row+1);
            boards[row][col] = false;
        }
    }
     return count;
   }
   private static boolean isSafe(boolean[][] boards, int row, int col){
    for(int i=0; i<row; i++){
        if(boards[i][col]){
            return false;
        }
    }
    int maxLeft = Math.min(row, col);
    for(int i=1; i<=maxLeft; i++){
        if(boards[row-i][col-i]){
            return false;
        }
    }
    int maxRight = Math.min(row, boards.length-col-1);
    for(int i=1; i<=maxRight; i++){
        if(boards[row-i][col+i]){
            return false;
        }
    }
    return true;
   }
   private static void display(boolean[][] boards){
    for(boolean[] arr : boards){
        for(boolean num : arr){
            if(num){
                System.out.print("Q");
            }
            else{
                System.out.print("X");
            }
        }
        System.err.println();
    }
   }
}