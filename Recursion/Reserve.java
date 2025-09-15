package Recursion;

public class Reserve {
   public static void main(String[] args) {
    int number = 54321;
    int num = reverse(number,0);
    System.out.println(num);
   }
 
   public static int reverse(int number, int sum){
    if(number==0){
        return sum;
    }
    
    int rem = number%10;
    sum = sum*10 + rem;
    return reverse(number/10, sum);
   
   } 
   
}
