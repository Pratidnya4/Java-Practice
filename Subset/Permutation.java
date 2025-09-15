package Subset;

import java.util.ArrayList;

public class Permutation {
    public static void main(String[] args) {
        //permutation("", "abc");
       ArrayList<String> ans = permutation2("", "abc");
       System.out.println(ans);

    // ArrayList<String> ans2 = permutationsList("", "abc");
    //       System.out.println(ans2);
    }
    public static void permutation(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        for(int i =0; i<=p.length(); i++){
            String f = p.substring(0, i);
            String s = p.substring(i);
            permutation(f+ch+s, up.substring(1));
        }
    }

    public static ArrayList<String> permutation2(String p, String up){
        if(up.isEmpty()){
           ArrayList<String> list = new ArrayList<>();
           list.add(p);
           return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> ans = new ArrayList<>();
        for(int i=0; i<=p.length(); i++){
            String f = p.substring(0, i);
            String s = p.substring(i,p.length());
            ans.addAll(permutation2(f + ch + s, up.substring(1)));
        }
        return ans;
    }
    static ArrayList<String> permutationsList(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        // local to this call
        ArrayList<String> ans = new ArrayList<>();

        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            ans.addAll(permutationsList(f + ch + s, up.substring(1)));
        }
        return ans;
    }
    
}
