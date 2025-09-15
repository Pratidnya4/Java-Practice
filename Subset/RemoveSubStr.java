package Subset;

public class RemoveSubStr {
    public static void main(String[] args) {
        System.out.println(removeStr("adsapplefrd"));
        System.out.println(skipNotApple("akskdappleappdsv"));
    }
    public static String removeStr(String up){
        if(up.isEmpty()){
            return "";
        }
        if(up.startsWith("apple")){
            return removeStr(up.substring(5));
        }
        return up.charAt(0)+removeStr(up.substring(1));
    }
    public static String skipNotApple(String up){
        if(up.isEmpty()){
            return "";
        }
        if(up.startsWith("app") && !up.startsWith("apple")){
            return skipNotApple(up.substring(3));
        }
        return up.charAt(0)+skipNotApple(up.substring(1));
    }
}
