package Subset;

public class CharSkip {
    public static void main(String[] args) {
        skip(" ", "abccdaeada"); 
        System.out.println(skip2("abccdaeada"));
     }
     public static void skip(String p, String up){
         if(up.isEmpty()){
             System.out.println(p);
             return;
         }
         char ch = up.charAt(0);
         if(ch == 'a'){
             skip(p, up.substring(1));
         }
         else{
             skip(p+ch, up.substring(1));
         }
     }
     public static String skip2(String up){
        if(up.isEmpty()){
            return up;
        }
        char ch = up.charAt(0);
        if(ch=='a'){
            return skip2(up.substring(1));
        }
        return ch+skip2(up.substring(1));
     }
}
