package Recursion;

public class StepReduce {
   public static void main(String[] args) {
    int n=10;
    System.out.println(stepReduceNumberToZero(n , 0));
   } 
   public static int stepReduceNumberToZero(int n, int count){
       if(n==0){
        return count;
       }
       if(n%2 == 0){
        return stepReduceNumberToZero(n/2, count+1);
       }
       return stepReduceNumberToZero(n-1, count+1);
   }
}
