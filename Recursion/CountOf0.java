package Recursion;

public class CountOf0 {
    public static void main(String[] args) {
        int n = 102340201;
        System.out.println(count0(n, 0));
    }
    public static int count0(int n, int count){
      if(n==0){
        return count;
      }
      int rem = n%10;
      if(rem == 0){
        return count0(n/10, count+1);
      }
      return count0(n/10, count);
    }

}
