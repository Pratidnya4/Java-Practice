public class FindNumberEven {
  public static void main(String[] args) {
    int[] arr ={12,345,2,6,7896};
    System.out.println(findEvenNumber(arr));
  } 
  public static int findEvenNumber(int[] arr) {
    int count =0;
    for(int number:arr){
        if(even(number)){
            count++;
        }
    }
    return count;
  }
  public static boolean even(int number){
    int digitCount = digit(number) ;
    if(digitCount % 2 ==0){
        return true;
    }
    return false;
  }

  public static int digit(int number){
    int count=0;
    while(number>0){
        count++;
    number = number/10;
    
    }
    return count;
  }
}
