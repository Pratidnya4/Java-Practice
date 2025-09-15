package Recursion;

public class NKnight {
    public static void main(String[] args) {
       int n=4; 
       boolean[][] boards = new boolean[n][n];
       kNight(boards, 0, 0, n); 
    }
    public static void kNight(boolean[][] boards, int row, int col, int knight){
        if(knight==0){
            display(boards);
            System.out.println();
            return;
        }
        if(row == boards.length-1){
            return;
        }
        if(col==boards.length){
            kNight(boards, row+1, 0, knight);
            return;
        }
        if(isSafe(boards, row, col)){
            boards[row][col] = true;
            kNight(boards, row, col+1, knight-1);
            boards[row][col] = false;
        }
      kNight(boards, row, col+1, knight);
    }
    private static boolean isSafe(boolean[][] boards, int row, int col){
       if(isValid(boards, row-2, col-1)){
        if(boards[row-2][col-1]){
            return false;
        }
       }
       if(isValid(boards, row-2, col+1)){
        if(boards[row-2][col+1]){
            return false;
        }
       }
       if(isValid(boards, row-1, col+2)){
        if(boards[row-1][col+2]){
            return false;
        }
       }
       if(isValid(boards, row-1, col-2)){
        if(boards[row-1][col-2]){
            return false;
        }
       }
       return true;
    }
    private static boolean isValid(boolean[][] boards, int row, int col){
        if(row>=0 && row<boards.length && col>=0 && col<boards.length){
            return true;
        }
        return false;
    }
    private static void display(boolean[][] boards){
        for(boolean[] arr : boards){
            for(boolean element : arr){
                if(element){
                    System.out.print("K ");
                }
                else{
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
}
